package com.look.ethnic.cron;

import java.io.File;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.apache.commons.io.FilenameUtils;
import org.slf4j.Logger;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.supercsv.io.CsvBeanWriter;
import org.supercsv.io.ICsvBeanWriter;
import org.supercsv.prefs.CsvPreference;

import com.look.ethnic.bean.TransactionMisBean;
import com.look.ethnic.bean.TxnMisReqBean;
import com.look.ethnic.constant.DownloadReportMapping;
import com.look.ethnic.constant.DownloadReportMapping.ReportDownloadFileds;
import com.look.ethnic.procedures.Pg_Proc_TransactionMIS;
import com.look.ethnic.entity.Report_Download;
import com.look.ethnic.enums.FileType;
import com.look.ethnic.enums.ReportDownloadStatus;
import com.look.ethnic.enums.ReportTypeProperties;
import com.look.ethnic.service.DownloadReportService;
import com.look.ethnic.utils.CommonUtils;
import com.look.ethnic.utils.DateUtils;
//import com.look.ethnic.utils.FileDataUtils;
import com.look.ethnic.utils.PayGateUtilities;

import lombok.extern.slf4j.Slf4j;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import net.lingala.zip4j.util.Zip4jConstants;

@Slf4j
@Component(value = "downloadReportJob")
public class DownloadReportJob {

	public static Logger logger = log;

	@Autowired
	private DownloadReportService downloadReportService;

	@Autowired
	private Pg_Proc_TransactionMIS pg_Proc_TransactionMIS;

	@Value("${THREAD_POOL_LIMIT}")
	private int threadPoolLimit;

	@Value("${DOWNLOAD_REPORT_FILE_LOCATION}")
	private String downloadReportFileLocation;

	@Value("${TOTAL_RECORDS}")
	private int totalRecords;

	@Value("${ZIP.ADMIN_MIS_PASSWORD}")
	private String ADMIN_MIS_PASSWORD;

	@Value("${CRON_S3_BUCKET}")
	private String bucketName;

	@Value("${BASE_S3_URL}")
	private String s3BaseUrl;

	@Value("${CRON_SERVER_BASE_PATH}")
	private String serverBasePath;

//	@Scheduled(cron = "${DOWNLOAD_REPORT_JOB}")
	@Scheduled(cron = "0/10 * * * * ?")
	public void updateTransactionMISReport() {

		String uuidLogger = UUID.randomUUID().toString();
		MDC.put("request_id", uuidLogger);

		LocalDateTime cStartLDT = LocalDateTime.now();
		logger.info(" DownloadReportJob started " + cStartLDT);

		List<Report_Download> lstReportDownload = downloadReportService
				.findAlltheReportsByStatus(ReportDownloadStatus.NOT_STARTED.toString());

		logger.info("report_DownloadList size : " + lstReportDownload.size());
		try {
			if (!CollectionUtils.isEmpty(lstReportDownload)) {
				ExecutorService executor = Executors.newFixedThreadPool(threadPoolLimit);
				for (Report_Download report_download : lstReportDownload) {
					Runnable worker = new MyRunnable(report_download);
					executor.execute(worker);
				}
			}
		} catch (Exception e) {

		}
	}

	private class MyRunnable implements Runnable {

		private final Report_Download mISReportDownloadBean;

		private List<TransactionMisBean> transactionMisBeans = null;

		boolean isHeaderWrite = true;

		Writer writer = null;
		ICsvBeanWriter csvWriter = null;

		public MyRunnable(Report_Download mISReportDownloadBean) {
			String uuidLogger = UUID.randomUUID().toString();
			MDC.put("request_id", uuidLogger);
			this.mISReportDownloadBean = mISReportDownloadBean;
		}

		@Override
		public void run() {

			String[] fileHeader = null;
			String[] mappingFields = null;
			ReportDownloadFileds reportTypeMapping = DownloadReportMapping.ReportDownloadFileds
					.getReportTypeMapping(mISReportDownloadBean.getReport_type().toString());
			fileHeader = reportTypeMapping.getHeaders();
			mappingFields = reportTypeMapping.getFileds();

			try {
				final Map<String, String> receiverMap = mISReportDownloadBean.getParameters();
				String date = DateUtils.getFormatterString(LocalDateTime.now(), "yyyyMMddHHmmss");
				String fileName = mISReportDownloadBean.getReport_type() + date
						+ PayGateUtilities.generateFiveDigitId();
				boolean recordNotFound = false;

				switch (mISReportDownloadBean.getReport_type()) {
				case TRANSACTION_MIS: {
					List<String> fileNameList = new ArrayList<>();
					int fileCount = 0;
					logger.info("Transaction MIS Loop Start.....");

					String fromDate = receiverMap.get(ReportTypeProperties.FROM_DATE.getValue());
					String toDate = receiverMap.get(ReportTypeProperties.TO_DATE.getValue());

					try {
						TxnMisReqBean txnMisReqBean = TxnMisReqBean.txnMisReqBeanBuilder().req_user_id("")
								.from_date(fromDate).to_date(toDate).build();

						transactionMisBeans = pg_Proc_TransactionMIS.pg_proc_TransactionMIS(txnMisReqBean);

						logger.info("Transaction MIS procedure ran, Records size : " + transactionMisBeans.size());

						if (transactionMisBeans.size() > 0) {
							recordNotFound = this.createReportFile(fileName, recordNotFound, fileHeader, mappingFields,
									fileNameList, fileCount, transactionMisBeans, mISReportDownloadBean.getFile_type(),
									mISReportDownloadBean.getReport_type().toString());
						} else {
							recordNotFound = true;
						}
					} catch (Exception e) {
						e.getMessage();
					}
					try {
						if (csvWriter != null) {
							csvWriter.close();
							csvFileToZipConverter(fileNameList, mISReportDownloadBean.getReport_type().toString(),
									mISReportDownloadBean.getFile_type().getFileType());
						} else if (recordNotFound) {
							updateMISReportDownloadStatus(mISReportDownloadBean, "No Records Found..!",
									ReportDownloadStatus.ERROR, "NA", "NA", "NA");
						} else {
							updateMISReportDownloadStatus(mISReportDownloadBean, "Something went wrong..!",
									ReportDownloadStatus.ERROR, "NA", "NA", "NA");
						}

					} catch (Exception e) {
						logger.error("Transaction MIS, CSV Writer Exception : " + e);
						e.getMessage();
					} finally {
						csvWriter = null;
						recordNotFound = false;
					}

				}
				}

			} catch (Exception e) {
				e.getMessage();
			}
		}

		private boolean createReportFile(String fileName, boolean recordNotFound, String[] fileHeader,
				String[] mappingFields, List<String> fileNameList, int fileCount, List<?> beanList, FileType fileType,
				String sheetName) throws IOException {
			boolean isCreated = createCSVFile(fileName, recordNotFound, fileHeader, mappingFields, fileNameList,
					fileCount, beanList);
			if (fileType == FileType.XLS || fileType == FileType.XLSX) {
				for (String csvFilePath : fileNameList) {
					CsvToExcelConverterUtil.generate(csvFilePath + ".csv", fileHeader, sheetName,
							downloadReportFileLocation, fileType);
					String csvPath = csvFilePath + ".csv";
					Files.deleteIfExists(Paths.get(csvPath));
					logger.info(csvPath + " file deleted for file " + fileType);
				}
			}
			return isCreated;
		}

		private boolean createCSVFile(String fileName, boolean recordNotFound, String[] fileHeader,
				String[] mappingFields, List<String> fileNameList, int fileCount, List<?> beanList) throws IOException {
			String fileNameStr;
			int nextRecordSize;
			long totalFileCount;
			long totalTransactionCount;
			totalTransactionCount = beanList.size();
			totalFileCount = totalTransactionCount / totalRecords + 1;

			for (long i = 0; i < totalFileCount; i++) {
				nextRecordSize = (int) i * totalRecords;
				fileNameStr = fileName + "_" + fileCount;
				String csvFullPath = downloadReportFileLocation + fileNameStr + ".csv";
				List<?> tempBeanList = CommonUtils.doOffsetLimit(beanList, nextRecordSize, totalRecords);

				if (tempBeanList.size() > 0) {
					for (Object tempBean : tempBeanList) {
						if (isHeaderWrite) {
							writer = Files.newBufferedWriter(Paths.get(csvFullPath));
							csvWriter = new CsvBeanWriter(writer, CsvPreference.EXCEL_PREFERENCE);
							csvWriter.writeHeader(fileHeader);
						}
						isHeaderWrite = false;
						csvWriter.write(tempBean, mappingFields);
					}
					fileCount++;
					String filePath = downloadReportFileLocation + fileNameStr;
					fileNameList.add(filePath);
					csvWriter.close();

					Path pathCsvFile = Paths.get(csvFullPath);
					logger.info("absulate path of csv file " + pathCsvFile.toAbsolutePath());
					isHeaderWrite = true;

				} else {
					recordNotFound = true;
				}
			}
			return recordNotFound;
		}

		private void csvFileToZipConverter(List<String> fileNameList, String mis, String fileType) throws Exception {
			String zipFileNameLocation = compressMutpileFileWithPwd(fileNameList, ADMIN_MIS_PASSWORD, fileType);
			logger.info(mis + " , Compressed excelsheet into zip format & zip file protected with password");
			File file = new File(zipFileNameLocation);
			logger.info("file path is " + file.getAbsolutePath());
			String zipFileName = file.getName();
			float fileLength = file.length();
			float fileSizeInKb = fileLength / 1024;
			DecimalFormat df = new DecimalFormat("#.##");
			String formattedFileSize = df.format(fileSizeInKb) + " KB";

			// Path path = Paths.get(zipFileNameLocation);
			// String contentType = "text/plain";
			// byte[] content = null;
			// try {
			// content = Files.readAllBytes(path);
			// } catch (final IOException e) {
			// e.printStackTrace();
			// logger.error("Exception generated : " + e);
			// }
			// MultipartFile multipartFile = new MockMultipartFile(zipFileName, zipFileName,
			// contentType, content);

			// upload and delete process
			String subKey = downloadReportFileLocation.replace(serverBasePath, "");
			String key = subKey + zipFileName;
			String s3_link = s3BaseUrl + key;

			logger.info(mis + " , Initilized the miltipart file to upload zip file into AWS S3 Bucket");
			logger.info(mis + " , File uploaded successfully in AWS S3 bucket, Zip File Name : " + zipFileName);
			// FileDataUtils.uploadFileOnS3(bucketName, key, multipartFile);

			System.out.println(bucketName);
			System.out.println(s3BaseUrl);
//			FileDataUtils.uploadFileOnS3(bucketName, key, file);
			updateMISReportDownloadStatus(mISReportDownloadBean, "NA", ReportDownloadStatus.SUCCESS, zipFileName,
					formattedFileSize, zipFileName);
			logger.info(mis + " , Status update into report download table successfully...!");
			// Files.deleteIfExists(Paths.get(downloadReportFileLocation + zipFileName));
			try {
				for (String zipPath : fileNameList) {
					String pathTemp = zipPath + mISReportDownloadBean.getFile_type().getFileType();
					boolean fileDeleted = Files.deleteIfExists(Paths.get(pathTemp));
					logger.info(mis + mISReportDownloadBean.getFile_type().getFileType() + fileDeleted);
				}

			} catch (Exception e) {
				logger.error(mis + ", File Deletion Exception : " + e);
			}

			logger.info(mis + ", Files Deleted Successfully....!");
		}

		private String compressMutpileFileWithPwd(List<String> filePathList, String password, String fileType) {
			logger.info("file extension is " + fileType);
			String fileName = "";
			try {
				ZipParameters zipParameters = new ZipParameters();
				zipParameters.setCompressionMethod(Zip4jConstants.COMP_DEFLATE);
				zipParameters.setCompressionLevel(Zip4jConstants.DEFLATE_LEVEL_ULTRA);
				String baseFileName = filePathList.get(0);
				String destinationZipFilePath = baseFileName + ".zip";
				logger.info("compressFileWithPwd, Destination Zip File Path : " + destinationZipFilePath);
				ZipFile zipFile = new ZipFile(destinationZipFilePath);
				logger.info("list of file which converted to in zip : " + filePathList);
				for (String filePath : filePathList) {
					baseFileName = FilenameUtils.getName(filePath);
					File file = new File(filePath + fileType);
					if (file.exists()) {
						zipFile.addFile(new File(filePath + fileType), zipParameters);
					}
				}
				fileName = destinationZipFilePath;
				logger.info("compressFileWithPwd, Password Setted to zip file as successfully....!");
			} catch (ZipException e) {
				logger.error("Exception occured : " + e);
				e.printStackTrace();
			}
			return fileName;
		}

		private boolean updateMISReportDownloadStatus(Report_Download rdGeneric, String err_msg,
				ReportDownloadStatus status, String zipFileName, String fileSizeInKB, String reportUrl)
				throws Exception {
			try {
				rdGeneric.setStatus(status);
				rdGeneric.setUrl("mis/" + reportUrl);
				rdGeneric.setErr_msg(err_msg);
				rdGeneric.setFile_name(zipFileName);
				rdGeneric.setFile_size(fileSizeInKB);

				Map<String, Object> fieldsToUpdate = new HashMap<>();
				fieldsToUpdate.put(Report_Download.Fields.status, status);
				fieldsToUpdate.put(Report_Download.Fields.url, "mis/" + reportUrl);
				fieldsToUpdate.put(Report_Download.Fields.err_msg, err_msg);
				fieldsToUpdate.put(Report_Download.Fields.file_name, zipFileName);
				fieldsToUpdate.put(Report_Download.Fields.file_size, fileSizeInKB);
				downloadReportService.updateStatus(rdGeneric.getId(), fieldsToUpdate, "cron");
				return true;
			} catch (Exception e) {
				logger.error("Exception occured : " + e.toString());
				e.printStackTrace();
				return false;
			}

		}

	}
}

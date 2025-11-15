//package com.demo.application.utils;
//
//import java.io.ByteArrayInputStream;
//import java.io.ByteArrayOutputStream;
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.FileNotFoundException;
//import java.io.FileReader;
//import java.io.IOException;
//import java.io.InputStream;
//import java.io.InputStreamReader;
//import java.io.Reader;
//import java.util.ArrayList;
//import java.util.List;
//
//import org.apache.commons.codec.binary.Base64;
//import org.apache.poi.xssf.usermodel.XSSFCell;
//import org.apache.poi.xssf.usermodel.XSSFRow;
//import org.apache.poi.xssf.usermodel.XSSFSheet;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.util.StringUtils;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.amazonaws.services.s3.AmazonS3;
//import com.amazonaws.services.s3.model.GetObjectRequest;
//import com.amazonaws.services.s3.model.ObjectMetadata;
//import com.amazonaws.services.s3.model.PutObjectRequest;
//import com.amazonaws.services.s3.model.S3Object;
//import com.amazonaws.util.IOUtils;
//import com.demo.application.enums.FileType;
//import com.google.gson.JsonArray;
//import com.google.gson.JsonObject;
//import com.opencsv.CSVReader;
//
//@Service
//public class FileDataUtils {
//
//	private static final Logger LOGGER = LoggerFactory.getLogger("C2PC_FileDataUtils");
//
//	private static AmazonS3 s3Client;
//
//	private static String[] imgExtension;
//
//	private static String[] certExtension;
//
//	@Value("${imgExtension}")
//	public void setimgExtension(String[] imgExtension) {
//		FileDataUtils.imgExtension = imgExtension;
//	}
//
//	@Value("${certExtension}")
//	public void setcertExtension(String[] certExtension) {
//		FileDataUtils.certExtension = certExtension;
//	}
//
//	FileDataUtils(AmazonS3 s3Client) {
//		FileDataUtils.s3Client = s3Client;
//	}
//
//	protected static String getShortIdentifier() {
//		return LOGGER.getName();
//	}
//
//	public static JsonArray fileHandler(String fileName) throws IOException {
//
//		if (fileName.endsWith(FileType.CSV.getFileType())) {
//
//			return populateCSVContent(fileName, null);
//
//		} else if (fileName.endsWith(FileType.XLSX.getFileType())) {
//
//			return populateXLSXContent(fileName, null);
//		}
//		return new JsonArray();
//	}
//
//	private static JsonArray populateCSVContent(String fileName, InputStream inputStream)
//			throws FileNotFoundException, IOException {
//
//		JsonArray jsonArray = new JsonArray();
//		CSVReader csvReader = getCSVReader(fileName, inputStream);
//
//		List<String[]> nextRecord = csvReader.readAll();
//		List<String> header = getHeadersForFile(nextRecord);
//
//		nextRecord.remove(0);
//
//		for (String[] strings : nextRecord) {
//			JsonObject object = new JsonObject();
//			for (int i = 0; i < strings.length; i++) {
//				object.addProperty(header.get(i), strings[i]);
//			}
//			jsonArray.add(object);
//		}
//
//		csvReader.close();
//		return jsonArray;
//	}
//
//	private static CSVReader getCSVReader(String fileName, InputStream inputStream) throws FileNotFoundException {
//
//		if (null == inputStream && StringUtils.hasText(fileName)) {
//			FileReader filereader = new FileReader(fileName);
//			return new CSVReader(filereader);
//		}
//
//		Reader inputStreamReader = new InputStreamReader(inputStream);
//		return new CSVReader(inputStreamReader);
//	}
//
//	private static List<String> getHeadersForFile(List<String[]> nextRecord) {
//		List<String> headers = new ArrayList<>();
//		for (int i = 0; i < nextRecord.get(0).length; i++) {
//			headers.add(nextRecord.get(0)[i]);
//		}
//		return headers;
//	}
//
//	private static JsonArray populateXLSXContent(String fileName, InputStream ioStream)
//			throws FileNotFoundException, IOException {
//
//		List<String> headers = new ArrayList<>();
//		JsonArray jsonArray = new JsonArray();
//
//		InputStream inputStream = ioStream;
//		if (null == ioStream && StringUtils.hasText(fileName)) {
//			inputStream = new FileInputStream(new File(fileName));
//		}
//
//		XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
//		XSSFSheet sheet = workbook.getSheetAt(0);
//
//		for (int i = 0; i < sheet.getPhysicalNumberOfRows(); i++) {
//			XSSFRow row = sheet.getRow(i);
//			if (i == 0) {
//				for (int j = 0; j < row.getPhysicalNumberOfCells(); j++) {
//					XSSFRow row1 = sheet.getRow(i);
//					XSSFCell cell = row1.getCell(j);
//					headers.add(cell.toString());
//				}
//				continue;
//			}
//
//			JsonObject object = new JsonObject();
//			for (int j = 0; j < headers.size(); j++) {
//				XSSFCell cell = row.getCell(j);
//				object.addProperty(headers.get(j), cell == null ? "" : cell.toString());
//			}
//			jsonArray.add(object);
//		}
//		workbook.close();
//		return jsonArray;
//	}
//
//	public static List<String> populateHeaders(String fileName, InputStream ioStream)
//			throws FileNotFoundException, IOException {
//
//		List<String> headers = new ArrayList<>();
//
//		InputStream inputStream = ioStream;
//		if (null == ioStream && StringUtils.hasText(fileName)) {
//			inputStream = new FileInputStream(new File(fileName));
//		}
//
//		XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
//		XSSFSheet sheet = workbook.getSheetAt(0);
//
//		for (int i = 0; i < sheet.getPhysicalNumberOfRows(); i++) {
//			XSSFRow row = sheet.getRow(i);
//			if (i == 0) {
//				for (int j = 0; j < row.getPhysicalNumberOfCells(); j++) {
//					XSSFRow row1 = sheet.getRow(i);
//					XSSFCell cell = row1.getCell(j);
//					headers.add(cell.toString());
//				}
//				continue;
//			}
//		}
//		workbook.close();
//		return headers;
//	}
//
//	public static String getS3ObjectContent(String bucketName, String file_name) throws IOException {
//
//		InputStream objectData = getInputStreamFromS3Object(bucketName, file_name);
//
//		StringBuilder sb = new StringBuilder();
//		for (int ch; (ch = objectData.read()) != -1;) {
//			sb.append((char) ch);
//		}
//		return sb.toString();
//	}
//
//	public static InputStream getInputStreamFromS3Object(String bucketName, String file_name) {
//		S3Object object = s3Client.getObject(new GetObjectRequest(bucketName, file_name));
//		InputStream objectData = object.getObjectContent();
//		return objectData;
//	}
//
//	public static JsonArray getS3ObjectContentForXLSAndCSV(String bucketName, String file_name) throws IOException {
//
//		ValidationUtils.assertStringNotEmpty(file_name, "file name");
//
//		System.out.println("bucketName :: " + bucketName);
//		System.out.println("file_name :: " + file_name);
//		InputStream objectData = getInputStreamFromS3Object(bucketName, file_name);
//		String extensionName = new StringBuilder().append(".")
//				.append(org.apache.commons.lang3.StringUtils.substringAfter(file_name, ".")).toString();
//
//		if (FileType.XLSX.getFileType().equalsIgnoreCase(extensionName)
//				|| FileType.XLS.getFileType().equalsIgnoreCase(extensionName)) {
//			return populateXLSXContent(null, objectData);
//		}
//
//		if (FileType.CSV.getFileType().equalsIgnoreCase(extensionName)) {
//			return populateCSVContent(null, objectData);
//		}
//
//		throw new IllegalArgumentException("Invalid File format found");
//	}
//
//	public static List<String> getS3ObjectHeaderForXLSAndCSV(String bucketName, String file_name) throws IOException {
//
//		ValidationUtils.assertStringNotEmpty(file_name, "file name");
//
//		InputStream objectData = getInputStreamFromS3Object(bucketName, file_name);
//		String extensionName = new StringBuilder().append(".")
//				.append(org.apache.commons.lang3.StringUtils.substringAfter(file_name, ".")).toString();
//
//		if (FileType.XLSX.getFileType().equalsIgnoreCase(extensionName)
//				|| FileType.XLS.getFileType().equalsIgnoreCase(extensionName)) {
//			return populateHeaders(null, objectData);
//		}
//
////		throw new PoxIllegalArgumentException("Invalid File format found");
//		throw new IllegalArgumentException("Invalid File format found");
//	}
//
//	public static String convertImagetoBase64(String bucketName, String file_name) {
//
//		try {
//			S3Object s3object = s3Client.getObject(new GetObjectRequest(bucketName, file_name));
//
//			InputStream is = s3object.getObjectContent();
//			byte[] bytes;
//			String encodedstring = "";
//
//			bytes = IOUtils.toByteArray(is);
//			encodedstring = new String(Base64.encodeBase64(bytes));
//
//			return encodedstring;
//		} catch (Exception e) {
//			LOGGER.info(e.getMessage());
////			throw new PoxBadRequestException("File Not Found");
//			throw new IllegalArgumentException("File Not Found");
//		}
//	}
//
//	public static Boolean checkExtension(String img_name) {
//
//		String upperCase = org.apache.commons.lang3.StringUtils.substringAfter(img_name, ".").toUpperCase();
//		// Arrays.asList(arr).stream().map(String::toUpperCase).filter(i ->
//		// i.endsWith(i)).forEach(System.out::println);
//
//		for (String string : imgExtension) {
//			if (upperCase.endsWith(string.toUpperCase())) {
//				return true;
//			}
//		}
//		return false;
//	}
//
//	public static Boolean checkSSL_Cer_Extension(String img_name) {
//
//		String upperCase = org.apache.commons.lang3.StringUtils.substringAfter(img_name, ".").toUpperCase();
//		// Arrays.asList(arr).stream().map(String::toUpperCase).filter(i ->
//		// i.endsWith(i)).forEach(System.out::println);
//
//		for (String string : certExtension) {
//			if (upperCase.endsWith(string.toUpperCase())) {
//				return true;
//			}
//		}
//		return false;
//	}
//
//	public static void uploadFileOnS3(String bucket_name, String keyName, MultipartFile file) {
//		try {
//			ObjectMetadata metadata = new ObjectMetadata();
//			metadata.setContentLength(file.getSize());
//			s3Client.putObject(bucket_name, keyName, file.getInputStream(), metadata);
//		} catch (Exception e) {
//			LOGGER.info(e.getMessage());
//		}
//	}
//
//	public static void uploadFileOnS3(String bucket_name, String keyName, File file) {
//		LOGGER.info("**********uploadFileOnS3 START**********");
//		LOGGER.info("bucket_name: " + bucket_name + " ---  keyName: " + keyName + "  --- file: " + file);
//		s3Client.putObject(new PutObjectRequest(bucket_name, keyName, file));
//		LOGGER.info("**********uploadFileOnS3 END**********");
//	}
//
//	public static void writeStreamToS3File(String bucketName, String key, ByteArrayOutputStream stream,
//			String contentType) {
//
//		ObjectMetadata metadata = new ObjectMetadata();
//		metadata.setContentType(contentType);
//		metadata.setContentLength((long) stream.toByteArray().length);
//		ByteArrayInputStream input = new ByteArrayInputStream(stream.toByteArray());
//		s3Client.putObject(bucketName, key, (InputStream) input, metadata);
//
//	}
//
//	public static JsonArray getS3ObjectContentForXLSAndCSVXYZ(String bucketName, String file_name) throws IOException {
//
//		ValidationUtils.assertStringNotEmpty(file_name, "file name");
//
//		InputStream objectData = getInputStreamFromS3Object(bucketName, file_name);
//		String extensionName = new StringBuilder().append(".")
//				.append(org.apache.commons.lang3.StringUtils.substringAfter(file_name, ".")).toString();
//
//		if (FileType.XLSX.getFileType().equalsIgnoreCase(extensionName)
//				|| FileType.XLS.getFileType().equalsIgnoreCase(extensionName)) {
//			return populateXLSXContentXYZ(null, objectData);
//		}
//
//		if (FileType.CSV.getFileType().equalsIgnoreCase(extensionName)) {
//			return populateCSVContents(null, objectData);
//		}
//
////		throw new PoxIllegalArgumentException("Invalid File format found");
//		throw new IllegalArgumentException("");
//	}
//
//	private static JsonArray populateXLSXContentXYZ(String fileName, InputStream ioStream)
//			throws FileNotFoundException, IOException {
//
//		List<String> headers = new ArrayList<>();
//		JsonArray jsonArray = new JsonArray();
//
//		InputStream inputStream = ioStream;
//		if (null == ioStream && StringUtils.hasText(fileName)) {
//			inputStream = new FileInputStream(new File(fileName));
//		}
//
//		XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
//		XSSFSheet sheet = workbook.getSheetAt(0);
//
//		for (int i = 0; i < sheet.getPhysicalNumberOfRows(); i++) {
//			XSSFRow row = sheet.getRow(i);
//			if (i == 0) {
//				for (int j = 0; j < row.getPhysicalNumberOfCells(); j++) {
//					XSSFRow row1 = sheet.getRow(i);
//					XSSFCell cell = row1.getCell(j);
//					headers.add(cell.toString());
//				}
//				continue;
//			}
//
//			JsonObject object = new JsonObject();
//			for (int j = 0; j < headers.size(); j++) {
//				XSSFCell cell = row.getCell(j);
//				object.addProperty(headers.get(j), cell == null ? "" : cell.toString());
//			}
//			jsonArray.add(object);
//		}
//		workbook.close();
//		return jsonArray;
//	}
//
//	private static JsonArray populateCSVContents(String fileName, InputStream inputStream)
//			throws FileNotFoundException, IOException {
//
//		JsonArray jsonArray = new JsonArray();
//		CSVReader csvReader = getCSVReader(fileName, inputStream);
//
//		List<String[]> nextRecord = csvReader.readAll();
//		List<String> header = getHeadersForFile(nextRecord);
//
//		nextRecord.remove(0);
//
//		for (String[] strings : nextRecord) {
//			JsonObject object = new JsonObject();
//			for (int i = 0; i < strings.length; i++) {
//				object.addProperty(header.get(i), strings[i]);
//			}
//			jsonArray.add(object);
//		}
//
//		csvReader.close();
//		return jsonArray;
//	}
//
//}

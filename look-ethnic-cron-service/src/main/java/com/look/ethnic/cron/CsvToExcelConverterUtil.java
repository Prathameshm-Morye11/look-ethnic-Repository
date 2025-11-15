package com.look.ethnic.cron;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;

import org.apache.commons.io.FilenameUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.supercsv.io.CsvMapReader;
import org.supercsv.io.ICsvMapReader;
import org.supercsv.prefs.CsvPreference;

import com.look.ethnic.enums.FileType;

public class CsvToExcelConverterUtil {

	public static void generate(String csvFilePath, String[] fileHeader, String SheetName,
			String downloadReportFileLocation, FileType fileType) {

		// FileType fileType = FileType.XLS;
		String extention = fileType.getFileType();
		Workbook wb = null;
		if (FileType.XLSX.equals(fileType)) {
			wb = new XSSFWorkbook();
		} else {
			wb = new HSSFWorkbook();
		}
		FileOutputStream fileOut;
		String baseFileName = FilenameUtils.getName(csvFilePath);
		int indexOf = baseFileName.indexOf(".");
		String mainFileName = baseFileName.substring(0, indexOf);
		try {
			ICsvMapReader csvMapReader = new CsvMapReader(new FileReader(csvFilePath), CsvPreference.EXCEL_PREFERENCE);
			final String[] headers = csvMapReader.getHeader(true);
			Map csvRow;
			fileOut = new FileOutputStream(new File(downloadReportFileLocation + mainFileName + extention));
			Sheet sheet = wb.createSheet(SheetName + "_worksheet");
			int rowNo = 0;
			createExcelHeader(sheet, rowNo, fileHeader);
			while ((csvRow = csvMapReader.read(headers)) != null) {
				rowNo++;
				Row excelRow = sheet.createRow(rowNo);
				createExcelRow(csvRow, excelRow, fileHeader);
			}
			csvMapReader.close();
			wb.write(fileOut);
			fileOut.close();
		} catch (FileNotFoundException e) {
			e.getMessage();
		} catch (IOException e) {
			e.getMessage();
		} finally {
			if (wb != null) {
				try {
					wb.close();
				} catch (IOException e) {
					e.getMessage();
				}
			}
		}
	}

	private static void createExcelHeader(Sheet sheet, int rowNo, String[] header) {
		Row excelRow = sheet.createRow(rowNo);
		int index = 0;
		for (String e : header) {
			excelRow.createCell(index).setCellValue(e);
			index++;
		}
	}

	private static void createExcelRow(Map csvRow, Row excelRow, String[] header) {
		int index = 0;
		for (String e : header) {
			Object object = csvRow.get(e);
			if (object == null) {
				excelRow.createCell(index).setCellValue("");
			} else {
				excelRow.createCell(index).setCellValue(object.toString());
			}
			index++;
		}
	}

}

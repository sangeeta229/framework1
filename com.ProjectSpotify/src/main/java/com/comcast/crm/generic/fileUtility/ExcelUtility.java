package com.comcast.crm.generic.fileUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String getDataFromExcel(String sheetName, int rowNum, int celNum) throws Throwable {
		String path = "C:/Users/91959/OneDrive/Desktop/data/testScriptData.xlsx";
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetName).getRow(rowNum).getCell(celNum).getStringCellValue();
		wb.close();
		return data;
	}

	public int getRowCount(String sheetName) throws Exception {
		String path = "C:/Users/91959/OneDrive/Desktop/data/testScriptData.xlsx";
		FileInputStream fis = new FileInputStream(path);
		Workbook wb = WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(sheetName).getLastRowNum();
		wb.close();
		return rowCount;

	}
	
	public void setDataIntoExcel(String sheetName, int rowNum, int cellNum, String data) throws Exception {
		String path = "C:/Users/91959/OneDrive/Desktop/data/testScriptData.xlsx";
	  
	    FileInputStream fis = new FileInputStream(path);
	    Workbook wb = WorkbookFactory.create(fis);
	    fis.close();

	    Sheet sheet = wb.getSheet(sheetName);
	    if (sheet == null) {
	        sheet = wb.createSheet(sheetName);
	    }

	    Row row = sheet.getRow(rowNum);
	    if (row == null) {
	        row = sheet.createRow(rowNum);
	    }

	    Cell cell = row.getCell(cellNum);
	    if (cell == null) {
	        cell = row.createCell(cellNum);
	    }

	    cell.setCellValue(data);

	    FileOutputStream fos = new FileOutputStream(path);
	    wb.write(fos);
	    fos.flush();
	    fos.close();
	    wb.close();
	
	}
}

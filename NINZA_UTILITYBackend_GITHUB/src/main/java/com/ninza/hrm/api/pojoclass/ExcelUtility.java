package com.ninza.hrm.api.pojoclass;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
		/**
	     * Generate a method to read the data from the Excel
	     */
		public String getDataFromExcel(String sheetName,int rowNum,int celNum) throws Throwable {
			FileInputStream fis=new FileInputStream("./testScriptData/TestScriptData.xls");
			Workbook wb = WorkbookFactory.create(fis);
			String data = wb.getSheet(sheetName).getRow(rowNum).getCell(celNum).toString();
			return data;
		}
		public int getRowcount(String sheetName)  throws Throwable{
			FileInputStream fis=new FileInputStream("./testScriptData/TestScriptData.xls");
			Workbook wb = WorkbookFactory.create(fis);
			int rowCount = wb.getSheet(sheetName).getLastRowNum();
			return rowCount;
		}

		public void setDataIntoExcel(String sheetName,int rowNum,int celNum,String data) throws Throwable {
			FileInputStream fis=new FileInputStream("./testScriptData/TestScriptData.xls");
			Workbook wb = WorkbookFactory.create(fis);
			Cell cel = wb.getSheet(sheetName).getRow(rowNum).createCell(celNum);
			 cel.setCellValue("sneha");
			 FileOutputStream fos=new FileOutputStream("./testScriptData/TestScriptData.xls");
			 wb.write(fos);
		}
	}

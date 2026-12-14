package com.practice;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingExcelFile {

	public static void main(String[] args) throws IOException {
		//create the object of FileInputStream
		FileInputStream fis=new FileInputStream
       ("./src/test/resources/test_sepecific_data/TestData.xlsx");
		//Create the object of XSSFWoekbook
		XSSFWorkbook workbook=new XSSFWorkbook(fis);
		//Navigate to sheet
		XSSFSheet sheet = workbook.getSheet("UserRegistration");
		//Navigate to a row
		XSSFRow row = sheet.getRow(1);
		//Navigate to cell
		XSSFCell cell = row.getCell(1);
		//Coverting the cell value into string
		String cellValue = cell.getStringCellValue();
		//Print the value
		System.out.println(cellValue);
		workbook.close();
		fis.close();
		

	}

}

package Utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class ExcelDataProvider {
	
	// static String path = "https://docs.google.com/spreadsheets/d/1XzaQRvkcASn8oX9lyD4uLJY5yd9TyniQMI18ZCh8qEc/edit?gid=1950039728#gid=1950039728";
	   static String path = System.getProperty("user.dir") + "/testData/LoginData.xlsx";
	
	    @DataProvider(name = "LoginData")
	    public static Object[][] getLoginData() throws IOException {
	        FileInputStream fis = new FileInputStream(path);
	        XSSFWorkbook wb = new XSSFWorkbook(fis);
	        XSSFSheet sheet = wb.getSheetAt(0);

	        int rowCount = sheet.getLastRowNum();
	        Object[][] data = new Object[rowCount][3];

	        for (int i = 1; i <= rowCount; i++) {
	            XSSFRow row = sheet.getRow(i);

	            // Defensive coding to prevent NullPointerException
	            XSSFCell tcId = (row != null && row.getCell(0) != null) ? row.getCell(0) : null;
	            XSSFCell username = (row != null && row.getCell(1) != null) ? row.getCell(1) : null;
	            XSSFCell password = (row != null && row.getCell(2) != null) ? row.getCell(2) : null;

	            data[i - 1][0] = (tcId != null) ? tcId.getStringCellValue() : "";
	            data[i - 1][1] = (username != null) ? username.getStringCellValue() : "";
	            data[i - 1][2] = (password != null) ? password.getStringCellValue() : "";
	        }

	        wb.close();
	        fis.close();
	        return data;
	    }
	}
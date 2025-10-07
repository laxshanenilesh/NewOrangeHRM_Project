package Utility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {
	
	// HardCoded path
	// static String path = "https://docs.google.com/spreadsheets/d/1XzaQRvkcASn8oX9lyD4uLJY5yd9TyniQMI18ZCh8qEc/edit?gid=1950039728#gid=1950039728";
//	static String path = System.getProperty("user.dir") + "/src/test/resources/Login_TestCases.xlsx";

	  // SoftCoded path
  //  static String path = System.getProperty("user.dir") + "\\Book1.xlsx";
	static String path = System.getProperty("user.dir") + "/src/test/resources/Book1.xlsx";
	
	
	static XSSFWorkbook workbook;
	    static XSSFSheet sheet;
	    
	    
	    
	    public static void setExcelFile(String excelPath,String sheetName) throws IOException {
	        FileInputStream fis = new FileInputStream(excelPath);
	        workbook = new XSSFWorkbook(fis);
	        sheet = workbook.getSheet(sheetName);
	        fis.close();
	        if(sheet == null) 
	        {
	            throw new RuntimeException("Sheet " + sheetName + " not found in Excel file!");
	    }
    }

	    public static void openSheet(String sheetName) throws IOException {
	        FileInputStream fis = new FileInputStream(path);
	        workbook = new XSSFWorkbook(fis);
	        sheet = workbook.getSheet(sheetName);
	        fis.close();
	    }

	    public static String getExpectedResult(String testCaseId, String sheetName) throws IOException {
	        openSheet(sheetName);
	    //	setExcelFile(path, sheetName);
	        String expected = "";

	        int rowCount = sheet.getLastRowNum();
	        for (int i = 1; i <= rowCount; i++) {
	            Row row = sheet.getRow(i);
	            if (row != null && row.getCell(0) != null &&
	                row.getCell(0).getStringCellValue().equalsIgnoreCase(testCaseId)) {

	                expected = row.getCell(2).getStringCellValue(); // ExpectedResult
	                break;
	            }
	        }

	        workbook.close();
	        return expected;
	    }

	    public static void updateResult(String testCaseId, String actualResult, String status, String sheetName) throws IOException {
	     try( FileInputStream fis = new FileInputStream(path)) {
	        XSSFWorkbook wb = new XSSFWorkbook(fis);
	        XSSFSheet sheet = wb.getSheet(sheetName);
	        if(sheet==null)
	        {
	        	 throw new RuntimeException("Sheet not found: " + sheetName);	
	        }
	     //   fis.close();

	        int rowCount = sheet.getLastRowNum();
	        for (int i = 1; i <= rowCount; i++) {
	            Row row = sheet.getRow(i);
	            if (row == null || row.getCell(0) == null) continue;

	            if (row.getCell(0).getStringCellValue().equalsIgnoreCase(testCaseId)) {

	                // Actual Result
	                Cell actualResultCell = row.getCell(3);
	                if (actualResultCell == null) actualResultCell = row.createCell(3);
	                actualResultCell.setCellValue(actualResult);

	                // Status
	                Cell statusCell = row.getCell(4);
	                if (statusCell == null) statusCell = row.createCell(4);
	                statusCell.setCellValue(status);

	                // Style
	                XSSFCellStyle style = wb.createCellStyle();
	                XSSFFont font = wb.createFont();
	                font.setBold(true);
	                font.setColor(IndexedColors.BLACK.getIndex());
	                style.setFont(font);
	                style.setFillPattern(FillPatternType.SOLID_FOREGROUND);

	                if (status.equalsIgnoreCase("Pass")) {
	                    style.setFillForegroundColor(IndexedColors.BRIGHT_GREEN.getIndex());
	                } else {
	                    style.setFillForegroundColor(IndexedColors.RED.getIndex());
	                }

	                statusCell.setCellStyle(style);
	                break;
	            }
	        }

	        try(FileOutputStream fos = new FileOutputStream(path)) {
	        wb.write(fos);
	        }
	        wb.close();
	      }
	    }

	    public static Object[][] getTestData(String sheetName) throws IOException {
	     //   openSheet(sheetName);
	    	setExcelFile(path,sheetName); 

	        
	        int colCount = sheet.getRow(0).getLastCellNum();
	        
	        if (sheet == null) {
	            throw new RuntimeException("Sheet not found: " + sheetName);
	        }
	        
	        int rowCount = sheet.getLastRowNum();

	        Object[][] data = new Object[rowCount][colCount];

	        for (int i = 1; i <= rowCount; i++) {
	            Row row = sheet.getRow(i);
	            for (int j = 0; j < colCount; j++) 
	            {
	            	Cell cell = (row != null) ? row.getCell(j) : null;
	                data[i - 1][j] = (cell == null) ? "" : cell.toString();
	            }
	        }

	        workbook.close();
	        return data;
	    }
	    
	    public static Object[][] getLoginData(String sheetName) throws IOException {
	        FileInputStream fis = new FileInputStream(path);
	        workbook = new XSSFWorkbook(fis);
	        sheet = workbook.getSheet(sheetName);
	        fis.close();

	        if (sheet == null) {
	            throw new RuntimeException("Sheet not found: " + sheetName);
	        }

	        int rowCount = sheet.getLastRowNum();
	        Object[][] data = new Object[rowCount][3]; // Only first 3 columns for login

	        for (int i = 1; i <= rowCount; i++) {
	            Row row = sheet.getRow(i);
	            for (int j = 0; j < 3; j++) { // Only read TC_ID, Username, Password
	                Cell cell = (row != null) ? row.getCell(j) : null;
	                data[i - 1][j] = (cell == null) ? "" : cell.toString();
	            }
	        }

	        workbook.close();
	        return data;
	    }
	    
	    public static Object[][] getdashboardTestData(String sheetName) throws IOException {
	        setExcelFile(path, sheetName);
	        int rowCount = sheet.getLastRowNum();
	        int colCount = sheet.getRow(0).getLastCellNum();

	        Object[][] data = new Object[rowCount][colCount];

	        for (int i = 1; i <= rowCount; i++) {
	            Row row = sheet.getRow(i);
	            for (int j = 0; j < colCount; j++) {
	                Cell cell = (row != null) ? row.getCell(j) : null;
	                data[i - 1][j] = (cell == null) ? "" : cell.toString();
	            }
	        }

	        workbook.close();
	        return data;
	    }
	}

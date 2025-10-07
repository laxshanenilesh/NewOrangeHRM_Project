package Utility;

import java.io.IOException;

import org.testng.annotations.DataProvider;

import BasePackage.MainClass;

public class AdminUserManagment extends MainClass {
	
	@DataProvider(name = "adminUserData")
	public Object[][] getAdminUserData() throws IOException {
//	    ExcelUtils.setExcelFile("path/to/your/excel.xlsx"); // <-- ADD THIS LINE
	    return ExcelUtils.getTestData("AdminUserData");
	}
}

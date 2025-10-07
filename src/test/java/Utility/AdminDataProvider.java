package Utility;

import java.io.IOException;

import org.testng.annotations.DataProvider;

import BasePackage.MainClass;

public class AdminDataProvider extends MainClass {
	
	  @DataProvider(name = "AdminData")
	    public static Object[][] getAdminData() throws IOException {
	        return ExcelUtils.getTestData("Admin_TestCases");
	    }
	}
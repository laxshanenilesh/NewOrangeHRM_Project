package TestCases;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import BasePackage.MainClass;
import Pages.AdminPage;
import Pages.LoginPage;
import Utility.ExcelUtils;
import Utility.ExtendReport;
import Utility.ScreenshotUtil;

public class Admin_Testcases extends MainClass{
	
	 AdminPage admin;
     LoginPage login;
     ExtentReports extent;
     ExtentTest test;
     
	    @BeforeClass
	    public void setUp() throws IOException {
	    	
	    	 extent = ExtendReport.getInstance(); // Singleton pattern used here
	         ExtentSparkReporter reporter = new ExtentSparkReporter("Reports/AdminModuleReport.html");
	         extent.attachReporter(reporter);
	         extent.setSystemInfo("Tester", "Nilesh");
	         Initialize();

	         login = new LoginPage(driver);
	         admin = new AdminPage(driver);

	         loginWithExcelData(); // Login once before all tests
	     }

	     private void loginWithExcelData() throws IOException {
	         Object[][] loginData = ExcelUtils.getTestData("Login_TestCases");

	         for (int i = 0; i < loginData.length; i++) {
	             if (loginData[i][1] == null || loginData[i][2] == null || loginData[i][3] == null) continue;

	             String username = loginData[i][1].toString();
	             String password = loginData[i][2].toString();
	             String expected = loginData[i][3].toString().toLowerCase();

	             login.enterUsername(username);
	             login.enterPassword(password);
	             login.clickLogin();

	             if (expected.contains("dashboard")) {
	                 System.out.println("✅ Logged in with user: " + username);
	                 break;
	             } else {
	                 driver.navigate().refresh();
	             }
	         }
	     }

	     @Test(dataProvider = "AdminData")
	     public void validateAdminModule(String testCaseId, String title, String precondition, String stepDesc, String expectedResult, String actualResults, String Status) throws IOException {
	         test = extent.createTest(testCaseId + ": " + title);

	         String actualResult = "";
	         String status = "";

	         try {
	             switch (testCaseId.trim()) {
	                 case "TC_Admin_001":
	                     admin.clickAdminTab();
	                     actualResult = "Admin page should open";
	                     break;

	                 case "TC_Admin_002":
	                     admin.clickAdminTab();
	                     admin.clickAddButton();
	                     actualResult = admin.isAddUserFormVisible() ? "Add User form should appear" : "Add User form did not appear";
	                     break;

	                 case "TC_Admin_003":
	                     admin.clickAdminTab();
	                     admin.clickAddButton();
	                     admin.fillUserDetailsAndSave();
	                     actualResult = admin.isUserCreated() ? "Success message and user appears in list" : "User creation failed";
	                     break;

	                 case "TC_Admin_004":
	                     admin.clickAdminTab();
	                     admin.searchUser("username");
	                     actualResult = admin.isUserFound() ? "Matching user appears" : "User not found";
	                     break;

	                 case "TC_Admin_005":
	                     admin.clickAdminTab();
	                     admin.deleteUser("username");
	                     actualResult = "User is deleted and removed from list";
	                     break;

	                 default:
	                     actualResult = "No matching test case executed";
	             }

	             boolean resultMatch = actualResult.trim().equalsIgnoreCase(expectedResult.trim());
	             status = resultMatch ? "Pass" : "Fail";

	             if (resultMatch) {
	                 test.pass("Expected & Actual matched");
	             } else {
	                 test.fail("Mismatch → Expected: " + expectedResult + " | Got: " + actualResult);
	             }

	             Assert.assertTrue(resultMatch, "Mismatch → Expected: " + expectedResult + " | Got: " + actualResult);

	         } catch (Exception e) {
	             actualResult = "Exception: " + e.getMessage();
	             status = "Fail";
	             test.fail("❌ Exception occurred: " + e.getMessage());

	          //   String screenshotPath = ScreenshotUtils.captureScreenshot(driver, testCaseId);
	             String screenshotPath = ScreenshotUtil.captureScreenshot(driver, testCaseId);
	             test.addScreenCaptureFromPath(screenshotPath);

	             Assert.fail("Exception in test: " + testCaseId + "\n" + e.getMessage());
	         }

	         ExcelUtils.updateResult(testCaseId, actualResult, status, "Admin_TestCases");

	         test.info("TestCaseID: " + testCaseId);
	         test.info("Expected: " + expectedResult);
	         test.info("Actual: " + actualResult);
	     }

	     @DataProvider(name = "AdminData")
	     public Object[][] getData() throws IOException {
	         return ExcelUtils.getTestData("Admin_TestCases");
	     }

	     @AfterClass
	     public void tearDown() {
	         extent.flush();
	     }
	  }
//	    	 extent = ExtendReport.getInstance();
//	    	 ExtentSparkReporter reporter = new ExtentSparkReporter("Reports/AdminModuleReport.html");
//	    	 extent.attachReporter(reporter);
//	    	 extent.setSystemInfo("Tester", "Nilesh");
//	        Initialize(); 	       
//	        login = new LoginPage(driver);	        
//	        loginWithExcelData();	        
//	        admin = new AdminPage(driver);	        
//	    }
//	    
//	      private void loginWithExcelData() throws IOException {
//	    	
//	    	Object[][] loginData = ExcelUtils.getTestData("Login_TestCases");
//
//	    	for (int i = 0; i < loginData.length; i++) {
//	            if (loginData[i][1] == null || loginData[i][2] == null || loginData[i][3] == null) {
//	                System.out.println("Skipping row " + i + " due to null data.");
//	                continue;
//	            }
//	            
//	            String username = loginData[i][1].toString();
//	            String password = loginData[i][2].toString();
//	            String expected = loginData[i][3].toString().toLowerCase();
//
//	            login.enterUsername(username);
//	            login.enterPassword(password);
//	            login.clickLogin();
//	    
//	            if (expected.contains("dashboard")) {
//	                System.out.println("✅ Logged in with user: " + username);
//	                break;
//	            } else {
//	                driver.navigate().refresh();
//	            }
//	        }
//	    }
//	  
//	    @Test(dataProvider = "AdminData")
//	    public void validateAdminModule(String testCaseId, String title, String precondition, String stepDesc, String expectedResult, String actualResults, String Status) throws IOException {
//	        String actualResult = "";
//	        String status = "";
//
//	        try {
//	        	switch (testCaseId.trim()) {
//	            case "TC_Admin_001":
//	                admin.clickAdminTab();
//	                actualResult = "Admin page should open";
//	                break;
//
//	            case "TC_Admin_002":
//	                admin.clickAdminTab();
//	                admin.clickAddButton();
//	                actualResult = admin.isAddUserFormVisible() ? "Add User form should appear" : "Add User form did not appear";
//	                break;
//
//	            case "TC_Admin_003":
//	                admin.clickAdminTab();
//	                admin.clickAddButton();
//	                admin.fillUserDetailsAndSave(); // tu yeh method bana apne AdminPage me
//	                actualResult = admin.isUserCreated() ? "Success message and user appears in list" : "User creation failed";
//	                break;
//
//	            case "TC_Admin_004":
//	                admin.clickAdminTab();
//	                admin.searchUser("username"); // dummy username
//	                actualResult = admin.isUserFound() ? "Matching user appears" : "User not found";
//	                break;
//
//	            case "TC_Admin_005":
//	                admin.clickAdminTab();
//	                admin.deleteUser("username");
//	                actualResult = "User is deleted and removed from list";
//	                break;
//
//	            default:
//	                actualResult = "No matching test case executed";
//	        }
//	            	            	  
//	        	boolean resultMatch = actualResult.trim().equalsIgnoreCase(expectedResult.trim());
//	            status = resultMatch ? "Pass" : "Fail";
//	            
//	            if (resultMatch) {
//	                test.pass("Expected & Actual Matched ");
//	            } else {
//	                test.fail("❌ Mismatch → Expected: " + expectedResult + " | Got: " + actualResult);
//	            }
//	            
//
//	            Assert.assertTrue(resultMatch, "Mismatch → Expected: " + expectedResult + " | Got: " + actualResult);
//	        } 
//	        
//	        catch (Exception e) {
//	            actualResult = "Exception: " + e.getMessage();
//	            status = "Fail";
//	            	       
//	            Assert.fail("Exception occurred in test: " + testCaseId + "\n" + e.getMessage());
//	        }
//	        
//	        ExcelUtils.updateResult(testCaseId, actualResult, status, "Admin_TestCases");
//	       
//	        test.info("TestCaseID: " + testCaseId);
//	        test.info("ExpectedResult: " + expectedResult);
//	        test.info("ActualResult: " + actualResult);       
//	        
//	        
//	        System.out.println("TestCaseID: " + testCaseId);
//	        System.out.println("ExpectedResult: " + expectedResult);
//	        System.out.println("ActualResult: " + actualResult);
//	        System.out.println("Match? " + actualResult.trim().equalsIgnoreCase(expectedResult.trim()));
//	        
//	        
//	    }
//	 
//	    @DataProvider(name = "AdminData")
//	    public Object[][] getData() throws IOException 
//	    {
//	        return ExcelUtils.getTestData("Admin_TestCases");
//	    }
//
//	    @AfterClass
//	    public void tearDown() {
//	        extent.flush();
//	    }
//	}
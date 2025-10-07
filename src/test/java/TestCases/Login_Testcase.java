package TestCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import BasePackage.MainClass;
import Pages.LoginPage;
import Utility.ExcelDataProvider;
import Utility.ExcelUtils;
import Utility.ExtendReport;
import Utility.ScreenshotUtil;

public class Login_Testcase extends MainClass{
	
	LoginPage login;
    ExtentReports extent;
    ExtentTest test;

    @BeforeClass
    public void setup() throws IOException {
        extent = ExtendReport.getInstance();
        Initialize();
        login = new LoginPage(driver);
    }
    
    @Test(dataProvider = "LoginData", dataProviderClass = ExcelDataProvider.class)
    public void loginWithExcelData(String testCaseID, String username, String password) throws IOException {
        driver.get("https://opensource-demo.orangehrmlive.com/");
        test = extent.createTest("Login Test - " + testCaseID);

        String expected = ExcelUtils.getExpectedResult(testCaseID,"LoginData").toLowerCase().trim();
        String actual = "";
        String status = "";

        try {
            if (!username.isEmpty() && !password.isEmpty()) {
                login.loginToHRM(username, password);
                actual = driver.getCurrentUrl().contains("dashboard") ? "dashboard opened successfully" : login.loginAndGetError(username, password);
            } else {
                actual = login.loginAndGetError(username, password);
            }

            boolean resultMatch = actual.toLowerCase().contains(expected);
            status = resultMatch ? "Pass" : "Fail";

            // Attach screenshot if failed
            if (!resultMatch) {
                String screenshotPath = ScreenshotUtil.captureScreenshot(driver, testCaseID);
                test.fail("Test Failed. See Screenshot").addScreenCaptureFromPath(screenshotPath);
            } else {
                test.pass("Test Passed Successfully");
            }

            // Log Info
            test.info("Username: " + username);
            test.info("Expected: " + expected);
            test.info("Actual: " + actual);

            Assert.assertTrue(resultMatch, "Expected: " + expected + ", but got: " + actual);
        } catch (Exception e) {
            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, testCaseID + "_Exception");
            test.fail("Exception: " + e.getMessage()).addScreenCaptureFromPath(screenshotPath);
            status = "Fail";
            actual = "Exception: " + e.getMessage();
        }

        // ✅ Update Excel
        ExcelUtils.updateResult(testCaseID, actual, status,"Login_TestCases");
    }

    @AfterClass
    public void tearDown() {
        extent.flush();
    }
}





//@Test
//public void loginWithAllExcelData() throws IOException {
//  Object[][] loginData = ExcelUtils.getTestData("Login_TestCases");
//
//  for (int i = 0; i < loginData.length; i++) 
//      {
//  	
//      String testCaseId = loginData[i][0].toString();
//      String username = loginData[i][1].toString();
//      String password = loginData[i][2].toString();
//      String expectedResult = loginData[i][3].toString().toLowerCase().trim();
//
//      String actualResult = "";
//      String status = "";
//
//      try {
//          login.enterUsername(username);
//          login.enterPassword(password);
//          login.clickLogin();
//
//          // Wait and fetch actual result from UI
//          actualResult = login.getActualMessage().toLowerCase().trim(); // ✅ YOU must define this in LoginPage.java
//
//          status = actualResult.contains(expectedResult) ? "Pass" : "Fail";
//
//      } catch (Exception e) {
//          actualResult = "Exception: " + e.getMessage();
//          status = "Fail";
//      }
//
//      ExcelUtils.updateResult(testCaseId, actualResult, status, "Login_TestCases");
//      System.out.println(testCaseId + " → Login Result: " + status);
//
//      // ✅ Reset for next login attempt (logout or reopen browser)
//      driver.navigate().refresh();
//  }
//}

//@AfterClass
//public void tearDown() {
//  driver.quit();
//}

//package TestCases;
//
//import java.io.IOException;
//import java.time.Duration;
//
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.testng.Assert;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.DataProvider;
//import org.testng.annotations.Test;
//
//import com.aventstack.extentreports.ExtentReports;
//import com.aventstack.extentreports.ExtentTest;
//import com.aventstack.extentreports.reporter.ExtentSparkReporter;
//
//import BasePackage.MainClass;
//import Pages.AdminPage;
//import Pages.AdminUserManagementPage;
//import Pages.LoginPage;
//import Utility.ExcelUtils;
//import Utility.ExtendReport;
//import Utility.ScreenshotUtil;
//
//public class AdminUserManagement_Testcases extends MainClass {
//	
//	    LoginPage login;
//	    AdminPage adminPage;
//	    AdminUserManagementPage userFormPage;
//	    ExtentReports extent;
//	    ExtentTest test;
//	    WebDriverWait wait;
//	    
//	    
//	    @BeforeClass
//	    public void setup() throws IOException {
//	    	extent = ExtendReport.getInstance(); // Singleton pattern used here
//	         ExtentSparkReporter reporter = new ExtentSparkReporter("Reports/AdminModuleReport.html");
//	         extent.attachReporter(reporter);
//	         extent.setSystemInfo("Tester", "Nilesh");
//	         Initialize();
//
//	        login = new LoginPage(driver);
//	        adminPage = new AdminPage(driver);	        
//	        validateAdminModule();
//	        
//	    }
//	    
//	    private void validateAdminModule() {
//			// TODO Auto-generated method stub
//			
//		}
//
//		@Test(dataProvider = "loginCredentials", priority = 1)
//	    public void loginToApp(String tcId, String username, String password) {
//	        login.enterUsername(username);
//	        login.enterPassword(password);
//	        login.clickLogin();
//
//	        Assert.assertTrue(adminPage.isSystemUsersPageVisible(), "Login failed: Dashboard not visible");
//	        adminPage.clickAdminTab();
//	    
//	    }
//	    
//	    @Test(dataProvider = "adminUserData", dependsOnMethods = "loginToApp", priority = 2)
//	    public void validateAdminUserCreation(String tcId, String username, String empName, String userrole,
//	                                          String status, String pass, String expresult, String testresult) throws IOException {
//	        test = extent.createTest(tcId + " - " + username);
//	        try {
//	            userFormPage.enterUsername(username);
//	            userFormPage.selectUserRole(userrole);
//	            userFormPage.enterEmployeeName(empName);
//	            userFormPage.selectStatus(status);
//	            userFormPage.clickSearch();
//
//	           boolean userFound = userFormPage.isUserPresentInList(username);
//	            String actualResult = userFound ? "Success message and user appears in list" : "User not found";
//
//	            test.info("Expected: " + expresult);
//	            test.info("Actual: " + actualResult);
//
//	            if (userFound) {
//	                test.pass("User found successfully");
//	            } else {
//	                String screenshotPath = ScreenshotUtil.captureScreenshot(driver, tcId);
//	                test.fail("User not found").addScreenCaptureFromPath(screenshotPath);
//	            }
//
//	            Assert.assertEquals(actualResult.trim().toLowerCase(), expresult.trim().toLowerCase());
//
//	        } catch (Exception e) {
//	            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, tcId);
//	            test.fail("Exception: " + e.getMessage()).addScreenCaptureFromPath(screenshotPath);
//	            Assert.fail("Exception occurred in test: " + tcId + " → " + e.getMessage());
//	        }
//	    
//	    }
//	    
//	        @DataProvider(name = "loginCredentials")
//	        public Object[][] getLoginData() throws IOException {
//	            return ExcelUtils.getLoginData("AdminUserManagment_Testcases");
//	        }
//
//	        @DataProvider(name = "adminUserData")
//	        public Object[][] getAdminUserData() throws IOException {
//	            return ExcelUtils.getTestData("AdminUserManagment_Testcases");
//	        }
//
//	        @AfterClass
//	        public void tearDown() {
//	            extent.flush();
//	            driver.quit();
//	        }
//	    }
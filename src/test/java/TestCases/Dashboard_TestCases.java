package TestCases;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import BasePackage.MainClass;
import Pages.DashboardPage;
import Pages.LoginPage;
import Utility.ExcelUtils;
import Utility.ExtendReport;
import Utility.ScreenshotUtil;

public class Dashboard_TestCases extends MainClass  {
	
	  LoginPage login;
	    DashboardPage dashboard;
	    ExtentReports extent;
	    ExtentTest test;
	
	    @BeforeClass
	    public void setUp() throws IOException {
	        Initialize();
	        login = new LoginPage(driver);
	        dashboard = new DashboardPage(driver);
	      //  extent = ExtendReport.generateReport();
	        extent = ExtendReport.getInstance();
	        
	    }

	    @Test(priority = 1)
	    public void loginAndVerifyDashboardFromExcel() throws IOException {
	        Object[][] loginData = ExcelUtils.getTestData("Login_TestCases");

	        for (int i = 0; i < loginData.length; i++) {
	            if (loginData[i][1] == null || loginData[i][2] == null || loginData[i][3] == null) continue;

	            String tcId = loginData[i][0].toString().trim();
	            String username = loginData[i][1].toString().trim();
	            String password = loginData[i][2].toString().trim();
	            String expected = loginData[i][3].toString().toLowerCase().trim();

	            driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

	            ExtentTest loginTest = extent.createTest("Login & Dashboard Test - " + tcId);

	            login.enterUsername(username);
	            login.enterPassword(password);
	            login.clickLogin();

	            try {
	                Thread.sleep(3000);
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }

	            String actual = "";
	            String status = "";

	            if (driver.getCurrentUrl().contains("dashboard")) {
	                ExtentTest t1 = extent.createTest("TCDashboard_001 - Dashboard Title");
	                boolean dashboardVisible = dashboard.isDashboardDisplayed();
	                String result1 = dashboardVisible ? "visible" : "not visible";
	                String status1 = result1.equalsIgnoreCase("visible") ? "Pass" : "Fail";
	                ExcelUtils.updateResult("TCDashboard_001", result1, status1, "Dashboard_TestCases");
	                if (status1.equalsIgnoreCase("Pass")) t1.pass("Dashboard title visible");
	                else t1.fail("Dashboard title not visible");

	                ExtentTest t2 = extent.createTest("TCDashboard_002 - Sidebar Items");
	                boolean sidebarVisible = dashboard.isSidebarItemVisible();
	                String result2 = sidebarVisible ? "visible" : "not visible";
	                String status2 = result2.equalsIgnoreCase("visible") ? "Pass" : "Fail";
	                ExcelUtils.updateResult("TCDashboard_002", result2, status2, "Dashboard_TestCases");
	                if (status2.equalsIgnoreCase("Pass")) t2.pass("Sidebar visible");
	                else t2.fail("Sidebar not visible");

	                ExtentTest t3 = extent.createTest("TCDashboard_003 - Widget");
	                boolean widgetVisible = dashboard.areWidgetsVisible();
	                String result3 = widgetVisible ? "visible" : "not visible";
	                String status3 = result3.equalsIgnoreCase("visible") ? "Pass" : "Fail";
	                ExcelUtils.updateResult("TCDashboard_003", result3, status3, "Dashboard_TestCases");
	                if (status3.equalsIgnoreCase("Pass")) t3.pass("Widget visible");
	                else t3.fail("Widget not visible");

	                ExtentTest t4 = extent.createTest("TCDashboard_004 - Footer");
	                boolean footerVisible = dashboard.isFooterVisible();
	                String result4 = footerVisible ? "visible" : "not visible";
	                String status4 = result4.equalsIgnoreCase("visible") ? "Pass" : "Fail";
	                ExcelUtils.updateResult("TCDashboard_004", result4, status4, "Dashboard_TestCases");
	                if (status4.equalsIgnoreCase("Pass")) t4.pass("Footer visible");
	                else t4.fail("Footer not visible");

	            } else {
	                actual = login.getLoginErrorMessage();
	                status = actual.toLowerCase().contains(expected) ? "Pass" : "Fail";
	                ExcelUtils.updateResult(tcId, actual, status, "Login_TestCases");

	                if (status.equalsIgnoreCase("Pass")) {
	                    loginTest.pass("Login failed as expected");
	                } else {
	                    String path = ScreenshotUtil.captureScreenshot(driver, tcId);
	                    loginTest.fail("Login failed").addScreenCaptureFromPath(path);
	                }

	                loginTest.info("Expected: " + expected);
	                loginTest.info("Actual: " + actual);
	                Assert.assertEquals(status, "Pass", "Login Failed for TC: " + tcId);
	            }
	        }

	        extent.flush();
	    }
	}
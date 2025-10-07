package Utility;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtendReport {
              
	  private static ExtentReports extent;
	
	public static ExtentReports getInstance() {
        if (extent == null) {
            String timestamp = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss").format(new Date());
            String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport_" + timestamp + ".html";

            ExtentSparkReporter reporter = new ExtentSparkReporter(reportPath);
            extent = new ExtentReports();
            extent.attachReporter(reporter);

            extent.setSystemInfo("OS", "Windows");
            extent.setSystemInfo("Environment", "SIT");
            extent.setSystemInfo("Build", "102.02.02.123");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("Executed By", "Nilesh");
            extent.setSystemInfo("Application", "OrangeHRM");
            extent.setSystemInfo("Module", "Login");
                       
            reporter.config().setDocumentTitle("UI Testing Report");
            reporter.config().setReportName("Login Module Test Report");
            reporter.config().setReportName("DashBoard Module Test Report");
            
        }
        return extent;
    }
}


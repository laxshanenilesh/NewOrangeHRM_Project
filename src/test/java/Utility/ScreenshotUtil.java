package Utility;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import com.google.common.io.Files;
import BasePackage.MainClass;

public class ScreenshotUtil extends MainClass {

	
	public static String captureScreenshot(WebDriver driver, String testName) throws IOException {
        String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String path = System.getProperty("user.dir") + "/fail_screenshot/" + testName + "_" + time + ".png"; // screnshot path take from folder
     //   try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(src,new File(path));
    //    } 
      //   catch (IOException e)
      //   {
     //       e.printStackTrace();
    //     }
        return path;
    }
}

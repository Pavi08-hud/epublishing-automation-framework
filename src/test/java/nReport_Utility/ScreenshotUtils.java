package nReport_Utility;

	import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;

	import java.io.File;
	import java.io.IOException;
	import java.nio.file.Files;
	import java.text.SimpleDateFormat;
	import java.util.Date;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane.SystemMenuBar;

		public class ScreenshotUtils {

		    public static String captureScreenshot(WebDriver driver) throws IOException {
		    	    File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		    	    File destinationfilepath=new File("C:\\nEdit\\Automation\\Report\\screenshots"+System.currentTimeMillis()+".png");
		    	    String absolutePath = destinationfilepath.getAbsolutePath();

		    	    FileUtils.copyFile(src, destinationfilepath);
		    	    return absolutePath;

		    }
		}


package nReport_Utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

	public class ExtentReportManager extends NReport_Runner{

		private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
		
	    	    public static ExtentReports getInstance() {
	    	        if (extent == null) {
	    	        	String path = "C:\\nEdit\\Automation\\Report\\Extentreport.html";
	    	            ExtentSparkReporter reporter = new ExtentSparkReporter(path);
	    	            reporter.config().setReportName("Automation Test Report");
	    	            reporter.config().setDocumentTitle("Test Results");
	    	            extent = new ExtentReports();
	    	            extent.attachReporter(reporter);
	    	            extent.setSystemInfo("Tester", "Your Name");
	    	        }
	    	          	        
	    	        return extent;
	    	    }
	    	    public static void setTest(ExtentTest extentTest) {
	    	        test.set(extentTest);
	    	    }
	    	    public static ExtentTest getTest() {
	    	        return test.get(); // This must not be null
	    	    }
	    	    public static void removeTest() {
	    	        test.remove();
	    	    }
	    }


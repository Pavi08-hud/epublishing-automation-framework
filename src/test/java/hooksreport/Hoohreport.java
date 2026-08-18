package hooksreport;

import java.io.IOException;
import java.util.NoSuchElementException;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.Status;
import nReport_POM.NReport_Landing_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;
public class Hoohreport extends NReport_Runner{



	public static ExtentTest test;  // Set in each step definition class if needed
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	NReport_Landing_POM NReport_Landing_POMobj=new NReport_Landing_POM();
	@AfterStep
	public void tearDown(Scenario scenario) throws IOException, InterruptedException {

		Thread.sleep(2000);
		try {
			if (!NReport_Landing_POMobj.okbutton().isEmpty() && NReport_Landing_POMobj.okbutton().get(0).isDisplayed()) {
				NReport_Landing_POMobj.okbutton().get(0).click();
			} else 
				if (!NReport_Landing_POMobj.Closefind().isEmpty() && NReport_Landing_POMobj.Closefind().get(0).isDisplayed()) {
					NReport_Landing_POMobj.Closefind().get(0).click();
				}else 
					//				if (!NReport_Landing_POMobj.Closecomment().isEmpty() && NReport_Landing_POMobj.Closecomment().get(0).isDisplayed()) {
					//					NReport_Landing_POMobj.Closecomment().get(0).click();
					//				}else 
					if (!NReport_Landing_POMobj.Closeinsert().isEmpty() && NReport_Landing_POMobj.Closeinsert().get(0).isDisplayed()) {
						NReport_Landing_POMobj.Closeinsert().get(0).click();
					}else 
						if (!NReport_Landing_POMobj.cleanviewclose().isEmpty() && NReport_Landing_POMobj.cleanviewclose().get(0).isDisplayed()) {
							NReport_Landing_POMobj.cleanviewclose().get(0).click();
						}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}


	}
	@After
	public void s1() {
		driver.switchTo().defaultContent();
	}

	@Before("@hookoverallreference")
	public void name() {
		if (!NReport_Landing_POMobj.cancelpreview().isEmpty() && NReport_Landing_POMobj.cancelpreview().get(0).isDisplayed()) {
			executor.executeScript("arguments[0].scrollIntoView(true);", NReport_Landing_POMobj.cancelpreview().get(0));
			NReport_Landing_POMobj.cancelpreview().get(0).click();
		}
	}
	//	@After
	//	public void name2() {
	//		try {
	//			executor.executeScript("arguments[0].scrollIntoView(true);", NReport_Landing_POMobj.cancelpreview());
	//			NReport_Landing_POMobj.cancelpreview().click();
	//		} catch (Exception e) {
	//			// TODO Auto-generated catch block
	//			e.printStackTrace();
	//		}
	//
	//	}
	//	    @AfterStep
	//	    public void afterStep() {
	//	        if (scenario.getStatus() == Status.SKIPPED) {
	//	            // Handle skipped logic
	//	            System.out.println("Step was skipped: " + scenario.getName());
	//	        }
	//	    }
}


package nReport_Action;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.NReport_Quicklink_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;

public class NReport_Quicklink_Action extends NReport_Runner{

	NReport_Quicklink_POM NReport_Quicklink_POMobj=new NReport_Quicklink_POM();
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	ExtentTest QuickLink;
	ExtentTest QuickLink1;
	ExtentTest QuickLink2;

	public void QuicklinkLeft() throws InterruptedException, IOException {
		Thread.sleep(2000);
		QuickLink = extent.createTest("Verify that the Left Panel Quick Link functionality is operating correctly");
		QuickLink1 = QuickLink.createNode("Check that the Quick Link section opens correctly");
		try {
			NReport_Quicklink_POMobj.QuickLink().click();
			QuickLink1.pass("✅ The QuickLink section in the left panel is clicked and opens as expected");
		} catch (Exception e) {
			QuickLink1.fail("❌ The QuickLink section in the left panel is not clicked or does not open as expected");
			QuickLink1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
	}

	public void AllLevels() throws InterruptedException, IOException {
		QuickLink2 = QuickLink.createNode("Verify that all levels in the Quick Link section open as expected.");
		int No_of_Quicklinkheading = NReport_Quicklink_POMobj.noofheading().size();
		Thread.sleep(2000);
		for (heading = 0; heading <No_of_Quicklinkheading+1 ;heading ++) {
			List<WebElement> listofheadingclick = NReport_Quicklink_POMobj.listofheadingclick();
			for (WebElement listofheading : listofheadingclick) {
				listofheading.click();
				QuickLink2.pass("✅ All levels in the Quick Link section are clickable and navigate correctly to their respective heading levels"+heading);
				Thread.sleep(2000);
			}
		}
		Thread.sleep(2000);

		int noofsub = NReport_Quicklink_POMobj.noofsubheading().size();
		for (quicklink= 0; quicklink <noofsub+1 ; quicklink++) {
			for (subheading = 0; subheading < 6; subheading++) {
				if (!NReport_Quicklink_POMobj.listofsubheading().isEmpty() && NReport_Quicklink_POMobj.listofsubheading().get(0).isDisplayed()) {
					NReport_Quicklink_POMobj.listofsubheading().get(0).click();
					Thread.sleep(2000);
					QuickLink2.pass("✅ All levels in the Quick Link section are clickable and navigate correctly to their respective heading levels  :"+"heading number  :"+quicklink+"subheading number  :"+subheading);
				}      
			}
		}
		try {
			NReport_Quicklink_POMobj.QuickLink().click();
			QuickLink2.pass("✅ The QuickLink section in the left panel is clicked and opens as expected");
		} catch (Exception e) {
			QuickLink2.fail("❌ The QuickLink section in the left panel is not clicked or does not open as expected");
			QuickLink2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
//
//		try {
//			NReport_Quicklink_POMobj.InsideQuickLinkLevel1().click();
//			Thread.sleep(2000);
//			NReport_Quicklink_POMobj.InsideQuickLinkLevel2().click();
//			Thread.sleep(2000);
//			NReport_Quicklink_POMobj.InsideQuickLinkLevel3().click();
//			Thread.sleep(2000);
//			NReport_Quicklink_POMobj.InsideQuickLinkLevel4().click();
//			Thread.sleep(2000);
//			NReport_Quicklink_POMobj.InsideQuickLinkLevel5().click();
//			Thread.sleep(2000);
//			NReport_Quicklink_POMobj.InsideQuickLinkLevel6().click();
//			QuickLink2.pass("✅ All levels in the Quick Link section are clickable and navigate correctly to their respective heading levels");
//
//		} catch (InterruptedException e) {
//			QuickLink2.fail("❌ One or more levels in the Quick Link section are not clickable or do not navigate correctly to their respective heading levels");
//			QuickLink2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
//
//		}
	}


}

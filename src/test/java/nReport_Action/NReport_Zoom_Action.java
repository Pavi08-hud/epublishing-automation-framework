package nReport_Action;

import java.io.IOException;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.NReport_Zoom_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;

public class NReport_Zoom_Action extends NReport_Runner{

	NReport_Zoom_POM NReport_Zoom_POMobj = new NReport_Zoom_POM();
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	ExtentTest zoomin_out = extent.createTest("Verify that the ZoomIn_ZoomOut Icon");
	
	public void zoomin() throws IOException {
		ExtentTest Zoomin = zoomin_out.createNode("Verify that the ZoomIn Icon feature");	
		for (int i = 0; i < 5; i++) {
			try {
				Thread.sleep(2000);
				NReport_Zoom_POMobj.zoomin().click();
				Zoomin.pass("zoomin button is clickable");
				Zoomin.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			} catch (Exception e) {
				Zoomin.fail("zoomin button is clickable"+e.getMessage());
				Zoomin.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}	
		}
		try {
			String zoomtext = NReport_Zoom_POMobj.zoomtext().getText();
			if (zoomtext==" Zoom:150% ") {
				Zoomin.pass("text is correct"+zoomtext);	
			}
		} catch (Exception e) {
			Zoomin.pass("text is incorrect");
			Zoomin.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}	
	}
	public void Zoomout() throws IOException{
		ExtentTest Zoomout = zoomin_out.createNode("Verify that the ZoomOut Icon feature");	
		for (int i = 0; i < 10; i++) {
			try {
				Thread.sleep(2000);
				NReport_Zoom_POMobj.zoomout().click();
				Zoomout.pass("Zoomout button is clickable");
				Zoomout.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			} catch (Exception e) {
				Zoomout.fail("Zoomout button is clickable"+e.getMessage());
				Zoomout.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}	
		}
		try {
			String zoomtext = NReport_Zoom_POMobj.zoomtext().getText();
			if (zoomtext==" Zoom:50% ") {
				Zoomout.pass("text is correct"+zoomtext);	
			}
		} catch (Exception e) {
			Zoomout.fail("text is incorrect");
			Zoomout.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}
	public void zoomneutral() throws IOException {
		ExtentTest zoomneutral = zoomin_out.createNode("Verify that the ZoomOut Icon feature");	
		try {
			Thread.sleep(2000);
			NReport_Zoom_POMobj.ZoomNeutral().click();	
			zoomneutral.pass("zoomneutral button is clickable");
			zoomneutral.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			zoomneutral.fail("zoomneutral button is clickable"+e.getMessage());
			zoomneutral.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}

}

package nReport_Action;

import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;

import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.NReport_AQ_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;

public class NReport_AQ_Action extends NReport_Runner{

	NReport_AQ_POM NReport_AQ_POMobj=new NReport_AQ_POM();
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	ExtentTest AQ = extent.createTest("Verify that the AQ icons");

	public void AQresolve() throws InterruptedException, IOException {
		ExtentTest AQ1 = AQ.createNode("Verify that the AQ comment section is displayed correctly.");
		ExtentTest AQ2 = AQ.createNode("Verify that the AQ resolveicon section is displayed correctly.");
		ExtentTest AQ3 = AQ.createNode("Verify that the AQ attachment section is displayed correctly.");
		Thread.sleep(3000);
		if (!NReport_AQ_POMobj.closesidepanel().isEmpty() && NReport_AQ_POMobj.closesidepanel().get(0).isDisplayed()) {
			NReport_AQ_POMobj.closesidepanel().get(0).click();
			System.out.println("Convert an all-lowercase string to small caps.  "+"fail");
			AQ2.pass("❌ Selected text is not change to bold");
		} 
		NReport_AQ_POMobj.AQicon().click();
		Thread.sleep(3000);
		int noofAQa = NReport_AQ_POMobj.noofAQ().size();
		System.out.println(noofAQa);
		System.out.println("Which stage is this  :");
		for ( t = 1; t < noofAQa+1; t++) {
			Thread.sleep(1000);

			if (t==1) {
				for (WebElement resolveicon : NReport_AQ_POMobj.AQcomment()) {
					try {
						resolveicon.click();
						AQ1.pass("✅ Verify that the comment icon in AQ is clickable.  :"+t);
					} catch (Exception e) {
						AQ1.fail("❌ Click action on the AQ comment icon is not working." +t+e.getMessage());	
						AQ1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
					}

					NReport_AQ_POMobj.AQcommentbox().sendKeys("dfdsfd");
					NReport_AQ_POMobj.AQcommentboxsubmit().click();
				}
			}else
				if(t==2){
					for (WebElement resolveicon : NReport_AQ_POMobj.AQattachment()) {
						try {
							resolveicon.click();
							AQ3.pass("✅ The AQ attachment icon responds to click actions.  :"+t);
						} catch (Exception e) {
							AQ3.fail("❌ The attachment icon in AQ is not clickable." +t+e.getMessage());	
							AQ3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
						}

						Thread.sleep(4000);
						try {
							executor.executeScript("arguments[0].click();", NReport_AQ_POMobj.choosefile());
							AQ3.pass("✅ Choose File' in the attachment area works as expected when clicked.");
						} catch (Exception e) {
							AQ3.fail("❌ Choose File' in the attachment section is not clickable." +e.getMessage());	
							AQ3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
						}

						Thread.sleep(2000);
						String figurereplacement = pro.getProperty("figurereplacement");
						String filePath = figurereplacement;
						StringSelection selection=new StringSelection(filePath);
						Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

						robot.keyPress(KeyEvent.VK_CONTROL);
						robot.keyPress(KeyEvent.VK_V);
						robot.keyRelease(KeyEvent.VK_V);
						robot.keyRelease(KeyEvent.VK_CONTROL);
						robot.keyPress(KeyEvent.VK_ENTER);
						robot.keyRelease(KeyEvent.VK_ENTER);
						Thread.sleep(2000);
						try {
							NReport_AQ_POMobj.Update().click();
							AQ3.pass("✅ The 'Update' action under attachments is functioning correctly.");
						} catch (Exception e) {
							AQ3.fail("❌ The 'Update' option in the attachment section is not clickable." +e.getMessage());	
							AQ3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
						}
						try {
							Thread.sleep(4000);
							NReport_AQ_POMobj.okbutton().click();
							AQ3.pass("✅ Clicking the OK button in the attachment section works as expected.");
						} catch (Exception e) {
							AQ3.fail("❌ Clicking the OK button in attachments has no effect." +e.getMessage());	
							AQ3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
						}
						Thread.sleep(2000);
						NReport_AQ_POMobj.AQicon().click();
						Thread.sleep(2000);
					}
				}else
				{
					for (WebElement resolveicon : NReport_AQ_POMobj.resolveofAQ()) {
						if (!resolveicon.isSelected()) {
							try {
								resolveicon.click();
								AQ2.pass("✅ Clicking the Resolve icon in AQ works as expected.  :"+t);
							} catch (Exception e) {
								AQ2.fail("❌ Clicking the Resolve icon in AQ does not work as expected."+t +e.getMessage());	
								AQ2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
							}

						}	
					}
				}

		}



		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_AQ_POMobj.allAQ());
		Thread.sleep(2000);
		NReport_AQ_POMobj.closepanel().click();
	}
}

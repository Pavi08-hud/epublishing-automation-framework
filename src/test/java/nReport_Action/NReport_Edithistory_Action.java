package nReport_Action;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.NReport_Edithistory_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.NReport_TestInputManager;
import nReport_Utility.ScreenshotUtils;

public class NReport_Edithistory_Action extends NReport_Runner{

	NReport_Edithistory_POM NReport_Edithistory_POMobj=new NReport_Edithistory_POM();
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	NReport_TestInputManager NReport_TestInputManagerobj=new NReport_TestInputManager();
	ExtentTest Edithistory = extent.createTest("Verify that the edit history icons");

	public void actionfeature() throws InterruptedException, IOException {

		ExtentTest Edit = Edithistory.createNode("Verify that edit history");
		Thread.sleep(3000);
		driver.switchTo().frame(NReport_Edithistory_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		if (!NReport_Edithistory_POMobj.selectpara1().isEmpty()) {
			// Found a paragraph with no link
			executor.executeScript("arguments[0].scrollIntoView(true);", NReport_Edithistory_POMobj.selectpara1().get(0));
			NReport_Edithistory_POMobj.selectpara1().get(0).click();
			NReport_Edithistory_POMobj.selectpara1().get(0).sendKeys("reflect");
			driver.switchTo().defaultContent();
		}else if (!NReport_Edithistory_POMobj.selectpara_ul().isEmpty()) {
			executor.executeScript("arguments[0].scrollIntoView(true);", NReport_Edithistory_POMobj.selectpara_ul().get(0));
			NReport_Edithistory_POMobj.selectpara_ul().get(0).click();
			NReport_Edithistory_POMobj.selectpara_ul().get(0).sendKeys("reflect");
			driver.switchTo().defaultContent();
		}else {
			if (!NReport_Edithistory_POMobj.selectpara5().isEmpty()) {
				executor.executeScript("arguments[0].scrollIntoView(true);", NReport_Edithistory_POMobj.selectpara5().get(0));
				NReport_Edithistory_POMobj.selectpara5().get(0).click();
				NReport_Edithistory_POMobj.selectpara5().get(0).sendKeys("reflect");
				driver.switchTo().defaultContent();
			}
		}
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		Thread.sleep(2000);
		try {
			NReport_Edithistory_POMobj.Edithistoryicon().click();
			Thread.sleep(2000);
			Edit.pass("✅ Edithistoryicon is clickable");
			Edit.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (InterruptedException e) {
			Edit.fail("❌ Edithistoryicon is cannot clickable"+e.getMessage());
			Edit.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		try {
			NReport_Edithistory_POMobj.timesort().click();
			Edit.pass("✅ Time sort icon is clickable");
			Edit.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			Edit.fail("❌ Time sort icon is cannot clickable"+e.getMessage());
			Edit.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Edithistory_POMobj.actionfeature());
		String actionfeaturetext = NReport_Edithistory_POMobj.actionfeature().getText();
		if (actionfeaturetext.equalsIgnoreCase("Inserted")) {
			Edit.pass("✅ The data modification feature is functioning as expected  :"+actionfeaturetext);
			Edit.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} else {
			Edit.fail("❌ The data modification feature is not functioning as expected.   :"+actionfeaturetext);
			Edit.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}	
	}
	public void editedtext() throws IOException {
		ExtentTest Edit1 = Edithistory.createNode("Verify that edit history");
		String editedtext = NReport_Edithistory_POMobj.editedtext().getText();
		if (editedtext.equalsIgnoreCase("reflect")) {
			Edit1.pass("✅ The modified text is correctly shown in the panel   :"+editedtext);
			Edit1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} else {
			Edit1.fail("❌ The modified text is not correctly shown in the panel    :"+editedtext);
			Edit1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}
	public void stageowner() throws IOException {
		ExtentTest Edit2 = Edithistory.createNode("Verify that edit history");
		String stageowner = NReport_Edithistory_POMobj.stageowner().getText();
		if (NReport_TestInputManagerobj.StageName.equalsIgnoreCase("C1")) {
			if (stageowner.equalsIgnoreCase("AUTHOR")) {
				Edit2.pass("✅ The stage owner name is correctly shown in the panel   :"+stageowner);
				Edit2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			} else {
				Edit2.fail("❌ The stage owner name is not correctly shown in the panel   :"+stageowner);
				Edit2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		} else {
			if (stageowner.equalsIgnoreCase("AUTHOR")) {
				Edit2.pass("✅ The stage owner name is correctly shown in the panel   :"+stageowner);
				Edit2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			} else {
				Edit2.fail("❌ The stage owner name is not correctly shown in the panel   :"+stageowner);
				Edit2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		}

	}
	public void timestamp() throws IOException, InterruptedException {
		ExtentTest Edit2 = Edithistory.createNode("Verify that edit history");
		String timestamp = NReport_Edithistory_POMobj.timestamp().getText();
		LocalDateTime now = LocalDateTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MMM/yyyy h:mma");
		String formattedDateTime = now.format(formatter).toLowerCase();

		System.out.println(formattedDateTime);


		System.out.println(timestamp);
		System.out.println("Current Date and Time: " + formattedDateTime);
		Edit2.info("Current Date and Time: " + formattedDateTime);
		if (timestamp.equalsIgnoreCase(formattedDateTime)) {
			Edit2.pass("✅ The current date and time is correctly shown in the panel  :"+formattedDateTime+" = "+timestamp);
			Edit2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} else {
			Edit2.fail("❌ The current date and time is not correctly shown in the panel  :"+formattedDateTime+" = "+timestamp);
			Edit2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_Edithistory_POMobj.Edithistoryicon().click();
			Edit2.pass("✅ The Edit History icon is clickable   :");
		} catch (Exception e) {
			Edit2.fail("❌ The Edit History icon is not clickable   :");
			Edit2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}
}

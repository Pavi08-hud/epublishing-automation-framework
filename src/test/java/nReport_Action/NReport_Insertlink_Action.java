	package nReport_Action;

import java.io.IOException;
import org.openqa.selenium.Keys;
import com.aventstack.extentreports.ExtentTest;
import nReport_POM.NReport_InsertEditLink_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;

public class NReport_Insertlink_Action extends NReport_Runner{

	NReport_InsertEditLink_POM NReport_InsertEditLink_POMobj= new NReport_InsertEditLink_POM();
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	ExtentTest Insertlink = extent.createTest("Check if the 'Insert Link' icon in the toolbar is working as expected.");
		
	public void insertbutton() throws InterruptedException, IOException {
		ExtentTest Insertlinkpoint = Insertlink.createNode("Verify that the Insertlink Icon button is clicable feature");
		driver.switchTo().frame(NReport_InsertEditLink_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		int no_of_para_in_article = NReport_InsertEditLink_POMobj.no_of_para().size();
		System.out.println(no_of_para_in_article);

		insertURLpara1 = random.nextInt(no_of_para_in_article)+1;
		System.out.println("insertURLpara1 random number  "+insertURLpara1);
		
		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_InsertEditLink_POMobj.selectpara1());
		Thread.sleep(2000);
		NReport_InsertEditLink_POMobj.selectpara1().click();
		Thread.sleep(2000);
		act
		.sendKeys(Keys.END)
		.build()
		.perform();
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		Thread.sleep(2000);
		try {
			NReport_InsertEditLink_POMobj.Insert_Edit_Link().click();
			Insertlinkpoint.pass("✅ Clicking the 'Insert URL' button works as expected.");
			Insertlinkpoint.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			Insertlinkpoint.fail("❌ Clicking the 'Insert URL' button has no effect."+ e.getMessage());
			Insertlinkpoint.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);

		ExtentTest Insertlinkpoint2 = Insertlink.createNode("Ensure the 'Insert Link' feature can be accessed via the icon.");
		Thread.sleep(2000);
		try {
			NReport_InsertEditLink_POMobj.insertURL().sendKeys("https://www.google.co.in/");
			Insertlinkpoint2.pass("✅ The 'Insert URL' button is accessible.");
		} catch (Exception e) {
			Insertlinkpoint2.fail("❌ The 'Insert URL' option is currently inaccessible."+e.getMessage());
			Insertlinkpoint2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_InsertEditLink_POMobj.insertURLtext().sendKeys("Google");
			Insertlinkpoint2.pass("✅ The 'Insert URL' text field is accessible.");
		} catch (Exception e) {
			Insertlinkpoint2.fail("❌ The 'Insert URL' text field is not accessible to the user."+e.getMessage());
			Insertlinkpoint2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_InsertEditLink_POMobj.insertURLClose().click();
			Insertlinkpoint2.pass("✅ Clicking the 'Insert URL' close button works as expected.");
		} catch (Exception e) {
			Insertlinkpoint2.fail("❌ Clicking the 'Insert URL' close button has no effect."+ e.getMessage());
			Insertlinkpoint2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}
	
	public void insertURL() throws InterruptedException, IOException {
		ExtentTest Insertlinkpoint3 = Insertlink.createNode("Verify that the user can insert a link in the paragraph.");
		driver.switchTo().frame(NReport_InsertEditLink_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		int no_of_para_in_article = NReport_InsertEditLink_POMobj.no_of_para().size();
		System.out.println(no_of_para_in_article);

		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_InsertEditLink_POMobj.selectpara1());
		Thread.sleep(2000);
		NReport_InsertEditLink_POMobj.selectpara1().click();
		Thread.sleep(2000);
		act
		.sendKeys(Keys.END)
		.build()
		.perform();
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		try {
			NReport_InsertEditLink_POMobj.Insert_Edit_Link().click();
			Insertlinkpoint3.pass("✅ The 'Insert URL' button is accessible.");
			Insertlinkpoint3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			Insertlinkpoint3.fail("❌ The 'Insert URL' option is currently inaccessible."+ e.getMessage());
			Insertlinkpoint3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_InsertEditLink_POMobj.insertURL().clear();
			NReport_InsertEditLink_POMobj.insertURL().sendKeys("https://www.google.co.in/");
			Insertlinkpoint3.pass("✅ The insert URL is accecible");
			Insertlinkpoint3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			Insertlinkpoint3.fail("❌ The insert URL is not accecible"+e.getMessage());
			Insertlinkpoint3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_InsertEditLink_POMobj.insertURLtext().clear();
			NReport_InsertEditLink_POMobj.insertURLtext().sendKeys("Google");
			Insertlinkpoint3.pass("✅ The insert URL text is accecible");
		} catch (Exception e) {
			Insertlinkpoint3.fail("❌ The insert URL text is not accecible"+e.getMessage());
			Insertlinkpoint3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_InsertEditLink_POMobj.Insertbutton().click();
			Insertlinkpoint3.pass("✅ The insertURL insert button is clickable");
		} catch (Exception e) {
			Insertlinkpoint3.fail("❌ The insertURL insert button is not clickable"+ e.getMessage());
			Insertlinkpoint3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(3000);
		try {
			NReport_InsertEditLink_POMobj.okbutton().get(0).click();
			Insertlinkpoint3.pass("✅ The ok button is clickable");
			Insertlinkpoint3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			Insertlinkpoint3.fail("❌ The ok button is clickable");
			Insertlinkpoint3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		
	}
	
	public void urlemptyerror() throws InterruptedException, IOException {
		ExtentTest Insertlinkpoint5 = Insertlink.createNode("Verify that when the insert URL is missing, the appropriate error message is displayed.");	
		driver.switchTo().frame(NReport_InsertEditLink_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		int no_of_para_in_article = NReport_InsertEditLink_POMobj.no_of_para().size();
		System.out.println(no_of_para_in_article);

		insertURLpara1 = random.nextInt(no_of_para_in_article)+1;
		System.out.println("insertURLpara1 random number  "+insertURLpara1);
		
		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_InsertEditLink_POMobj.selectpara1());
		Thread.sleep(2000);
		NReport_InsertEditLink_POMobj.selectpara1().click();
		Thread.sleep(2000);
		act
		.sendKeys(Keys.END)
		.build()
		.perform();
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		try {
			NReport_InsertEditLink_POMobj.Insert_Edit_Link().click();
			Insertlinkpoint5.pass("✅ The insertURL button is clickable");
			Insertlinkpoint5.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			Insertlinkpoint5.fail("❌ The insertURL button is not clickable"+ e.getMessage());
			Insertlinkpoint5.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_InsertEditLink_POMobj.insertURLtext().sendKeys("Google");
			Insertlinkpoint5.pass("✅ The insert URL text is accecible");
		} catch (Exception e) {
			Insertlinkpoint5.fail("❌ The insert URL text is not accecible"+e.getMessage());
			Insertlinkpoint5.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_InsertEditLink_POMobj.Insertbutton().click();
			Insertlinkpoint5.pass("✅ The insertURL insert button is clickable");
		} catch (Exception e) {
			Insertlinkpoint5.fail("❌ The insertURL insert button is not clickable"+ e.getMessage());
			Insertlinkpoint5.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		String errormessage = NReport_InsertEditLink_POMobj.messageforaction().getText();
		if (errormessage.equalsIgnoreCase("Please enter a link name.") || 
			    errormessage.equalsIgnoreCase("Please enter a valid URL.")){
			Insertlinkpoint5.pass("✅ Error message is correctly shown  :"+errormessage );
		} else {
			Insertlinkpoint5.fail("❌ Error message is incorrectly shown  :"+errormessage);
			Insertlinkpoint5.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		try {
			NReport_InsertEditLink_POMobj.okbutton().get(0).click();
			Insertlinkpoint5.pass("✅ The ok button is clickable");
			Insertlinkpoint5.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			Insertlinkpoint5.fail("❌ The ok button is clickable");
			Insertlinkpoint5.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}
	
	public void urlwrongerror() throws InterruptedException, IOException {
		ExtentTest Insertlinkpoint6 = Insertlink.createNode("Verify that when the insert URL text is invalid, the appropriate error message is displayed.");	
		driver.switchTo().frame(NReport_InsertEditLink_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		int no_of_para_in_article = NReport_InsertEditLink_POMobj.no_of_para().size();
		System.out.println(no_of_para_in_article);

		insertURLpara1 = random.nextInt(no_of_para_in_article)+1;
		System.out.println("insertURLpara1 random number  "+insertURLpara1);
		
		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_InsertEditLink_POMobj.selectpara1());
		Thread.sleep(2000);
		NReport_InsertEditLink_POMobj.selectpara1().click();
		Thread.sleep(2000);
		act
		.sendKeys(Keys.END)
		.build()
		.perform();
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		try {
			NReport_InsertEditLink_POMobj.Insert_Edit_Link().click();
		} catch (Exception e) {
			Insertlinkpoint6.fail("❌ The insertURL button is not clickable"+ e.getMessage());
			Insertlinkpoint6.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_InsertEditLink_POMobj.insertURL().sendKeys("hgjh");
		} catch (Exception e) {
			Insertlinkpoint6.fail("❌ The insert URL is not accecible"+e.getMessage());
			Insertlinkpoint6.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_InsertEditLink_POMobj.insertURLtext().sendKeys("Google");
		} catch (Exception e) {
			Insertlinkpoint6.fail("❌ The insert URL text is not accecible"+e.getMessage());
			Insertlinkpoint6.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_InsertEditLink_POMobj.Insertbutton().click();
		} catch (Exception e) {
			Insertlinkpoint6.fail("❌ The insertURL insert button is not clickable"+ e.getMessage());
			Insertlinkpoint6.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		String errormessage = NReport_InsertEditLink_POMobj.messageforaction().getText();
		if (errormessage.equalsIgnoreCase("Please enter a valid URL starting with http:// or https://.")) {
			Insertlinkpoint6.pass("✅ Error message is correctly shown  :"+errormessage );
			Insertlinkpoint6.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} else {
			Insertlinkpoint6.fail("❌ Error message is incorrectly shown  :"+errormessage);
			Insertlinkpoint6.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		try {
			NReport_InsertEditLink_POMobj.okbutton().get(0).click();
		} catch (Exception e) {
			Insertlinkpoint6.fail("❌ The ok button is clickable");
			Insertlinkpoint6.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}
	
	public void textemptyerror() throws InterruptedException, IOException {
		ExtentTest Insertlinkpoint7 = Insertlink.createNode("Verify that when the insert URL is missing, the appropriate error message is displayed.");	
		driver.switchTo().frame(NReport_InsertEditLink_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		int no_of_para_in_article = NReport_InsertEditLink_POMobj.no_of_para().size();
		System.out.println(no_of_para_in_article);

		insertURLpara1 = random.nextInt(no_of_para_in_article)+1;
		System.out.println("insertURLpara1 random number  "+insertURLpara1);
		
		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_InsertEditLink_POMobj.selectpara1());
		Thread.sleep(2000);
		NReport_InsertEditLink_POMobj.selectpara1().click();
		Thread.sleep(2000);
		act
		.sendKeys(Keys.END)
		.build()
		.perform();
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		Thread.sleep(2000);
		try {
			NReport_InsertEditLink_POMobj.Insert_Edit_Link().click();
		} catch (Exception e) {
			Insertlinkpoint7.fail("❌ The insertURL button is not clickable"+ e.getMessage());
			Insertlinkpoint7.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_InsertEditLink_POMobj.insertURL().sendKeys("hgjh");
		} catch (Exception e) {
			Insertlinkpoint7.fail("❌ The insert URL is not accecible"+e.getMessage());
			Insertlinkpoint7.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_InsertEditLink_POMobj.insertURLtext().clear();
		} catch (Exception e) {
			Insertlinkpoint7.fail("❌ The insert URL text is not accecible"+e.getMessage());
			Insertlinkpoint7.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		try {
			NReport_InsertEditLink_POMobj.Insertbutton().click();
		} catch (Exception e) {
			Insertlinkpoint7.fail("❌ The insertURL insert button is not clickable"+ e.getMessage());
			Insertlinkpoint7.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		String errormessage = NReport_InsertEditLink_POMobj.messageforaction().getText();
		if (errormessage.equalsIgnoreCase("Please enter a link name.") || 
			    errormessage.equalsIgnoreCase("Please enter a valid URL.")) {
			Insertlinkpoint7.pass("✅ Error message is correctly shown  :"+errormessage);
			Insertlinkpoint7.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} else {
			Insertlinkpoint7.fail("❌ Error message is not correctly shown  :"+errormessage);
			Insertlinkpoint7.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		try {
			NReport_InsertEditLink_POMobj.okbutton().get(0).click();
		} catch (Exception e) {
			Insertlinkpoint7.fail("❌ The ok button is clickable");
			Insertlinkpoint7.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_InsertEditLink_POMobj.CloseMenu().click();;
		} catch (Exception e) {
			Insertlinkpoint7.fail("❌ The closemenu button is clickable");
			Insertlinkpoint7.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}
}

package nReport_Action;

import java.io.IOException;
import org.openqa.selenium.Keys;
import com.aventstack.extentreports.ExtentTest;
import nReport_POM.NReport_Textstylr_POM;
import nReport_Utility.ExtentReportManager;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;

public class NReport_Textstylr_Action extends NReport_Runner{
	NReport_Textstylr_POM NReport_Textstylr_POMobj=new NReport_Textstylr_POM();
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	ExtentTest bold;
	ExtentTest italic;
	ExtentTest underline;
	ExtentTest subscript;
	ExtentTest superscript;

	ExtentTest Uppercase;
	ExtentTest Uppercase1;
	ExtentTest Uppercase2;
	ExtentTest Uppercase3;
	ExtentTest Lowercase;
	ExtentTest Lowercase1;
	ExtentTest Lowercase2;
	ExtentTest Lowercase3;
	ExtentTest Capitalize;
	ExtentTest Capitalize1;
	ExtentTest Capitalize2;
	ExtentTest Smallcaps;
	ExtentTest Smallcaps1;
	ExtentTest Smallcaps2;

	public void singlewordbold() throws InterruptedException, IOException {
		Thread.sleep(2000);
		bold = extent.createTest("Verify that the bold icons");
		ExtentTest bold1 = bold.createNode("Verify bold formatting is applied when a single word is selected and Bold button is clicked.");
		driver.switchTo().frame(NReport_Textstylr_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		int no_of_para_in_article = NReport_Textstylr_POMobj.no_of_para().size();
		System.out.println(no_of_para_in_article);

		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Textstylr_POMobj.selectpara1());
		Thread.sleep(2000);
		NReport_Textstylr_POMobj.selectpara1().click();
		act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN)
		.build()
		.perform();
		Thread.sleep(2000);
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		driver.switchTo().defaultContent();
		try {
			NReport_Textstylr_POMobj.Boldicon().click();
			bold1.pass("✅ Bold icon is clickable");
			bold1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			bold1.fail("❌ Bold icon is not clickable" +e.getMessage());	
			bold1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			System.out.println("Convert an all-lowercase string to small caps.  "+"fail");
			bold1.fail("❌ Selected text is not change to bold");
			bold1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}      
		else {
			System.out.println("Convert an all-lowercase string to small caps.  "+"pass");
			bold1.pass("✅ Selected text is change to bold");
		}

		ExtentTest bold2 = bold.createNode("Verify bold formatting is applied when multiple words are selected and Bold button is clicked.");	

		act.sendKeys(Keys.END).build().perform();
		Thread.sleep(2000);
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		driver.switchTo().defaultContent();
		try {
			NReport_Textstylr_POMobj.Boldicon().click();
			bold2.pass("✅ Bold icon is clickable");
			bold2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			bold2.fail("❌ Bold icon is not clickable" +e.getMessage());
			bold2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			System.out.println("Convert an all-lowercase string to small caps.  "+"fail");
			bold2.fail("❌ Selected text is not change to bold");
			bold2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} else {
			System.out.println("Convert an all-lowercase string to small caps.  "+"pass");
			bold2.pass("✅ Selected text is change to bold");
			bold2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

		ExtentTest bold3 = bold.createNode("Verify that the keyboard shortcut Ctrl + B applies bold formatting to selected text.");	
		act.
		sendKeys(Keys.HOME)
		.build()
		.perform();
		Thread.sleep(2000);
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		try {
			act.keyDown(Keys.CONTROL)
			.keyDown("b")
			.keyUp(Keys.CONTROL).build().perform();
			bold3.pass("✅ cont+B icon is clickable");
			bold3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			bold3.fail("❌ cont+B is not clickable" +e.getMessage());
			bold3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}	
		driver.switchTo().defaultContent();
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			System.out.println("Convert an all-lowercase string to small caps.  "+"fail");
			bold3.fail("❌ Selected text cont+B  is change to bold");
			bold3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} else {
			System.out.println("Convert an all-lowercase string to small caps.  "+"pass");
			bold3.pass("✅ Selected text cont+B  is not change to bold");
			bold3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}
	//Italic

	public void singleworditalic() throws InterruptedException, IOException {
		italic = extent.createTest("Verify that the italic icons");
		ExtentTest Italic1 = italic.createNode("Verify bold formatting is applied when a single word is selected and italic button is clicked.");	
		driver.switchTo().frame(NReport_Textstylr_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Textstylr_POMobj.selectpara2());
		Thread.sleep(2000);
		NReport_Textstylr_POMobj.selectpara2().click();
		Thread.sleep(2000);
		act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN)
		.build()
		.perform();
		Thread.sleep(2000);
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		driver.switchTo().defaultContent();
		try {
			NReport_Textstylr_POMobj.Italicicon().click();
			Italic1.pass("✅ Italic icon is clickable");
			Italic1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			Italic1.fail("❌ Italic icon is not clickable"+e.getMessage());	
			Italic1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			System.out.println("Convert an all-lowercase string to small caps.  "+"fail");
			Italic1.fail("❌ Selected text is not change to Italic");
			Italic1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} else {
			System.out.println("Convert an all-lowercase string to small caps.  "+"pass");
			Italic1.pass("✅ Selected text is change to Italic");
		}

		ExtentTest Italic2 = italic.createNode("Verify bold formatting is applied when multiple words are selected and italic button is clicked.");	
		act.
		sendKeys(Keys.END)
		.build()
		.perform();
		Thread.sleep(2000);
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		driver.switchTo().defaultContent();
		try {
			NReport_Textstylr_POMobj.Italicicon().click();
			Italic2.pass("✅ Italic icon is clickable");
			Italic2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			Italic2.fail("❌ Italic icon is not clickable"+e.getMessage());
			Italic2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			System.out.println("Convert an all-lowercase string to small caps.  "+"fail");
			Italic2.fail("❌ Selected text is not change to Italic");
			Italic2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} else {
			System.out.println("Convert an all-lowercase string to small caps.  "+"Italic");
			Italic2.pass("✅ Selected text is change to Italic");
			Italic2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

		ExtentTest Italic3 = italic.createNode("Verify that the keyboard shortcut Ctrl + i applies bold formatting to selected text.");	
		act.
		sendKeys(Keys.HOME)
		.build()
		.perform();
		Thread.sleep(2000);
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		try {
			act.keyDown(Keys.CONTROL)
			.keyDown("i")
			.keyUp(Keys.CONTROL).build().perform();
			Italic3.pass("✅ cont+I icon is clickable");
			Italic3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			Italic3.fail("❌ cont+I is not clickable"+e.getMessage());
			Italic3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}	
		driver.switchTo().defaultContent();
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			System.out.println("Convert an all-lowercase string to small caps.  "+"fail");
			Italic3.fail("❌ Selected text cont+I is not change to bold");
			Italic3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} else {
			System.out.println("Convert an all-lowercase string to small caps.  "+"pass");
			Italic3.pass("✅ Selected text cont+B  is change to bold");
			Italic3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}

	//underline

	public void singlewordunderline() throws InterruptedException, IOException {
		underline = extent.createTest("Verify that the underline icons");
		ExtentTest underline1 = underline.createNode("Verify bold formatting is applied when a single word is selected and underline button is clicked.");	
		driver.switchTo().frame(NReport_Textstylr_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Textstylr_POMobj.selectpara3());
		Thread.sleep(2000);
		NReport_Textstylr_POMobj.selectpara3().click();
		Thread.sleep(2000);
		act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN)
		.build()
		.perform();
		Thread.sleep(2000);
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		driver.switchTo().defaultContent();
		try {
			NReport_Textstylr_POMobj.Underlineicon().click();
			underline1.pass("✅ underline icon is clickable");
			underline1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			underline1.fail("❌ underline icon is not clickable"+e.getMessage());	
			underline1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			System.out.println("Convert an all-lowercase string to small caps.  "+"fail");
			underline1.fail("❌ Selected text is change to underline");
			underline1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} else {
			System.out.println("Convert an all-lowercase string to small caps.  "+"pass");
			underline1.pass("✅ Selected text is not change to underline");
		}

		ExtentTest underline2 = underline.createNode("Verify bold formatting is applied when multiple words are selected and underline button is clicked.");	

		act.
		sendKeys(Keys.END)
		.build()
		.perform();
		Thread.sleep(2000);
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		driver.switchTo().defaultContent();
		try {
			NReport_Textstylr_POMobj.Underlineicon().click();
			underline2.pass("✅ underline icon is clickable");
			underline2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			underline2.fail("❌ underline icon is not clickable"+e.getMessage());
			underline2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			underline2.fail("❌ Selected text is not change to underline");
			underline2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} else {
			underline2.pass("✅ Selected text is change to underline");
			underline2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

		ExtentTest underline3 = underline.createNode("Verify that the keyboard shortcut Ctrl + u applies bold formatting to selected text.");	

		act.
		sendKeys(Keys.HOME)
		.build()
		.perform();
		Thread.sleep(2000);
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		try {
			act.keyDown(Keys.CONTROL)
			.keyDown("u")
			.keyUp(Keys.CONTROL).build().perform();
			underline3.pass("✅ cont+u icon is clickable");
			underline3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			underline3.fail("❌ cont+u is not clickable"+e.getMessage());
			underline3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}	
		driver.switchTo().defaultContent();
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			underline3.fail("❌ Selected text cont+B  is change to underline");
			underline3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} 
		else {
			underline3.pass("✅ Selected text cont+B  is not change to underline");
			underline3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

	}

	//subscript

	public void singlewordsubscript() throws InterruptedException, IOException {
		subscript = extent.createTest("Verify that the superscript icons");
		ExtentTest subscriptss1 = subscript.createNode("Verify bold formatting is applied when a single word is selected and subscript button is clicked.");	
		driver.switchTo().frame(NReport_Textstylr_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Textstylr_POMobj.selectpara4());
		Thread.sleep(2000);
		NReport_Textstylr_POMobj.selectpara4().click();
		Thread.sleep(2000);
		act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN)
		.build()
		.perform();
		Thread.sleep(2000);
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		driver.switchTo().defaultContent(); 
		try {
			NReport_Textstylr_POMobj.Subscripticon().click();
			subscriptss1.pass("✅ subscript icon is clickable");
			subscriptss1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			subscriptss1.fail("❌ subscript icon is not clickable"+e.getMessage());	
			subscriptss1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			subscriptss1.fail("❌ Selected text is not change to subscript");
			subscriptss1.addScreenCaptureFromPath (ScreenshotUtilobj.captureScreenshot(driver));
		} else {
			subscriptss1.pass("✅ Selected text is change to subscript");
		}

		ExtentTest subscript2 = subscript.createNode("Verify bold formatting is applied when multiple words are selected and subscript button is clicked.");	

		act.
		sendKeys(Keys.END)
		.build()
		.perform();
		Thread.sleep(2000);
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		driver.switchTo().defaultContent();
		try {
			NReport_Textstylr_POMobj.Subscripticon().click();
			subscript2.pass("✅ subscript icon is clickable");
			subscript2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			subscript2.fail("❌ subscript icon is not clickable"+e.getMessage());
			subscript2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			subscript2.fail("❌ Selected text is not change to subscript");
			subscript2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} else {
			subscript2.pass("✅ Selected text is change to subscript");
			subscript2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

	}
	//			public void wordboldsubscript() throws InterruptedException, IOException {
	//				ExtentTest subscript3 = test5.createNode("Verify bold formatting is applied when a single word is selected and superscript button is clicked.");	
	//				driver.switchTo().frame(NReport_Textstylr_POMobj.iframebodytext());
	//				Thread.sleep(2000);
	//				executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	//				Thread.sleep(2000);
	//
	//				executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Textstylr_POMobj.selectpara4());
	//				Thread.sleep(2000);
	//				NReport_Textstylr_POMobj.selectpara4().click();
	//				act.
	//				sendKeys(Keys.ARROW_UP)
	//				.build()
	//				.perform();
	//				Thread.sleep(2000);
	//				act.keyDown(Keys.SHIFT)
	//				.sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT)
	//				.keyUp(Keys.SHIFT)
	//				.build()
	//				.perform();
	//				try {
	//					act.keyDown(Keys.CONTROL)
	//			        .keyDown("b")
	//					.keyUp(Keys.CONTROL).build().perform();
	//					NReport_Textstylr_POMobj.article().click();
	//					subscript3.pass("✅ cont+B icon is clickable");
	//					subscript3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
	//				} catch (Exception e) {
	//					subscript3.fail("❌ cont+B is not clickable");
	//					subscript3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
	//				}	
	//				driver.switchTo().defaultContent();
	//				if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
	//					NReport_Textstylr_POMobj.okbutton().get(0).click();
	//					System.out.println("Convert an all-lowercase string to small caps.  "+"fail");
	//					subscript3.fail("❌ Selected text cont+B  is change to bold");
	//					subscript3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
	//				} else {
	//					System.out.println("Convert an all-lowercase string to small caps.  "+"pass");
	//					subscript3.pass("✅ Selected text cont+B  is not change to bold");
	//					subscript3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
	//				}
	//
	//			}

	//Superscript


	public void singlewordSuperscript() throws InterruptedException, IOException {
		superscript = extent.createTest("Verify that the subscript icons");
		ExtentTest Superscript1 = superscript.createNode("Verify bold formatting is applied when a single word is selected and superscript button is clicked.");	
		driver.switchTo().frame(NReport_Textstylr_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Textstylr_POMobj.selectpara5());
		Thread.sleep(2000);
		NReport_Textstylr_POMobj.selectpara5().click();
		Thread.sleep(2000);
		act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN)
		.build()
		.perform();
		Thread.sleep(2000);
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		driver.switchTo().defaultContent();
		try {
			NReport_Textstylr_POMobj.Superscripticon().click();
			Superscript1.pass("✅ superscript icon is clickable");
			Superscript1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			Superscript1.fail("❌ superscript icon is not clickable"+e.getMessage());	
			Superscript1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			Superscript1.fail("❌ Selected text is not change to superscript");
			Superscript1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} else {
			Superscript1.pass("✅ Selected text is change to superscript");
		}

		ExtentTest Superscript2 = superscript.createNode("Verify bold formatting is applied when multiple words are selected and superscript button is clicked.");	

		act.
		sendKeys(Keys.END)
		.build()
		.perform();
		Thread.sleep(2000);
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		try {
			NReport_Textstylr_POMobj.Superscripticon().click();
			Superscript2.pass("✅ superscript icon is clickable");
			Superscript2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (Exception e) {
			Superscript2.fail("❌ superscript icon is not clickable"+e.getMessage());
			Superscript2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			Superscript2.fail("❌ Selected text is not change to superscript");
			Superscript2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} else {
			Superscript2.pass("✅ Selected text is change to superscript");
			Superscript2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

	}
	//			public void wordboldSuperscript() throws InterruptedException, IOException {
	//				ExtentTest node3 = test6.createNode("buttons");	
	//				driver.switchTo().frame(NReport_Textstylr_POMobj.iframebodytext());
	//				Thread.sleep(2000);
	//				executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	//				Thread.sleep(2000);
	//
	//				executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Textstylr_POMobj.selectpara5());
	//				Thread.sleep(2000);
	//				NReport_Textstylr_POMobj.selectpara5().click();
	//				act.
	//				sendKeys(Keys.ARROW_UP)
	//				.build()
	//				.perform();
	//				Thread.sleep(2000);
	//				act.keyDown(Keys.SHIFT)
	//				.sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT).sendKeys(Keys.ARROW_LEFT)
	//				.keyUp(Keys.SHIFT)
	//				.build()
	//				.perform();
	//				try {
	//					act.keyDown(Keys.CONTROL)
	//			        .keyDown("b")
	//					.keyUp(Keys.CONTROL).build().perform();
	//					NReport_Textstylr_POMobj.article().click();
	//					node3.pass("✅ cont+B icon is clickable");
	//					node3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
	//				} catch (Exception e) {
	//					node3.fail("❌ cont+B is not clickable");
	//					node3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
	//				}	
	//				driver.switchTo().defaultContent();
	//				if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
	//					NReport_Textstylr_POMobj.okbutton().get(0).click();
	//					System.out.println("Convert an all-lowercase string to small caps.  "+"fail");
	//					node3.fail("❌ Selected text cont+B  is change to bold");
	//					node3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
	//				} else {
	//					System.out.println("Convert an all-lowercase string to small caps.  "+"pass");
	//					node3.pass("✅ Selected text cont+B  is not change to bold");
	//					node3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
	//				}
	//
	//			}


	//Uppercase

	public void AAUppercase() throws InterruptedException, IOException {
		Uppercase = extent.createTest("Verify that the Uppercase icons");
		Uppercase1 = Uppercase.createNode("verify that uppercase formatting is correctly applied when a single word is selected and the uppercase button is selected");
		Thread.sleep(2000);
		driver.switchTo().frame(NReport_Textstylr_POMobj.iframebodytext());
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(1000);
		int NoOfParagraphinarticle = NReport_Textstylr_POMobj.NoOfParagraph().size();
		System.out.println(NoOfParagraphinarticle);
		Uppercase1.info("Number of Paragraph in this article" +NoOfParagraphinarticle);



		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Textstylr_POMobj.selectparas1());
			Thread.sleep(2000);
			NReport_Textstylr_POMobj.selectparas1().click();
			Thread.sleep(1000);
			Uppercase1.pass("✅ Para is clickable");
			//Uppercase1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		} catch (InterruptedException e) {
			Uppercase1.fail("❌ Para is not clickable"+e.getMessage());
			Uppercase1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		}
		act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN)
		.build()
		.perform();

		NReport_Textstylr_POMobj.selectparas1().sendKeys("acceptable");
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		driver.switchTo().defaultContent();
		Thread.sleep(2000);

		try {
			NReport_Textstylr_POMobj.UppercaseButton().click();
			Thread.sleep(2000);
			NReport_Textstylr_POMobj.UppercaseButton().click();
			Uppercase1.pass("✅ Uppercase is clickable");
			//		Uppercase1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (InterruptedException e) {
			Uppercase1.fail("❌ Uppercase is not clickable"+e.getMessage());
			Uppercase1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			Uppercase1.fail("❌ Selected text is not change to bold");
			Uppercase1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}      
		else {
			Uppercase1.pass("✅ Selected text is change to bold");
		}
		
		Thread.sleep(2000);
		Uppercase2 = Uppercase.createNode("verify that another scenario uppercase formatting is correctly applied when a single word is selected and the uppercase button is selected");

//		driver.switchTo().frame(NReport_Textstylr_POMobj.iframebodytext());
//		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
//		Thread.sleep(1000);
//
//		try {
//			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Textstylr_POMobj.selectparas1());
//			Thread.sleep(2000);
//			NReport_Textstylr_POMobj.selectparas1().click();
//			Thread.sleep(1000);
//			Uppercase2.pass("✅ Para2 is clickable");
//			//		Uppercase2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
//		} catch (InterruptedException e) {
//			Uppercase2.fail("❌ Para2 is not clickable");
//			Uppercase2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
//		}
		act.
		sendKeys(Keys.END)
		.build()
		.perform();
		act.sendKeys("Added").build().perform();

		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		driver.switchTo().defaultContent();

		Thread.sleep(1000);
		try {
			Thread.sleep(3000);
			NReport_Textstylr_POMobj.UppercaseButton().click();
			Uppercase2.pass("✅ Uppercase is clickable");
			//			Uppercase2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		} catch (InterruptedException e) {
			Uppercase2.fail("❌ Uppercase is not clickable");
			Uppercase2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			Uppercase2.fail("❌ Selected text is not change to bold");
			Uppercase2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}      
		else {
			Uppercase2.pass("✅ Selected text is change to bold");
		}

		Thread.sleep(2000);
		Uppercase3 = Uppercase.createNode("Verify that uppercase formatting is correctly applied when the first character is lowercase and the remaining characters are uppercase");

		act.sendKeys("vARIABLE").build().perform();
//		NReport_Textstylr_POMobj.selectparas1().sendKeys("vARIABLE");

		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();

		try {
			Thread.sleep(1000);
			NReport_Textstylr_POMobj.UppercaseButton().click();
			Uppercase3.pass("✅ Uppercase button is clickable");
			//			Uppercase3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (InterruptedException e) {
			Uppercase3.pass("❌ Uppercase button is not clickable");
			Uppercase3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			Uppercase3.fail("❌ Selected text is not change to bold");
			Uppercase3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}      
		else {
			Uppercase3.pass("✅ Selected text is change to bold");
		}

	}

	//Lowecase
	public void aaLowercase() throws InterruptedException, IOException {
		Lowercase = extent.createTest("Verify that the Lowercase icons");
		Lowercase1 = Lowercase.createNode("verify that Lowercase formatting is working correctly, on when single word is selected ");
		Thread.sleep(2000);
		driver.switchTo().frame(NReport_Textstylr_POMobj.iframebodytext());
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(1000);

		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Textstylr_POMobj.selectparas2());
			Thread.sleep(2000);
			NReport_Textstylr_POMobj.selectparas2().click();
			Lowercase1.pass("✅ Para1 button is clickable");
			//		Lowercase1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (InterruptedException e) {
			Lowercase1.pass("❌ Para1 button is not clickable");
			Lowercase1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		}
		Thread.sleep(2000);
		act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN)
		.build()
		.perform();
		NReport_Textstylr_POMobj.selectparas2().sendKeys("LATERAL");
		act.keyDown(Keys.ARROW_UP);
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		driver.switchTo().defaultContent();
		Thread.sleep(2000);
		try {
			Thread.sleep(1000);
			NReport_Textstylr_POMobj.LowercaseeButton().click();
			Lowercase1.pass("✅ Lowercase button is clickable");
			//			Lowercase1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		} catch (InterruptedException e) {
			Lowercase1.pass("❌ Lowercase button is not clickable");
			Lowercase1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}		
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			Lowercase1.fail("❌ Selected text is not change to bold");
			Lowercase1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}      
		else {
			Lowercase1.pass("✅ Selected text is change to bold");
		}

		Lowercase2 = Lowercase.createNode("Verify that lowercase formatting works correctly with other combinations");

		Thread.sleep(2000);
//		driver.switchTo().frame(NReport_Textstylr_POMobj.iframebodytext());
//		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
//		Thread.sleep(1000);
//
//		try {
//			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Textstylr_POMobj.selectparas2());
//			Thread.sleep(2000);
//			NReport_Textstylr_POMobj.selectparas2().click();
//			Thread.sleep(1000);
//			Lowercase2.pass("✅ Para2 button is clickable");
//			//		Lowercase2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
//		} catch (InterruptedException e) {
//			Lowercase2.pass("❌ Para2 button is not clickable");
//			Lowercase2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
//		}

		act.sendKeys("daTA").build().perform();
//		NReport_Textstylr_POMobj.selectparas2().sendKeys("daTA");

		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		driver.switchTo().defaultContent();

		try {
			Thread.sleep(2000);
			NReport_Textstylr_POMobj.LowercaseeButton().click();
			Lowercase2.pass("✅ Lowercase button is clickable");
			//			Lowercase2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));	
		} catch (InterruptedException e) {
			Lowercase2.pass("❌ Lowercase button is not clickable");
			Lowercase2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			Lowercase2.fail("❌ Selected text is not change to bold");
			Lowercase2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}      
		else {
			Lowercase2.pass("✅ Selected text is change to bold");
		}
		
		Thread.sleep(2000);
		Lowercase3 = Lowercase.createNode("verify that Lowercase formatting is working correctly, on when single word is selected ");

//		driver.switchTo().frame(NReport_Textstylr_POMobj.iframebodytext());
//		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
//		Thread.sleep(1000);
//
//		try {
//			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Textstylr_POMobj.selectparas2());
//			Thread.sleep(2000);
//			NReport_Textstylr_POMobj.selectparas2().click();
//			Thread.sleep(1000);
//			Lowercase3.pass("✅ Para3 button is clickable");
//			//		Lowercase3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
//		} catch (InterruptedException e) {
//			Lowercase3.pass("❌ Para2 button is clickable");
//			Lowercase3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
//		}

		act.sendKeys("LoWERcASE").build().perform();
//		NReport_Textstylr_POMobj.selectparas2().sendKeys("LoWERcASE");

		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		driver.switchTo().defaultContent();

		try {
			Thread.sleep(2000);
			NReport_Textstylr_POMobj.LowercaseeButton().click();
			Lowercase3.pass("✅ Lowercase button is clickable");
			//			Lowercase3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));	
		} catch (InterruptedException e) {
			Lowercase3.pass("❌ Lowercase button is not clickable");
			Lowercase3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			Lowercase3.fail("❌ Selected text is not change to bold");
			Lowercase3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}      
		else {
			Lowercase3.pass("✅ Selected text is change to bold");
		}
	}

	//	Capitalize
	public void AaCapitalize() throws InterruptedException, IOException {
		Capitalize = extent.createTest("Verify that the Capitalize icons");
		Capitalize1 = Capitalize.createNode("verify that Capitalize formatting is working correctly, on when single word is selected ");

		Thread.sleep(2000);
		driver.switchTo().frame(NReport_Textstylr_POMobj.iframebodytext());
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(1000);

		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Textstylr_POMobj.selectparas3());
			Thread.sleep(2000);
			NReport_Textstylr_POMobj.selectparas3().click();
			Thread.sleep(1000);
			Capitalize1.pass("✅ Para1 button is clickable");
			//			Capitalize1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		} catch (InterruptedException e) {
			Capitalize1.pass("❌ Para1 button is not clickable");
			Capitalize1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		}
		Thread.sleep(2000);
		act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN)
		.build()
		.perform();

		NReport_Textstylr_POMobj.selectparas3().sendKeys("unique");

		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		driver.switchTo().defaultContent();

		try {
			Thread.sleep(1000);
			NReport_Textstylr_POMobj.CapitalizedButton().click();
			Capitalize1.pass("✅ Capitalize button is clickable");
			//				Capitalize1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		} catch (InterruptedException e) {
			Capitalize1.pass("❌ Capitalize button is clickable");
			Capitalize1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			Capitalize1.fail("❌ Selected text is not change to bold");
			Capitalize1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}      
		else {
			Capitalize1.pass("✅ Selected text is change to bold");
		}

		Capitalize2 = Capitalize.createNode("Verify that Capitalize formatting works correctly with other combinations ");

		Thread.sleep(2000);
//		driver.switchTo().frame(NReport_Textstylr_POMobj.iframebodytext());
//		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
//		Thread.sleep(1000);
//
//		try {
//			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Textstylr_POMobj.selectparas3());
//			Thread.sleep(2000);
//			NReport_Textstylr_POMobj.selectparas3().click();
//			Thread.sleep(1000);
//			Capitalize2.pass("✅ Para2 button is clickable");
//			//			Capitalize2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
//
//		} catch (InterruptedException e) {
//			Capitalize2.pass("❌ Para2 button is clickable");
//			Capitalize2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
//		}
		act.sendKeys(Keys.END).build().perform();
		Thread.sleep(2000);
		act.sendKeys("₮est").build().perform();
//		NReport_Textstylr_POMobj.selectparas3().sendKeys("₮est");

		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		try {
			Thread.sleep(2000);
			NReport_Textstylr_POMobj.CapitalizedButton().click();
			Capitalize2.pass("✅ Capitalize button is clickable");
			//				Capitalize2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		} catch (InterruptedException e) {
			Capitalize2.pass("❌ Capitalize  button is not clickable");
			Capitalize2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			Capitalize2.fail("❌ Selected text is not change to bold");
			Capitalize2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}      
		else {
			Capitalize2.pass("✅ Selected text is change to bold");
		}
	}


	//	Smallcaps

	public void TTSmallcaps() throws InterruptedException, IOException {
		Smallcaps = extent.createTest("Verify that the smallcaps icons");

		Smallcaps1 = Smallcaps.createNode("verify that Smallcaps formatting is working correctly, on when single word is selected ");

		Thread.sleep(2000);
		driver.switchTo().frame(NReport_Textstylr_POMobj.iframebodytext());
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(1000);

		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Textstylr_POMobj.selectparas4());
			Thread.sleep(2000);
			NReport_Textstylr_POMobj.selectparas4().click();
			Thread.sleep(1000);
			Smallcaps1.pass("✅ Para1 button is clickable");
			//			Smallcaps1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		} catch (InterruptedException e) {
			Smallcaps1.pass("❌ Para1  button is not clickable");
			Smallcaps1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		}
		Thread.sleep(2000);
		act.sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ARROW_DOWN)
		.build()
		.perform();
		
		NReport_Textstylr_POMobj.selectparas4().sendKeys("offers");

		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		driver.switchTo().defaultContent();
		try {
			Thread.sleep(2000);
			NReport_Textstylr_POMobj.SmallcapsButton().click();
			Smallcaps1.pass("✅ Smallcaps button is clickable");
			//				Smallcaps1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		} catch (InterruptedException e) {
			Smallcaps1.pass("❌ Smallcaps  button is not clickable");
			Smallcaps1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			Smallcaps1.fail("❌ Selected text is not change to bold");
			Smallcaps1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}      
		else {
			Smallcaps1.pass("✅ Selected text is change to bold");
		}

		Smallcaps2 = Smallcaps.createNode("Verify that Smallcaps formatting works correctly with other combinations ");

		Thread.sleep(2000);
//		driver.switchTo().frame(NReport_Textstylr_POMobj.iframebodytext());
//		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
//		Thread.sleep(1000);
//
//		try {
//			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Textstylr_POMobj.selectparas4());
//			Thread.sleep(2000);
//			NReport_Textstylr_POMobj.selectparas4().click();
//			Thread.sleep(1000);
//			Smallcaps2.pass("✅ Para2 button is clickable");
//			//			Smallcaps2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
//
//		} catch (InterruptedException e) {
//			Smallcaps2.pass("❌ Para2 button is not clickable");
//			Smallcaps2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
//
//		}
		act.sendKeys(Keys.HOME).build().perform();
		act.sendKeys("OFFERS").build().perform();
//		NReport_Textstylr_POMobj.selectparas4().sendKeys("OFFERS");
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();

		try {
			Thread.sleep(1000);
			NReport_Textstylr_POMobj.SmallcapsButton().click();
			Thread.sleep(3000);
			Smallcaps2.pass("✅ Smallcaps button is clickable");
			//				Smallcaps2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		} catch (InterruptedException e) {
			Smallcaps2.pass("❌ Smallcaps  button is not clickable");
			Smallcaps2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		}
		if (!NReport_Textstylr_POMobj.okbutton().isEmpty() && NReport_Textstylr_POMobj.okbutton().get(0).isDisplayed()) {
			NReport_Textstylr_POMobj.okbutton().get(0).click();
			Smallcaps2.fail("❌ Selected text is not change to bold");
			Smallcaps2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}      
		else {
			Smallcaps2.pass("✅ Selected text is change to bold");
		}
	}


}

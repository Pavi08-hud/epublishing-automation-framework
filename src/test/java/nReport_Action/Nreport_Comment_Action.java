package nReport_Action;

import java.io.IOException;

import org.openqa.selenium.Keys;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.Nreport_Comment_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;

public class Nreport_Comment_Action extends NReport_Runner{

	Nreport_Comment_POM Nreport_Comment_POMobj=new Nreport_Comment_POM();
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	ExtentTest verifycomment = extent.createTest("Verify that the comment in panel");

	public void AddComments() throws InterruptedException, IOException {
		ExtentTest addcomment1 = verifycomment.createNode("verify that comment functionality is working correctly");

		driver.switchTo().frame(Nreport_Comment_POMobj.iframebodytext());
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);

		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_Comment_POMobj.selectpara5());
			Thread.sleep(2000);
			Nreport_Comment_POMobj.selectpara5().click();
			Thread.sleep(1000);
			addcomment1.pass("✅ Check Random paragraph  is clickable");
		} catch (InterruptedException e) {
			addcomment1.fail("❌ Check Random paragraph is not clickable");
			addcomment1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		act.sendKeys(Keys.END).build().perform();
		driver.switchTo().defaultContent();
		try {
			Nreport_Comment_POMobj.ToolbarComments().click();
			Thread.sleep(2000);
			addcomment1.pass("✅ comments icon is clickable");
		} catch (InterruptedException e) {
			addcomment1.fail("❌ comments icon is not clickable");
			addcomment1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {

			Nreport_Comment_POMobj.GreekHeader().click();
			Thread.sleep(2000);	
			Nreport_Comment_POMobj.LetterHeader().click();
			Thread.sleep(2000);	
			Nreport_Comment_POMobj.ArrowHeader().click();
			Thread.sleep(2000);	
			Nreport_Comment_POMobj.MathematicsHeader().click();
			Thread.sleep(2000);	
			Nreport_Comment_POMobj.GeometricHeader().click();
			Thread.sleep(2000);	
			Nreport_Comment_POMobj.CurrencyHeader().click();
			Thread.sleep(2000);	
//			Nreport_Comment_POMobj.OthersHeader().click();
//			Thread.sleep(2000);	
			Nreport_Comment_POMobj.InsideComment().click();
			Thread.sleep(2000);
			Nreport_Comment_POMobj.FormatHeader().click();
			
			addcomment1.pass("✅ Comments formatting tab are clickable");
		} catch (InterruptedException e) {
			addcomment1.fail("❌ Comments formatting tab are not clickable");
			addcomment1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Nreport_Comment_POMobj.InsideComment().sendKeys("Please update this section");
		Thread.sleep(2000);
		act.keyDown(Keys.SHIFT)
		.sendKeys(Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT)
		.keyUp(Keys.SHIFT)
		.build()
		.perform();
		Thread.sleep(2000);
		addcomment1.pass("Comments has inserted");

		Nreport_Comment_POMobj.CommentBold().click();
		Thread.sleep(2000);
		Nreport_Comment_POMobj.CommentItalic().click();;
		Thread.sleep(2000);
		Nreport_Comment_POMobj.CommentUnderline().click();;
		Thread.sleep(2000);
		Nreport_Comment_POMobj.CommentSubscript().click();;
		Thread.sleep(2000);
		Nreport_Comment_POMobj.Commentsuperscript().click();
		addcomment1.pass("All the formating such as Bold, Italic, underline, Superscript,subscript has been applied");
		Thread.sleep(2000);
		Nreport_Comment_POMobj.CommentSubmit().click();
		addcomment1.pass("Submit button has clicked");
	}  

	public void warningmsg() throws InterruptedException, IOException {

		ExtentTest addcomment2 = verifycomment.createNode("Verify Empty comments should not be accepted inside the common box");

		driver.switchTo().frame(Nreport_Comment_POMobj.iframebodytext());
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);


		executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_Comment_POMobj.selectpara5());
		Thread.sleep(2000);
		Nreport_Comment_POMobj.selectpara5().click();
		Thread.sleep(1000);
		act.sendKeys(Keys.END).build().perform();

		driver.switchTo().defaultContent();

		try {
			Nreport_Comment_POMobj.ToolbarComments().click();
			addcomment2.pass("✅ Comment box should be clickable");
		} catch (Exception e) {
			addcomment2.fail("❌ Cancel button is not clickable");
			addcomment2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(5000);
		Nreport_Comment_POMobj.InsideComment().sendKeys("Empty Comments");
		Thread.sleep(2000);
		Nreport_Comment_POMobj.InsideComment().clear();
		Thread.sleep(2000);
		Nreport_Comment_POMobj.CommentSubmit().click();
		String CommentWarningMessage = Nreport_Comment_POMobj.EmptyCommentWarning().getText();
		System.out.println(CommentWarningMessage);

		if (CommentWarningMessage.equalsIgnoreCase("Please enter the comments")) {
			addcomment2.pass("✅ Warning message Ok button is clickable");
			System.out.println("PASS");
		} else {
			addcomment2.fail("❌ Warning message Ok button is not clickable");
			System.out.println("FAIL");
		}
		Thread.sleep(2000);


		try {
			Nreport_Comment_POMobj.WarningButtonOk().click();
			addcomment2.pass("✅ Warning message Ok button is clickable");
		} catch (Exception e) {
			addcomment2.fail("❌ Warning message Ok button is not clickable");
			addcomment2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		addcomment2.pass("Empty comment doesn't accepts");

		Thread.sleep(2000);

		try {
			Nreport_Comment_POMobj.CommentCancel().click();
			addcomment2.pass("✅ Cancel button is clickable");
		} catch (Exception e) {
			addcomment2.fail("❌ Cancel button is not clickable");
			addcomment2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}


	}

}

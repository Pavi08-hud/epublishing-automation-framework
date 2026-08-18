package nReport_Action;

import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.NReport_FigTable_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;

public class NReport_FigTable_Action extends NReport_Runner{

	NReport_FigTable_POM NReport_FigTable_POMobj=new NReport_FigTable_POM();
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	ExtentTest figurreplace = extent.createTest("Verify that the AQ icons");
	
	public void replacefig() throws IOException, InterruptedException {
		ExtentTest figurreplace1 = figurreplace.createNode("Verify that the figure replacement");
		driver.switchTo().frame(NReport_FigTable_POMobj.iframebodytext());
		executor.executeScript("arguments[0].scrollIntoView(true);", NReport_FigTable_POMobj.figurereplacementicon());
		NReport_FigTable_POMobj.figurereplacementicon().click();
		driver.switchTo().defaultContent();
		
		try {
			executor.executeScript("arguments[0].click();", NReport_FigTable_POMobj.choosefile());
			figurreplace1.pass("✅ Choose File' in the attachment area works as expected when clicked.");
		} catch (Exception e) {
			figurreplace1.fail("❌ Choose File' in the attachment section is not clickable." +e.getMessage());	
			figurreplace1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

		Thread.sleep(2000);
		String attachmentfile = pro.getProperty("attachmentfile");
		String filePath = attachmentfile;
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
			NReport_FigTable_POMobj.Update().click();
			figurreplace1.pass("✅ The 'Update' action under attachments is functioning correctly.");
		} catch (Exception e) {
			figurreplace1.fail("❌ The 'Update' option in the attachment section is not clickable." +e.getMessage());	
			figurreplace1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(4000);
	}
	
	public void tablefootnote() throws InterruptedException {
		ExtentTest figurreplace2 = figurreplace.createNode("Verify that the table footnote");
		
		driver.switchTo().frame(NReport_FigTable_POMobj.iframebodytext());
		Thread.sleep(2000);
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);", NReport_FigTable_POMobj.tabledata());
			act.moveToElement(NReport_FigTable_POMobj.tabledata()).contextClick(NReport_FigTable_POMobj.tabledata()).build().perform();
			figurreplace2.pass("✅ The paragraph is rightclickable");
		} catch (Exception e) {
			figurreplace2.fail("❌ The paragraph is not rightclickable"+e.getMessage());
		}
		driver.switchTo().defaultContent();
		NReport_FigTable_POMobj.TableFootNote().click();
		Thread.sleep(2000);
		NReport_FigTable_POMobj.textareatablefootnote().sendKeys("Teacher content knowledge is considered an essential condition for effective teaching and promotion of successful student learning");
		NReport_FigTable_POMobj.addtablefootnote().click();
		Thread.sleep(2000);
		driver.switchTo().frame(NReport_FigTable_POMobj.iframebodytext());
		Thread.sleep(2000);
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);", NReport_FigTable_POMobj.tabledata2());
			act.moveToElement(NReport_FigTable_POMobj.tabledata2()).contextClick(NReport_FigTable_POMobj.tabledata2()).build().perform();
			figurreplace2.pass("✅ The paragraph is rightclickable");
		} catch (Exception e) {
			figurreplace2.fail("❌ The paragraph is not rightclickable"+e.getMessage());
		}
		driver.switchTo().defaultContent();
		NReport_FigTable_POMobj.TableFootNote().click();
		Thread.sleep(2000);
		WebElement selectlabletype = NReport_FigTable_POMobj.selectlabletype();
		Select sl=new Select(selectlabletype);
		sl.selectByVisibleText("Alpha");
		NReport_FigTable_POMobj.textareatablefootnote().sendKeys("Teacher content knowledge is considered an essential condition for effective teaching and promotion of successful student learning");
		NReport_FigTable_POMobj.addtablefootnote().click();
	}
}

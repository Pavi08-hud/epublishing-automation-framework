package nReport_Action;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.NReport_Footnote_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;
public class NReport_Footnote_Action extends NReport_Runner{
		
		NReport_Footnote_POM NReport_Footnote_POMobj= new NReport_Footnote_POM();
		
		ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
		ExtentTest Footnoteverify = extent.createTest("Verify the Footnote functionality in the article");
		public int no_of_Footnoteinpanel;
		public int no_of_Footnoteinbody;
		public int no_of_Footnotecitationinpanel;
		public int no_of_Footnotecitationinbody;
		public int no_of_Footnotecitationafter;
		public int no_of_Footnotepanel;
		//	ExtentTest No_of_Footnote;
		//	ExtentTest highlight_Footnote;
		//	ExtentTest citationinpanel;
		//	ExtentTest citaionsclick;
		//	ExtentTest addcitationFootnote;
		//	ExtentTest deleteFootnotecitation;
		int size;
	 
		public void No_of_Footnote() throws InterruptedException, IOException {
	 
			ExtentTest No_of_Footnote1 = Footnoteverify.createNode("Verify the number of Footnotes included in the article");
			Thread.sleep(3000);
			driver.switchTo().frame(NReport_Footnote_POMobj.iframebodytext());
			Thread.sleep(2000);
			executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
			Thread.sleep(2000);
			size = NReport_Footnote_POMobj.no_of_Footnotebody().size();
			No_of_Footnote1.info("No.of.Footnote  :"+size);
			Thread.sleep(2000);
			driver.switchTo().defaultContent();
			try {
				NReport_Footnote_POMobj.Footnoteleftpanel().click();
				No_of_Footnote1.pass("✅ The Footnote icon is clickable");
			} catch (Exception e) {
				No_of_Footnote1.fail("❌ The Footnote icon is not clickable");
				No_of_Footnote1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		}
		public void highlight_Footnote() throws InterruptedException, IOException {
			ExtentTest highlight_Footnote1 = Footnoteverify.createNode("Verify that the Footnote within the article is properly highlighted");
			if (size>0) {
				no_of_Footnotepanel = NReport_Footnote_POMobj.no_of_Footnotepanel().size();
				Thread.sleep(2000);
				System.out.println("No.of.Footnote in panel  :"+no_of_Footnotepanel);
				
				 for (int FootnoteList = 1; FootnoteList < size+1; FootnoteList++) {
						List<WebElement> listFootnoteinpanel = NReport_Footnote_POMobj.FootnoteList01(FootnoteList);
						for (WebElement listofFootnote : listFootnoteinpanel) {
							listofFootnote.click();
							highlight_Footnote1.pass("Footnote is clikble  :"+FootnoteList);
							Thread.sleep(2000);	
			              }
				 }
			}
			else {
				Thread.sleep(2000);
				try {
					NReport_Footnote_POMobj.Footnoteleftpanel().click();
					highlight_Footnote1.pass("✅ Figure icon is clickable");
				} catch (Exception e) {
					highlight_Footnote1.fail("❌ Figure icon is not clickable"+e.getMessage());
					highlight_Footnote1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				}
				highlight_Footnote1.info("In this article no figure are there");
				System.out.println("In this article no Equation are there");
			}
	 }
		
		public void citationqual_Footnote() throws InterruptedException, IOException {
			if (size>0) {
				ExtentTest citationinpanel1 = Footnoteverify.createNode("Verify the total number of citations included in the article");
				driver.switchTo().frame(NReport_Footnote_POMobj.iframebodytext());
				Thread.sleep(2000);
				int no_of_Footnotecitationinbody = NReport_Footnote_POMobj.no_of_Footnotecitationinbody().size();
				citationinpanel1.info("No_of_Footnotecitationinbody   :" + no_of_Footnotecitationinbody);
				driver.switchTo().defaultContent();
				Thread.sleep(2000);
				int no_of_Footnotecitationinpanel = NReport_Footnote_POMobj.no_of_Footnotecitationinpanel().size();
				citationinpanel1.info("No_of_Footnotecitationinpanel   :" + no_of_Footnotecitationinpanel);
				Thread.sleep(2000);
				if (no_of_Footnotecitationinbody==no_of_Footnotecitationinpanel) {
					System.out.println("Pass");
					citationinpanel1.pass("The number of Footnote citations in the panel matches the number of Footnote citations in the body");
				} else {
					System.out.println("Fail");
					citationinpanel1.fail("The number of Footnote citations in the panel does not match the number of Footnote citations in the body");
					citationinpanel1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

				}
			}
	 
		}
		public void citaionsclick_Footnote() throws InterruptedException {
			if (size>0) {
				ExtentTest citaionsclick1 = Footnoteverify.createNode("Verify that citations within the article are clickable");
				for (int Footnote = 1; Footnote < size+1; Footnote++) {
					for (int Footnotecitations = 1; Footnotecitations < 5; Footnotecitations++) {
						if (!NReport_Footnote_POMobj.eachFootnotecitation(Footnote,Footnotecitations).isEmpty() && NReport_Footnote_POMobj.eachFootnotecitation(Footnote,Footnotecitations).get(0).isDisplayed()) {
							Thread.sleep(2000);	
							NReport_Footnote_POMobj.eachFootnotecitation(Footnote,Footnotecitations).get(0).click();
							citaionsclick1.pass("citation click in the "+"Footnote no  :"+Footnote+"Citation no  :"+Footnotecitations);
	 
						}      
	 
					}
				}
			}
	 
		}
	 
		//	public void equationupdate_Footnote() throws InterruptedException {
		//		Thread.sleep(2000);
		//		NReport_Footnote_POMobj.equationupdate().click();	
		//	}
	 
	 
		public void addcitation_Footnote() throws InterruptedException, IOException {
			if (size>0) {
				ExtentTest addcitationFootnote1 = Footnoteverify.createNode("Verify that the Footnote citation has been added to the article");
				Thread.sleep(2000);
				NReport_Footnote_POMobj.Footnoteleftpanel().click();
				driver.switchTo().frame(NReport_Footnote_POMobj.iframebodytext());
				Thread.sleep(2000);
				executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
				Thread.sleep(2000);
	 
	 
				try {
					executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Footnote_POMobj.selectpara13());
					addcitationFootnote1.pass("✅ scroll is done");
				} catch (Exception e) {
					addcitationFootnote1.fail("❌ scroll is not done"+e.getMessage());
					addcitationFootnote1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

				}
				Thread.sleep(2000);
				try {
					NReport_Footnote_POMobj.selectpara13().click();
					NReport_Footnote_POMobj.selectpara13().sendKeys(Keys.HOME);
					addcitationFootnote1.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
				} catch (Exception e) {
					addcitationFootnote1.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
					addcitationFootnote1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

				}
				Thread.sleep(2000);
				try {
					act.moveToElement(NReport_Footnote_POMobj.selectpara13()).contextClick(NReport_Footnote_POMobj.selectpara13()).build().perform();
					addcitationFootnote1.pass("✅ The paragraph is clickable and responds appropriately when clicked");
				} catch (Exception e) {
					addcitationFootnote1.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
					addcitationFootnote1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

				}
				driver.switchTo().defaultContent();
				Thread.sleep(2000);
				try {
					NReport_Footnote_POMobj.FootnoteCitation().click();
					addcitationFootnote1.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
				} catch (Exception e) {
					addcitationFootnote1.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
					addcitationFootnote1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

				}
				try {
					Thread.sleep(3000);
					NReport_Footnote_POMobj.FootNoteText().click();
					NReport_Footnote_POMobj.FootNoteText().sendKeys("AI implementation also raises broader social");
					addcitationFootnote1.pass("✅ Text has been inserted ");
				} catch (Exception e) {
					addcitationFootnote1.fail("❌ Text has not inserted "+e.getMessage());
					addcitationFootnote1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

				}
				
				Thread.sleep(2000);
				try {
					NReport_Footnote_POMobj.FootnoteAddOption().click();
					addcitationFootnote1.pass("✅ Footnote Add button is clickable");
				} catch (Exception e) {
					addcitationFootnote1.fail("❌ Footnote Add button is not clickable"+e.getMessage());
				}
				Thread.sleep(2000);
				try {
					NReport_Footnote_POMobj.Footnoteleftpanel().click();
					addcitationFootnote1.pass("✅ The paragraph is clickable and responds appropriately when clicked");
				} catch (Exception e) {
					addcitationFootnote1.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
				}
				Thread.sleep(2000);
				int no_of_Footnotecitationinpanel = NReport_Footnote_POMobj.no_of_Footnotecitationinpanel().size();
				addcitationFootnote1.info("no_of_Footnotecitationinpanel  :"+no_of_Footnotecitationinpanel);
				driver.switchTo().frame(NReport_Footnote_POMobj.iframebodytext());
				Thread.sleep(2000);
				int no_of_Footnotecitationinbody = NReport_Footnote_POMobj.no_of_Footnotecitationinbody().size();
				addcitationFootnote1.info("no_of_Footnotecitationinbody    :" + no_of_Footnotecitationinbody);
				Thread.sleep(2000);
				if (no_of_Footnotecitationinbody==no_of_Footnotecitationinpanel) {
					System.out.println("Pass");
					addcitationFootnote1.pass("✅ The paragraph is clickable and responds appropriately when clicked");
				} else {
					System.out.println("Fail");
					addcitationFootnote1.fail("❌ The paragraph is not clickable or does not respond when clicked");
				}
			}
	 
		}
	 
	 
		public void deleteFootnotecitation() throws InterruptedException {
			if (size>0) {
				ExtentTest deleteFootnotecitation1 = Footnoteverify.createNode("Verify that the Footnote citation has been deleted from the article");
				executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Footnote_POMobj.Footnotecitation1());
				try {
//					act.contextClick(NReport_Footnote_POMobj.Footnotecitation1()).build().perform();
					NReport_Footnote_POMobj.Footnotecitation1().click();
					Thread.sleep(2000);
					deleteFootnotecitation1.pass("✅ Select the footnote Citation");
				} catch (Exception e) {
					deleteFootnotecitation1.fail("❌ The footnote citation has not selected"+e.getMessage());
				}
			
				Thread.sleep(2000);
				try {
					NReport_Footnote_POMobj.DeleteIcon().click();
					deleteFootnotecitation1.pass("✅ Select the delete Icon form the footnote section");
				} catch (Exception e) {
					deleteFootnotecitation1.fail("❌  delete Icon form the footnote section has not selected"+e.getMessage());
				}
				Thread.sleep(2000);
				driver.switchTo().defaultContent();
				try {
					NReport_Footnote_POMobj.confirmdelete().click();
					deleteFootnotecitation1.pass("✅ The deleteed confirm message should appear");
				} catch (Exception e) {
					deleteFootnotecitation1.fail("❌ The deleteed confirm message should doesn't appear"+e.getMessage());
				}
			}
	 
		}

}

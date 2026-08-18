package nReport_Action;

import java.io.IOException;
import java.util.List;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.ExtentTest;
import nReport_POM.NReport_contextmenu_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;


public class NReport_contextmenu_Action extends NReport_Runner{

	NReport_contextmenu_POM NReport_contextmenu_POMobj= new NReport_contextmenu_POM();

	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	public int no_of_Figureinpanel;
	public int no_of_Figureinbody;
	public int no_of_Figurecitationinpanel;
	public int no_of_Figurecitationinbody;
	public int no_of_Figurecitationafter;
	public int no_of_Figurepanel;
	ExtentTest linkinmenu;
	ExtentTest tablecitation;
	ExtentTest Figureverify;
	//	ExtentTest citationinpanel;
	//	ExtentTest citaionsclick;
	//	ExtentTest addcitationFigure;
	//	ExtentTest deleteFigurecitation;
	int sizefigure;

	public void linkmenu() throws InterruptedException {
		Thread.sleep(2000);
		linkinmenu = extent.createTest("Verify that the linkinmenu");
		ExtentTest linkinmenu1 = linkinmenu.createNode("Verify bold formatting is applied when a single word is selected and Bold button is clicked.");
		driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_contextmenu_POMobj.selectpara1());
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.selectpara13().click();
			NReport_contextmenu_POMobj.selectpara13().sendKeys(Keys.HOME);
			linkinmenu1.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
		} catch (Exception e) {
			linkinmenu1.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
		Thread.sleep(2000);
		try {
			act.moveToElement(NReport_contextmenu_POMobj.selectpara13()).contextClick(NReport_contextmenu_POMobj.selectpara13()).build().perform();
			linkinmenu1.pass("✅ The paragraph is clickable and responds appropriately when clicked");
		} catch (Exception e) {
			linkinmenu1.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
		driver.switchTo().defaultContent();
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.link().click();
			linkinmenu1.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
		} catch (Exception e) {
			linkinmenu1.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
	}

	public void tablecitation() throws InterruptedException, IOException {
		Thread.sleep(2000);
		tablecitation = extent.createTest("Verify that the 'Add Table Citation' working properly");
		ExtentTest tablecitation1 = tablecitation.createNode("Verify that the 'Add Table Citation' click properly");
		driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		sizetable = NReport_contextmenu_POMobj.no_of_tablebody().size();
		tablecitation1.info("No.of.Table  :"+sizetable);
		Thread.sleep(2000);
		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_contextmenu_POMobj.selectpara1());
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.selectpara13().click();
			NReport_contextmenu_POMobj.selectpara13().sendKeys(Keys.HOME);
			tablecitation1.pass("✅ The paragraph is clickable");
		} catch (Exception e) {
			tablecitation1.fail("❌ The paragraph is not clickable"+e.getMessage());
		}
		Thread.sleep(2000);
		try {
			act.moveToElement(NReport_contextmenu_POMobj.selectpara13()).contextClick(NReport_contextmenu_POMobj.selectpara13()).build().perform();
			tablecitation1.pass("✅ The paragraph is rightclickable");
		} catch (Exception e) {
			tablecitation1.fail("❌ The paragraph is not rightclickable"+e.getMessage());
		}
		driver.switchTo().defaultContent();
		if (sizetable>0) {
			try {
				NReport_contextmenu_POMobj.TableCitation().click();
				tablecitation1.pass("✅ Table citation icon is clickable");
			} catch (Exception e) {
				tablecitation1.fail("❌ Table citation icon is not clickable" + e.getMessage());
			}
			String modaltitle = NReport_contextmenu_POMobj.modaltitle().getText();
			if (modaltitle.equals("Add Table Citation")) {
				tablecitation1.pass("✅ Modal title is correct (“Add Table Citation”).");
			} else {
				tablecitation1.fail("❌ Modal title is incorrect (“Add Table Citation”).--"+modaltitle);
			}
			try {
				NReport_contextmenu_POMobj.closeicon().click();
				tablecitation1.pass("✅ Modal closes when clicking the X (close) icon");
			} catch (Exception e) {
				tablecitation1.fail("❌ Modal closes when clicking the X (close) icon" + e.getMessage());
			}
			driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
			Thread.sleep(2000);
			executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
			Thread.sleep(2000);
			executor.executeScript("arguments[0].scrollIntoView(true);", NReport_contextmenu_POMobj.selectpara1());
			Thread.sleep(2000);
			try {
				NReport_contextmenu_POMobj.selectpara13().click();
				NReport_contextmenu_POMobj.selectpara13().sendKeys(Keys.HOME);
				tablecitation1.pass("✅ The paragraph is clickable");
			} catch (Exception e) {
				tablecitation1.fail("❌ The paragraph is not clickable" + e.getMessage());
			}
			Thread.sleep(2000);
			try {
				act.moveToElement(NReport_contextmenu_POMobj.selectpara13())
				.contextClick(NReport_contextmenu_POMobj.selectpara13()).build().perform();
				tablecitation1.pass("✅ The paragraph is rightclickable");
			} catch (Exception e) {
				tablecitation1.fail("❌ The paragraph is not rightclickable" + e.getMessage());
			}
			driver.switchTo().defaultContent();
			try {
				NReport_contextmenu_POMobj.TableCitation().click();
				tablecitation1.pass("✅ Table citation icon is clickable");
			} catch (Exception e) {
				tablecitation1.fail("❌ Table citation icon is not clickable" + e.getMessage());
			} 

			NReport_contextmenu_POMobj.SelectTabledropdown().click();
			Thread.sleep(2000);
			int tableoption = NReport_contextmenu_POMobj.no_of_tableoption().size();
			if (sizetable==tableoption) {
				tablecitation1.pass("✅ No.of.Table in the article--"+sizetable+"-No.of.Table options--"+tableoption);
			} else {
				tablecitation1.fail("❌ No.of.Table in the article--"+sizetable+"-No.of.Table options--"+tableoption);
			}
			try {
				NReport_contextmenu_POMobj.optionselectTable().click();
				tablecitation1.pass("✅ Table option is clikable");
			} catch (Exception e) {
				tablecitation1.fail("❌ Table option is not clikable"+e.getMessage());
			}
			Thread.sleep(2000);
			String citationtext = NReport_contextmenu_POMobj.CitationText().getText();
			if (citationtext.isEmpty()) {
				tablecitation1.fail("❌ Citation Text is not auto rendered");
			} else {
				tablecitation1.pass("✅ Citation Text is auto rendered");
			}
			try {
				NReport_contextmenu_POMobj.CitationText().clear();
				Thread.sleep(2000);
				NReport_contextmenu_POMobj.CitationText().sendKeys("");
				tablecitation1.pass("✅ New Citation Text has been inserted");
			} catch (Exception e) {
				tablecitation1.fail("❌ Citation Text have not been inserted"+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				NReport_contextmenu_POMobj.TableUpdateCitation().click();
				tablecitation1.pass("✅ Update button is clickable");
			} catch (Exception e) {
				tablecitation1.fail("❌ Update button is not clickable"+e.getMessage());
			}

			String WarningPopup = NReport_contextmenu_POMobj.WarningPopup().getText();
			System.out.println(WarningPopup);
			tablecitation1.info(WarningPopup);

			if (WarningPopup.equalsIgnoreCase("Please enter a citation text that includes the correct table number.")) {
				tablecitation1.pass("For empty citation text error shown perfectly");

			} else {
				tablecitation1.fail("For empty citation text error shown perfectly");
			}
			Thread.sleep(2000);
			try {
				NReport_contextmenu_POMobj.WarningPopupOK().click();
				tablecitation1.pass("✅ Ok button has selected");
			} catch (Exception e) {
				tablecitation1.fail("❌ Ok button have not selected"+e.getMessage());
			}

			try {
				NReport_contextmenu_POMobj.CitationText().clear();
				Thread.sleep(2000);
				NReport_contextmenu_POMobj.CitationText().sendKeys("Table 2");
				tablecitation1.pass("✅ New Citation Text has been inserted");
			} catch (Exception e) {
				tablecitation1.fail("❌ Citation Text have not been inserted"+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				NReport_contextmenu_POMobj.TableUpdateCitation().click();
				tablecitation1.pass("✅ Update button is clickable");
			} catch (Exception e) {
				tablecitation1.fail("❌ Update button is not clickable"+e.getMessage());
			}
			Thread.sleep(3000);
			String WarningPopup2 = NReport_contextmenu_POMobj.WarningPopup().getText();
			System.out.println(WarningPopup2);
			tablecitation1.info(WarningPopup2);

			if (WarningPopup2.equalsIgnoreCase("Please enter a citation text that includes the correct table number.")) {
				tablecitation1.pass("For empty citation text error shown perfectly");

			} else {
				tablecitation1.fail("For empty citation text error shown perfectly");
			}
			Thread.sleep(2000);
			try {
				NReport_contextmenu_POMobj.WarningPopupOK().click();
				tablecitation1.pass("✅ Ok button has selected");
			} catch (Exception e) {
				tablecitation1.fail("❌ Ok button have not selected"+e.getMessage());
			}
			Thread.sleep(2000);
			ExtentTest RangeCitation = tablecitation.createNode("Verify that the Table citation in Range citation ");
			if (sizetable>2) {
				try {
					NReport_contextmenu_POMobj.RangeCitationradiobutton().click();
					RangeCitation.pass("✅ The range citation radio button has selected");
				} catch (Exception e) {
					RangeCitation.fail("❌ The range citation radio button have not selected" + e.getMessage());
				}
				//			try {
				//				NReport_contextmenu_POMobj.RangeCitation().click();
				//				RangeCitation.pass("✅ The range citation radio button has selected");
				//			} catch (Exception e) {
				//				RangeCitation.fail("❌ The range citation radio button have not selected"+e.getMessage());
				//			}
				try {
					Thread.sleep(3000);
					NReport_contextmenu_POMobj.StartTableRangrcitation().click();
					RangeCitation.pass("✅ The Start Table range citation option is selected");
				} catch (Exception e) {
					RangeCitation.fail("❌ The Start Table range citation option is not selected" + e.getMessage());
				}
				try {
					NReport_contextmenu_POMobj.optionselectTable().click();
					RangeCitation.pass("✅ The selected dropdown Table option is selected");
				} catch (Exception e) {
					RangeCitation.fail("❌ The selected dropdown Table option is not selected" + e.getMessage());
				}
				Thread.sleep(2000);
				try {
					Thread.sleep(3000);
					NReport_contextmenu_POMobj.EndTableRangrcitation().click();
					RangeCitation.pass("✅ The End Table range citation option is selected");
				} catch (Exception e) {
					RangeCitation.fail("❌ The End Table range citation option is not selected" + e.getMessage());
				}
				try {
					NReport_contextmenu_POMobj.optionselectTable().click();
					RangeCitation.pass("✅ The selected dropdown Table option is selected");
				} catch (Exception e) {
					RangeCitation.fail("❌ The selected dropdown Table option is not selected" + e.getMessage());
				}
				Thread.sleep(2000);
				try {
					NReport_contextmenu_POMobj.RangeCitationText().clear();
					Thread.sleep(2000);
					NReport_contextmenu_POMobj.RangeCitationText().sendKeys("");
					RangeCitation.pass("✅ New Citation Text has been inserted");
				} catch (Exception e) {
					RangeCitation.fail("❌ Citation Text have not been inserted" + e.getMessage());
				}
				Thread.sleep(2000);
				try {
					NReport_contextmenu_POMobj.TableUpdateCitation().click();
					RangeCitation.pass("✅ Update button is clickable");
				} catch (Exception e) {
					RangeCitation.fail("❌ Update button is not clickable" + e.getMessage());
				}
				String WarningPopup1 = NReport_contextmenu_POMobj.WarningPopup().getText();
				System.out.println(WarningPopup1);
				RangeCitation.info(WarningPopup1);
				if (WarningPopup1.equalsIgnoreCase(
						"Please enter a citation using only the selected start and end Table numbers, formatted as a range with a hyphen between the numbers.")) {
					RangeCitation.pass("For empty citation text error shown perfectly");

				} else {
					RangeCitation.fail("For empty citation text error not shown perfectly");
				}
				Thread.sleep(2000);
				try {
					NReport_contextmenu_POMobj.WarningPopupOK().click();
					RangeCitation.pass("✅ Ok button has selected");
				} catch (Exception e) {
					RangeCitation.fail("❌ Ok button have not selected" + e.getMessage());
				}
				Thread.sleep(2000);
				try {
					NReport_contextmenu_POMobj.RangeCitationText().sendKeys("Tables 1–3");
					RangeCitation.pass("✅ New Citation Text has been inserted");
				} catch (Exception e) {
					RangeCitation.fail("❌ Citation Text have not been inserted" + e.getMessage());
				}
				Thread.sleep(2000);
				try {
					NReport_contextmenu_POMobj.TableCancelCitation().click();
					RangeCitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
				} catch (Exception e) {
					RangeCitation
					.fail("❌ The paragraph is not clickable or does not respond when clicked" + e.getMessage());
				} 
			}else {
				if (NReport_contextmenu_POMobj.EndTableRangrcitation().isEnabled()) {
					RangeCitation.fail("❌ The End Table range citation option is not selected");
				}else {
					RangeCitation.pass("✅ The End Table range citation option is selected");
				}
				Thread.sleep(2000);
				if (NReport_contextmenu_POMobj.RangeCitationText().isEnabled()) {
					RangeCitation.fail("❌ Citation Text have not been inserted");
				} else {
					RangeCitation.pass("✅ New Citation Text has been inserted");
				}
				Thread.sleep(2000);
				try {
					NReport_contextmenu_POMobj.TableUpdateCitation().click();
					RangeCitation.pass("✅ Update button is clickable");
				} catch (Exception e) {
					RangeCitation.fail("❌ Update button is not clickable"+e.getMessage());
				}

				String WarningPopup1 = NReport_contextmenu_POMobj.WarningPopup().getText();
				System.out.println(WarningPopup1);
				RangeCitation.info(WarningPopup1);

				if (WarningPopup1.equalsIgnoreCase("Please select the ending table.")) {
					RangeCitation.pass("✅ For empty citation text error shown perfectly");

				} else {
					RangeCitation.fail("❌ For empty citation text error not shown perfectly");
				}
				Thread.sleep(2000);
				try {
					NReport_contextmenu_POMobj.WarningPopupOK().click();
					RangeCitation.pass("✅ Ok button has selected");
				} catch (Exception e) {
					RangeCitation.fail("❌ Ok button have not selected"+e.getMessage());
				}
				Thread.sleep(2000);
				try {
					NReport_contextmenu_POMobj.TableCancelCitation().click();
					RangeCitation.pass("✅ Cancel button is working properly");
				} catch (Exception e) {
					RangeCitation.fail("❌ Cancel button is not working properly"+e.getMessage());
				}
			}
		}else {
			if (!NReport_contextmenu_POMobj.TableCitationlist().isEmpty() && NReport_contextmenu_POMobj.TableCitationlist().get(0).isDisplayed()) {
				tablecitation1.fail("❌ there are no table in the article but it show the 'Add Figure citation' icon is shown");
				tablecitation1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			} else {
				tablecitation1.pass("✅ there are no table in the article so that it does not show the 'Add Figure citation' icon is shown");
				tablecitation1.info("there are no table in the article");
			}
		}
	}

	public void figurecitation() throws InterruptedException, IOException{
		Thread.sleep(2000);
		ExtentTest figurecitation = extent.createTest("Verify that the 'Add Figure Citation' working properly");
		ExtentTest figurecitation1 = figurecitation.createNode("Verify that the 'Add Figure Citation' click properly");
		driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		sizefigure = NReport_contextmenu_POMobj.no_of_Figurebody().size();
		figurecitation1.info("No.of.Figure  :"+sizefigure);
		Thread.sleep(2000);
		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_contextmenu_POMobj.selectpara1());
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.selectpara13().click();
			NReport_contextmenu_POMobj.selectpara13().sendKeys(Keys.HOME);
			figurecitation1.pass("✅ The paragraph is clickable");
		} catch (Exception e) {
			figurecitation1.fail("❌ The paragraph is not clickable"+e.getMessage());
		}
		Thread.sleep(2000);
		try {
			act.moveToElement(NReport_contextmenu_POMobj.selectpara13()).contextClick(NReport_contextmenu_POMobj.selectpara13()).build().perform();
			figurecitation1.pass("✅ The paragraph is rightclickable");
		} catch (Exception e) {
			figurecitation1.fail("❌ The paragraph is not rightclickable"+e.getMessage());
		}
		driver.switchTo().defaultContent();
		if (sizefigure>0) {
			try {
				NReport_contextmenu_POMobj.FigureCitation().click();
				figurecitation1.pass("✅ Table citation icon is clickable");
			} catch (Exception e) {
				figurecitation1.fail("❌ Table citation icon is not clickable" + e.getMessage());
			}
			String modaltitle = NReport_contextmenu_POMobj.modaltitlefigure().getText();
			if (modaltitle.equals("Add Figure Citation")) {
				figurecitation1.pass("✅ Modal title is correct (“Add Figure Citation”).");
			} else {
				figurecitation1.fail("❌ Modal title is incorrect (“Add Figure Citation”).--"+modaltitle);
			}
			try {
				NReport_contextmenu_POMobj.closeiconfigure().click();
				figurecitation1.pass("✅ Modal closes when clicking the X (close) icon");
			} catch (Exception e) {
				figurecitation1.fail("❌ Modal closes when clicking the X (close) icon" + e.getMessage());
			}
			driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
			Thread.sleep(2000);
			executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
			Thread.sleep(2000);
			executor.executeScript("arguments[0].scrollIntoView(true);", NReport_contextmenu_POMobj.selectpara1());
			Thread.sleep(2000);
			try {
				NReport_contextmenu_POMobj.selectpara13().click();
				NReport_contextmenu_POMobj.selectpara13().sendKeys(Keys.HOME);
				figurecitation1.pass("✅ The paragraph is clickable");
			} catch (Exception e) {
				figurecitation1.fail("❌ The paragraph is not clickable" + e.getMessage());
			}
			Thread.sleep(2000);
			try {
				act.moveToElement(NReport_contextmenu_POMobj.selectpara13()).contextClick(NReport_contextmenu_POMobj.selectpara13()).build().perform();
				figurecitation1.pass("✅ The paragraph is rightclickable");
			} catch (Exception e) {
				figurecitation1.fail("❌ The paragraph is not rightclickable" + e.getMessage());
			}
			driver.switchTo().defaultContent();
			try {
				NReport_contextmenu_POMobj.FigureCitation().click();
				figurecitation1.pass("✅ Table citation icon is clickable");
			} catch (Exception e) {
				figurecitation1.fail("❌ Table citation icon is not clickable" + e.getMessage());
			} 

			NReport_contextmenu_POMobj.SelectTabledropdown().click();
			Thread.sleep(2000);
			int figureoption = NReport_contextmenu_POMobj.no_of_figureoption().size();
			if (sizetable==figureoption) {
				figurecitation1.pass("✅ No.of.Figure in the article--"+sizefigure+"-No.of.Figure options--"+figureoption);
			} else {
				figurecitation1.fail("❌ No.of.Figure in the article--"+sizefigure+"-No.of.Figure options--"+figureoption);
			}
			try {
				NReport_contextmenu_POMobj.optionselectTable().click();
				figurecitation1.pass("✅ Figure option is clikable");
			} catch (Exception e) {
				figurecitation1.fail("❌ Figure option is not clikable"+e.getMessage());
			}
			Thread.sleep(2000);
			String citationtext = NReport_contextmenu_POMobj.CitationText().getText();
			if (citationtext.isEmpty()) {
				figurecitation1.fail("❌ Citation Text is not auto rendered");
			} else {
				figurecitation1.pass("✅ Citation Text is auto rendered");
			}
			try {
				NReport_contextmenu_POMobj.CitationText().clear();
				Thread.sleep(2000);
				NReport_contextmenu_POMobj.CitationText().sendKeys("");
				figurecitation1.pass("✅ New Citation Text has been inserted");
			} catch (Exception e) {
				figurecitation1.fail("❌ Citation Text have not been inserted"+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				NReport_contextmenu_POMobj.TableUpdateCitation().click();
				figurecitation1.pass("✅ Update button is clickable");
			} catch (Exception e) {
				figurecitation1.fail("❌ Update button is not clickable"+e.getMessage());
			}

			String WarningPopup = NReport_contextmenu_POMobj.WarningPopup().getText();
			System.out.println(WarningPopup);
			figurecitation1.info(WarningPopup);

			if (WarningPopup.equalsIgnoreCase("Please enter a citation text that includes the correct figure number.")) {
				figurecitation1.pass("✅ For empty citation text error shown perfectly");

			} else {
				figurecitation1.fail("❌ For empty citation text error shown perfectly");
			}
			Thread.sleep(2000);
			try {
				NReport_contextmenu_POMobj.WarningPopupOK().click();
				figurecitation1.pass("✅ Ok button has selected");
			} catch (Exception e) {
				figurecitation1.fail("❌ Ok button have not selected"+e.getMessage());
			}

			try {
				NReport_contextmenu_POMobj.CitationText().clear();
				Thread.sleep(2000);
				NReport_contextmenu_POMobj.CitationText().sendKeys("Table 2");
				figurecitation1.pass("✅ New Citation Text has been inserted");
			} catch (Exception e) {
				figurecitation1.fail("❌ Citation Text have not been inserted"+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				NReport_contextmenu_POMobj.TableUpdateCitation().click();
				figurecitation1.pass("✅ Update button is clickable");
			} catch (Exception e) {
				figurecitation1.fail("❌ Update button is not clickable"+e.getMessage());
			}
			Thread.sleep(3000);
			String WarningPopup2 = NReport_contextmenu_POMobj.WarningPopup().getText();
			System.out.println(WarningPopup2);
			figurecitation1.info(WarningPopup2);

			if (WarningPopup2.equalsIgnoreCase("Please enter a citation text that includes the correct table number.")) {
				figurecitation1.pass("✅ For empty citation text error shown perfectly");
			} else {
				figurecitation1.fail("❌ For empty citation text error shown perfectly");
			}
			Thread.sleep(2000);
			try {
				NReport_contextmenu_POMobj.WarningPopupOK().click();
				figurecitation1.pass("✅ Ok button has selected");
			} catch (Exception e) {
				figurecitation1.fail("❌ Ok button have not selected"+e.getMessage());
			}
			Thread.sleep(2000);
			ExtentTest RangeCitationfig = figurecitation.createNode("Verify that the Table citation in Range citation ");
			try {
				NReport_contextmenu_POMobj.RangeCitationradiobutton().click();
				RangeCitationfig.pass("✅ The range citation radio button has selected");
			} catch (Exception e) {
				RangeCitationfig.fail("❌ The range citation radio button have not selected"+e.getMessage());
			}
			//			try {
			//				NReport_contextmenu_POMobj.RangeCitation().click();
			//				RangeCitation.pass("✅ The range citation radio button has selected");
			//			} catch (Exception e) {
			//				RangeCitation.fail("❌ The range citation radio button have not selected"+e.getMessage());
			//			}
			try {
				Thread.sleep(3000);
				NReport_contextmenu_POMobj.StartTableRangrcitation().click();
				RangeCitationfig.pass("✅ The Start Table range citation option is selected");
			} catch (Exception e) {
				RangeCitationfig.fail("❌ The Start Table range citation option is not selected"+e.getMessage());
			}
			try {
				NReport_contextmenu_POMobj.optionselectTable().click();
				RangeCitationfig.pass("✅ The selected dropdown Table option is selected");
			} catch (Exception e) {
				RangeCitationfig.fail("❌ The selected dropdown Table option is not selected"+e.getMessage());
			}
			Thread.sleep(2000);
			if (sizefigure>2) {
				try {
					Thread.sleep(3000);
					NReport_contextmenu_POMobj.EndTableRangrcitation().click();
					RangeCitationfig.pass("✅ The End Table range citation option is selected");
				} catch (Exception e) {
					RangeCitationfig.fail("❌ The End Table range citation option is not selected" + e.getMessage());
				}
				try {
					NReport_contextmenu_POMobj.optionselectTable().click();
					RangeCitationfig.pass("✅ The selected dropdown Table option is selected");
				} catch (Exception e) {
					RangeCitationfig.fail("❌ The selected dropdown Table option is not selected" + e.getMessage());
				} 
				Thread.sleep(2000);
				try {
					NReport_contextmenu_POMobj.RangeCitationText().clear();
					Thread.sleep(2000);
					NReport_contextmenu_POMobj.RangeCitationText().sendKeys("");
					RangeCitationfig.pass("✅ New Citation Text has been inserted");
				} catch (Exception e) {
					RangeCitationfig.fail("❌ Citation Text have not been inserted"+e.getMessage());
				}
				Thread.sleep(2000);
				try {
					NReport_contextmenu_POMobj.TableUpdateCitation().click();
					RangeCitationfig.pass("✅ Update button is clickable");
				} catch (Exception e) {
					RangeCitationfig.fail("❌ Update button is not clickable"+e.getMessage());
				}

				String WarningPopup1 = NReport_contextmenu_POMobj.WarningPopup().getText();
				System.out.println(WarningPopup1);
				RangeCitationfig.info(WarningPopup1);

				if (WarningPopup1.equalsIgnoreCase("Please enter a citation using only the selected start and end Figure numbers, formatted as a range with a hyphen between the numbers.")) {
					RangeCitationfig.pass("✅ For empty citation text error shown perfectly");

				} else {
					RangeCitationfig.fail("❌ For empty citation text error not shown perfectly");
				}
				Thread.sleep(2000);
				try {
					NReport_contextmenu_POMobj.WarningPopupOK().click();
					RangeCitationfig.pass("✅ Ok button has selected");
				} catch (Exception e) {
					RangeCitationfig.fail("❌ Ok button have not selected"+e.getMessage());
				}
				Thread.sleep(2000);
				try {
					NReport_contextmenu_POMobj.RangeCitationText().sendKeys("Tables 1–3");
					RangeCitationfig.pass("✅ New Citation Text has been inserted");
				} catch (Exception e) {
					RangeCitationfig.fail("❌ Citation Text have not been inserted"+e.getMessage());
				}
				Thread.sleep(2000);
				try {
					NReport_contextmenu_POMobj.TableCancelCitation().click();
					RangeCitationfig.pass("✅ Cancel button is working properly");
				} catch (Exception e) {
					RangeCitationfig.fail("❌ Cancel button is not working properly"+e.getMessage());
				}
			}else {
				if (NReport_contextmenu_POMobj.EndTableRangrcitation().isEnabled()) {
					RangeCitationfig.fail("❌ The End Table range citation option is not selected");
				}else {
					RangeCitationfig.pass("✅ The End Table range citation option is selected");
				}
				Thread.sleep(2000);
				if (NReport_contextmenu_POMobj.RangeCitationText().isEnabled()) {
					RangeCitationfig.fail("❌ Citation Text have not been inserted");
				} else {
					RangeCitationfig.pass("✅ New Citation Text has been inserted");
				}
				Thread.sleep(2000);
				try {
					NReport_contextmenu_POMobj.TableUpdateCitation().click();
					RangeCitationfig.pass("✅ Update button is clickable");
				} catch (Exception e) {
					RangeCitationfig.fail("❌ Update button is not clickable"+e.getMessage());
				}

				String WarningPopup1 = NReport_contextmenu_POMobj.WarningPopup().getText();
				System.out.println(WarningPopup1);
				RangeCitationfig.info(WarningPopup1);

				if (WarningPopup1.equalsIgnoreCase("Please select the ending figure.")) {
					RangeCitationfig.pass("✅ For empty citation text error shown perfectly");

				} else {
					RangeCitationfig.fail("❌ For empty citation text error not shown perfectly");
				}
				Thread.sleep(2000);
				try {
					NReport_contextmenu_POMobj.WarningPopupOK().click();
					RangeCitationfig.pass("✅ Ok button has selected");
				} catch (Exception e) {
					RangeCitationfig.fail("❌ Ok button have not selected"+e.getMessage());
				}
				Thread.sleep(2000);
				try {
					NReport_contextmenu_POMobj.TableCancelCitation().click();
					RangeCitationfig.pass("✅ Cancel button is working properly");
				} catch (Exception e) {
					RangeCitationfig.fail("❌ Cancel button is not working properly"+e.getMessage());
				}
			}
		}else {
			if (!NReport_contextmenu_POMobj.FigureCitationlist().isEmpty() && NReport_contextmenu_POMobj.FigureCitationlist().get(0).isDisplayed()) {
				figurecitation1.fail("❌ there are no table in the article but it show the 'Add Figure citation' icon is shown");
				figurecitation1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			} else {
				figurecitation1.pass("✅ there are no table in the article so that it does not show the 'Add Figure citation' icon is shown");
				figurecitation1.info("there are no table in the article");
			}
		}
	}
	public void addparagraph() throws InterruptedException {
		Thread.sleep(2000);
		ExtentTest addparagraph = extent.createTest("Verify that the 'Add Figure Citation' working properly");
		ExtentTest addparagraph1 = addparagraph.createNode("Verify that the 'Add Figure Citation' click properly");
		for (int i = 0; i < 15; i++) {
			driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
			Thread.sleep(2000);
			executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
			Thread.sleep(2000);
			//			if (!NReport_contextmenu_POMobj.selectpara1().isEmpty() && NReport_contextmenu_POMobj.selectpara1().get(0).isDisplayed()) {
			//				executor.executeScript("arguments[0].scrollIntoView(true);", NReport_contextmenu_POMobj.selectpara1().get(0));
			//				NReport_contextmenu_POMobj.selectpara1().get(0).click();
			//			}else if (!NReport_contextmenu_POMobj.selectpara_ul().isEmpty() && NReport_contextmenu_POMobj.selectpara_ul().get(0).isDisplayed()) {
			//				executor.executeScript("arguments[0].scrollIntoView(true);", NReport_contextmenu_POMobj.selectpara_ul().get(0));
			//				NReport_contextmenu_POMobj.selectpara_ul().get(0).click();
			//			}
			// First, try to find a paragraph with no links

			if (!NReport_contextmenu_POMobj.selectpara1().isEmpty()) {
				// Found a paragraph with no link
				executor.executeScript("arguments[0].scrollIntoView(true);", NReport_contextmenu_POMobj.selectpara1().get(0));
				NReport_contextmenu_POMobj.selectpara1().get(0).click();
				try {
					act.moveToElement(NReport_contextmenu_POMobj.selectpara1().get(0))
					.contextClick(NReport_contextmenu_POMobj.selectpara1().get(0)).build().perform();
					addparagraph1.pass("✅ The paragraph is rightclickable");
				} catch (Exception e) {
					addparagraph1.fail("❌ The paragraph is not rightclickable" + e.getMessage());
				}
				driver.switchTo().defaultContent();
			}else if (!NReport_contextmenu_POMobj.selectpara_ul().isEmpty()) {
				executor.executeScript("arguments[0].scrollIntoView(true);", NReport_contextmenu_POMobj.selectpara_ul().get(0));
				NReport_contextmenu_POMobj.selectpara_ul().get(0).click();
				try {
					act.moveToElement(NReport_contextmenu_POMobj.selectpara_ul().get(0))
					.contextClick(NReport_contextmenu_POMobj.selectpara_ul().get(0)).build().perform();
					addparagraph1.pass("✅ The paragraph is rightclickable");
				} catch (Exception e) {
					addparagraph1.fail("❌ The paragraph is not rightclickable" + e.getMessage());
				}
				driver.switchTo().defaultContent();
			}else {
				if (!NReport_contextmenu_POMobj.selectpara5().isEmpty()) {
					executor.executeScript("arguments[0].scrollIntoView(true);", NReport_contextmenu_POMobj.selectpara5().get(0));
					NReport_contextmenu_POMobj.selectpara5().get(0).click();
					try {
						act.moveToElement(NReport_contextmenu_POMobj.selectpara5().get(0))
						.contextClick(NReport_contextmenu_POMobj.selectpara5().get(0)).build().perform();
						addparagraph1.pass("✅ The paragraph is rightclickable");
					} catch (Exception e) {
						addparagraph1.fail("❌ The paragraph is not rightclickable" + e.getMessage());
					}
					driver.switchTo().defaultContent();
				}
			}
			try {
				NReport_contextmenu_POMobj.AddParagraph().click();
				addparagraph1.pass("✅ Table citation icon is clickable");
			} catch (Exception e) {
				addparagraph1.fail("❌ Table citation icon is not clickable" + e.getMessage());
			}
			try {
				Select sel = new Select(NReport_contextmenu_POMobj.selectinserttype());
				sel.selectByVisibleText("After");
				addparagraph1.pass("✅ Table citation icon is clickable");
			} catch (Exception e) {
				addparagraph1.fail("❌ Table citation icon is not clickable" + e.getMessage());
			}
			try {
				NReport_contextmenu_POMobj.textareainsert().sendKeys("We collected 10 eggs from each of 663 DSPR"
						+ " population A RILs, raised them in standard Drosophila media bottles, "
						+ "and placed adult progeny in a population cage. The population was provisioned "
						+ "weekly with fresh media in bottles and maintained for 64 weeks before egg collection "
						+ "for the first replicate of the zinc selection X-QTL assay (see below). "
						+ "Assuming the population experienced one generation every 2 weeks, we estimate that "
						+ "the 12 X-QTL replicates were executed 31 to 36 generations following base population founding. "
						+ "This is many more than the 4 generations of interbreeding that simulations indicate are necessary "
						+ "to limit false positives due to long-range linkage disequilibrium");
				;
				addparagraph1.pass("✅ Table citation icon is clickable");
			} catch (Exception e) {
				addparagraph1.fail("❌ Table citation icon is not clickable" + e.getMessage());
			}
			try {
				NReport_contextmenu_POMobj.AddPara().click();
				addparagraph1.pass("✅ Table citation icon is clickable");
			} catch (Exception e) {
				addparagraph1.fail("❌ Table citation icon is not clickable" + e.getMessage());
			} 
		}
	}
	public void No_of_Figure() throws InterruptedException, IOException {

		ExtentTest No_of_Figure1 = Figureverify.createNode("Verify the number of Figures included in the article");
		Thread.sleep(3000);
		driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext()); 
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		sizefigure = NReport_contextmenu_POMobj.no_of_Figurebody().size();
		No_of_Figure1.info("No.of.Figure  :"+sizefigure);
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		try {
			NReport_contextmenu_POMobj.Figureleftpanel().click();
			No_of_Figure1.pass("✅ The Figure icon is clickable");
		} catch (Exception e) {
			No_of_Figure1.fail("❌ The Figure icon is not clickable");
			No_of_Figure1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}
	public void highlight_Figure() throws InterruptedException, IOException {
		ExtentTest highlight_Figure1 = Figureverify.createNode("Verify that the Figure within the article is properly highlighted");
		if (sizefigure>0) {
			no_of_Figurepanel = NReport_contextmenu_POMobj.no_of_Figurepanel().size();
			Thread.sleep(2000);
			System.out.println("No.of.Figure in panel  :"+no_of_Figurepanel);
			for (int MutipleFigureList = 1; MutipleFigureList < sizefigure+1; MutipleFigureList++) {
				List<WebElement> listFigureinpanel = NReport_contextmenu_POMobj.FigureList01(MutipleFigureList);
				for (WebElement listofFigure : listFigureinpanel) {
					listofFigure.click();
					highlight_Figure1.pass("Figure is clikble  :"+MutipleFigureList);
					Thread.sleep(3000);	
				}
			}
		}
		else {
			Thread.sleep(2000);
			try {
				NReport_contextmenu_POMobj.Figureleftpanel().click();
				highlight_Figure1.pass("✅ Figure icon is clickable");
			} catch (Exception e) {
				highlight_Figure1.fail("❌ Figure icon is not clickable"+e.getMessage());
				highlight_Figure1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
			highlight_Figure1.info("In this article no figure are there");
			System.out.println("In this article no Equation are there");
		}
	}

	public void citationqual_Figure() throws InterruptedException {
		if (sizefigure>0) {
			ExtentTest citationinpanel1 = Figureverify.createNode("Verify the total number of citations included in the article");
			driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
			Thread.sleep(2000);
			int no_of_Figurecitationinbody = NReport_contextmenu_POMobj.no_of_Figurecitationinbody().size();
			citationinpanel1.info("No_of_Figurecitationinbody   :" + no_of_Figurecitationinbody);
			driver.switchTo().defaultContent();
			Thread.sleep(2000);
			int no_of_Figurecitationinpanel = NReport_contextmenu_POMobj.no_of_Figurecitationinpanel().size();
			citationinpanel1.info("No_of_Figurecitationinpanel   :" + no_of_Figurecitationinpanel);
			Thread.sleep(2000);
			if (no_of_Figurecitationinbody==no_of_Figurecitationinpanel) {
				System.out.println("Pass");
				citationinpanel1.pass("The number of Figure citations in the panel matches the number of Figure citations in the body");
			} else {
				System.out.println("Fail");
				citationinpanel1.fail("The number of Figure citations in the panel does not match the number of Figure citations in the body");
			}
		}

	}
	public void citaionsclick_Figure() throws InterruptedException {
		if (sizefigure>0) {
			ExtentTest citaionsclick1 = Figureverify.createNode("Verify that citations within the article are clickable");
			for (int Figure = 1; Figure < sizefigure+1; Figure++) {
				for (int Figurecitations = 1; Figurecitations < 5; Figurecitations++) {
					if (!NReport_contextmenu_POMobj.eachFigurecitation(Figure,Figurecitations).isEmpty() && NReport_contextmenu_POMobj.eachFigurecitation(Figure,Figurecitations).get(0).isDisplayed()) {
						Thread.sleep(2000);	
						NReport_contextmenu_POMobj.eachFigurecitation(Figure,Figurecitations).get(0).click();
						citaionsclick1.pass("citation click in the "+"Figure no  :"+Figure+"Citation no  :"+Figurecitations);
					}      
				}
			}
		}

	}

	public void addcitation_Figure() throws InterruptedException {
		if (sizefigure>0) {
			ExtentTest Figurecitation = Figureverify.createNode("Verify that the Figure citation has been added to the article");
			Thread.sleep(2000);
			NReport_contextmenu_POMobj.Figureleftpanel().click();
			driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
			Thread.sleep(2000);
			executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
			Thread.sleep(2000);

			int no_of_Figure = NReport_contextmenu_POMobj.no_of_Figure().size();
			Figurecitation.info("no_of_Figure  :"+no_of_Figure);


			try {
				executor.executeScript("arguments[0].scrollIntoView(true);",NReport_contextmenu_POMobj.selectpara13());
				Figurecitation.pass("✅ scroll is done");
			} catch (Exception e) {
				Figurecitation.fail("❌ scroll is not done"+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				NReport_contextmenu_POMobj.selectpara13().click();
				NReport_contextmenu_POMobj.selectpara13().sendKeys(Keys.HOME);
				Figurecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
			} catch (Exception e) {
				Figurecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				act.moveToElement(NReport_contextmenu_POMobj.selectpara13()).contextClick(NReport_contextmenu_POMobj.selectpara13()).build().perform();
				Figurecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
			} catch (Exception e) {
				Figurecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
			}
			driver.switchTo().defaultContent();
			Thread.sleep(2000);	

			try {
				NReport_contextmenu_POMobj.FigureCitation().click();
				Figurecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
			} catch (Exception e) {
				Figurecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
			}
			try {
				Thread.sleep(3000);
				//					optionselectFigure
				NReport_contextmenu_POMobj.SelectFiguredropdown().click();
				Figurecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
			} catch (Exception e) {
				Figurecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
			}
			Thread.sleep(3000);
			//				int no_of_Figure = NReport_contextmenu_POMobj.no_of_Figure().size();
			//				Figurecitation.info("no_of_Figure  :"+no_of_Figure);
			//				driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
			Thread.sleep(2000);
			int no_of_Figurecitationincontextmenu = NReport_contextmenu_POMobj.no_of_Figurecitationincontextmenu().size();
			Figurecitation.info("no_of_Figurecitationincontextmenu    :" + no_of_Figurecitationincontextmenu);
			Thread.sleep(2000);
			if (no_of_Figurecitationincontextmenu==no_of_Figure) {
				System.out.println("Pass");
				Figurecitation.pass("✅ Verify the figure ciation matches the left panel figure");
			} else {
				System.out.println("Fail");
				Figurecitation.fail("❌ Verify that the figure ciation does not matches the left panel figure");
			}
			Thread.sleep(3000);
			//				driver.switchTo().defaultContent();

			Thread.sleep(2000);

			try {
				NReport_contextmenu_POMobj.optionselectFigure().click();
				Figurecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
			} catch (Exception e) {
				Figurecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
			}

			Thread.sleep(2000);
			try {
				NReport_contextmenu_POMobj.FigureUpdateCitation().click();
				Figurecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
			} catch (Exception e) {
				Figurecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				NReport_contextmenu_POMobj.Figureleftpanel().click();
				Figurecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
			} catch (Exception e) {
				Figurecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
			}
			Thread.sleep(2000);
			int no_of_Figurecitationinpanel1 = NReport_contextmenu_POMobj.no_of_Figurecitationinpanel().size();
			Figurecitation.info("no_of_Figurecitationinpanel  :"+no_of_Figurecitationinpanel1);
			driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
			Thread.sleep(2000);
			int no_of_Figurecitationinbody = NReport_contextmenu_POMobj.no_of_Figurecitationinbody().size();
			Figurecitation.info("no_of_Figurecitationinbody    :" + no_of_Figurecitationinbody);
			Thread.sleep(2000);
			if (no_of_Figurecitationinbody==no_of_Figurecitationinpanel1) {
				System.out.println("Pass");
				Figurecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
			} else {
				System.out.println("Fail");
				Figurecitation.fail("❌ The paragraph is not clickable or does not respond when clicked");
			}

		}

	}


	public void deleteFigurecitation() throws InterruptedException {
		if (sizefigure>0) {
			ExtentTest deleteFigurecitation1 = Figureverify.createNode("Verify that the Figure citation has been deleted from the article");
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_contextmenu_POMobj.Figurecitation1());
			try {
				act.contextClick(NReport_contextmenu_POMobj.Figurecitation1()).build().perform();
				deleteFigurecitation1.pass("✅ The paragraph is clickable and responds appropriately when clicked");
			} catch (Exception e) {
				deleteFigurecitation1.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
			}
			driver.switchTo().defaultContent();
			Thread.sleep(2000);
			try {
				NReport_contextmenu_POMobj.DeleteCitation().click();
				deleteFigurecitation1.pass("✅ The paragraph is clickable and responds appropriately when clicked");
			} catch (Exception e) {
				deleteFigurecitation1.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				NReport_contextmenu_POMobj.confirmdelete().click();
				deleteFigurecitation1.pass("✅ The paragraph is clickable and responds appropriately when clicked");
			} catch (Exception e) {
				deleteFigurecitation1.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
			}
		}

	}


	public void Figurecitation() throws InterruptedException {

		ExtentTest Figurecitation = Figureverify.createNode("Verify that the Figure citation in negative scenarios");

		driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);


		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_contextmenu_POMobj.selectpara1());
			Figurecitation.pass("✅ scroll is done");
		} catch (Exception e) {
			Figurecitation.fail("❌ scroll is not done"+e.getMessage());
		}
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.selectpara13().click();
			NReport_contextmenu_POMobj.selectpara13().sendKeys(Keys.HOME);
			Figurecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
		} catch (Exception e) {
			Figurecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
		Thread.sleep(2000);


		try {
			act.moveToElement(NReport_contextmenu_POMobj.selectpara13()).contextClick(NReport_contextmenu_POMobj.selectpara13()).build().perform();
			Figurecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
		} catch (Exception e) {
			Figurecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
		driver.switchTo().defaultContent();



		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.FigureCitation().click();
			Figurecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
		} catch (Exception e) {
			Figurecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
		try {
			Thread.sleep(3000);
			NReport_contextmenu_POMobj.SelectFiguredropdown().click();
			Figurecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
		} catch (Exception e) {
			Figurecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
		try {
			NReport_contextmenu_POMobj.optionselectFigure().click();
			Figurecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
		} catch (Exception e) {
			Figurecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.CitationText().clear();
			Thread.sleep(2000);
			NReport_contextmenu_POMobj.CitationText().sendKeys("Figure 2aaaa");
			Figurecitation.pass("✅ New Citation Text has been inserted");
		} catch (Exception e) {
			Figurecitation.fail("❌ Citation Text have not been inserted"+e.getMessage());
		}
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.FigureUpdateCitation().click();
			Figurecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
		} catch (Exception e) {
			Figurecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}

		String WarningPopup = NReport_contextmenu_POMobj.WarningPopup().getText();
		System.out.println(WarningPopup);
		Figurecitation.info(WarningPopup);

		if (WarningPopup.equalsIgnoreCase("Please enter a citation that includes the correct figure number.")) {
			System.out.println("PASS");

		} else {
			System.out.println("FAIL");
		}
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.WarningPopupOK().click();
			Figurecitation.pass("✅ Ok button has selected");
		} catch (Exception e) {
			Figurecitation.fail("❌ Ok button have not selected"+e.getMessage());
		}

		try {
			NReport_contextmenu_POMobj.CitationText().clear();
			Thread.sleep(2000);
			NReport_contextmenu_POMobj.CitationText().sendKeys("Fig 1");
			Figurecitation.pass("✅ New Citation Text has been inserted");
		} catch (Exception e) {
			Figurecitation.fail("❌ Citation Text have not been inserted"+e.getMessage());
		}
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.FigureUpdateCitation().click();
			Figurecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
		} catch (Exception e) {
			Figurecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
	}

	//	             Empty figure Option
	public void EmptyValueFigcitation2() throws InterruptedException {

		ExtentTest EmptyValueFigcitation = Figureverify.createNode("Verify that the Figure citation in negative scenarios");

		driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);


		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_contextmenu_POMobj.selectpara2());
			EmptyValueFigcitation.pass("✅ scroll is done");
		} catch (Exception e) {
			EmptyValueFigcitation.fail("❌ scroll is not done"+e.getMessage());
		}
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.selectpara2().click();
			NReport_contextmenu_POMobj.selectpara2().sendKeys(Keys.HOME);
			EmptyValueFigcitation.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
		} catch (Exception e) {
			EmptyValueFigcitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
		Thread.sleep(2000);


		try {
			act.moveToElement(NReport_contextmenu_POMobj.selectpara2()).contextClick(NReport_contextmenu_POMobj.selectpara2()).build().perform();
			EmptyValueFigcitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
		} catch (Exception e) {
			EmptyValueFigcitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
		driver.switchTo().defaultContent();

		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.FigureCitation().click();
			EmptyValueFigcitation.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
		} catch (Exception e) {
			EmptyValueFigcitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
		try {
			Thread.sleep(3000);
			NReport_contextmenu_POMobj.SelectFiguredropdown().click();
			EmptyValueFigcitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
		} catch (Exception e) {
			EmptyValueFigcitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
		try {
			NReport_contextmenu_POMobj.optionselectFigure1().click();
			EmptyValueFigcitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
		} catch (Exception e) {
			EmptyValueFigcitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.CitationText().clear();
			Thread.sleep(2000);
			NReport_contextmenu_POMobj.CitationText().sendKeys("");
			EmptyValueFigcitation.pass("✅ New Citation Text has been inserted");
		} catch (Exception e) {
			EmptyValueFigcitation.fail("❌ Citation Text have not been inserted"+e.getMessage());
		}
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.FigureUpdateCitation().click();
			EmptyValueFigcitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
		} catch (Exception e) {
			EmptyValueFigcitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}

		String WarningPopup = NReport_contextmenu_POMobj.WarningPopup().getText();
		System.out.println(WarningPopup);
		EmptyValueFigcitation.info(WarningPopup);

		if (WarningPopup.equalsIgnoreCase("Please enter a citation that includes the correct figure number.")) {
			System.out.println("PASS");

		} else {
			System.out.println("FAIL");
		}
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.WarningPopupOK().click();
			EmptyValueFigcitation.pass("✅ Ok button has selected");
		} catch (Exception e) {
			EmptyValueFigcitation.fail("❌ Ok button have not selected"+e.getMessage());
		}

		try {
			NReport_contextmenu_POMobj.CitationText().clear();
			Thread.sleep(2000);
			NReport_contextmenu_POMobj.CitationText().sendKeys("Figure 2");
			EmptyValueFigcitation.pass("✅ New Citation Text has been inserted");
		} catch (Exception e) {
			EmptyValueFigcitation.fail("❌ Citation Text have not been inserted"+e.getMessage());
		}
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.FigureUpdateCitation().click();
			EmptyValueFigcitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
		} catch (Exception e) {
			EmptyValueFigcitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
	}


	public void RangeCitation1() throws InterruptedException {
		ExtentTest RangeCitation = Figureverify.createNode("Verify that the Figure citation in Range citation ");

		driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);


		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_contextmenu_POMobj.selectpara2());
			RangeCitation.pass("✅ scroll is done");
		} catch (Exception e) {
			RangeCitation.fail("❌ scroll is not done"+e.getMessage());
		}
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.selectpara2().click();
			NReport_contextmenu_POMobj.selectpara2().sendKeys(Keys.HOME);
			RangeCitation.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
		} catch (Exception e) {
			RangeCitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
		Thread.sleep(2000);


		try {
			act.moveToElement(NReport_contextmenu_POMobj.selectpara2()).contextClick(NReport_contextmenu_POMobj.selectpara2()).build().perform();
			RangeCitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
		} catch (Exception e) {
			RangeCitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
		driver.switchTo().defaultContent();

		Thread.sleep(2000);

		try {
			NReport_contextmenu_POMobj.FigureCitation().click();
			RangeCitation.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
		} catch (Exception e) {
			RangeCitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
		Thread.sleep(3000);
		try {
			NReport_contextmenu_POMobj.RangeCitation().click();
			RangeCitation.pass("✅ The range citation radio button has selected");

		} catch (Exception e) {
			RangeCitation.fail("❌ The range citation radio button have not selected"+e.getMessage());

		}
		try {
			Thread.sleep(3000);
			NReport_contextmenu_POMobj.StartFigureRangrcitation().click();
			RangeCitation.pass("✅ The Start Figure range citation option is selected");
		} catch (Exception e) {
			RangeCitation.fail("❌ The Start Figure range citation option is not selected"+e.getMessage());
		}
		try {
			NReport_contextmenu_POMobj.optionselectFigure().click();
			RangeCitation.pass("✅ The selected dropdown figure option is selected");
		} catch (Exception e) {
			RangeCitation.fail("❌ The selected dropdown figure option is not selected"+e.getMessage());
		}
		Thread.sleep(2000);
		try {
			Thread.sleep(3000);
			NReport_contextmenu_POMobj.EndFigureRangrcitation().click();
			RangeCitation.pass("✅ The End Figure range citation option is selected");
		} catch (Exception e) {
			RangeCitation.fail("❌ The End Figure range citation option is not selected"+e.getMessage());
		}
		try {
			NReport_contextmenu_POMobj.optionselectFigure().click();
			RangeCitation.pass("✅ The selected dropdown figure option is selected");
		} catch (Exception e) {
			RangeCitation.fail("❌ The selected dropdown figure option is not selected"+e.getMessage());
		}

		Thread.sleep(2000);

		try {
			NReport_contextmenu_POMobj.RangeCitationText().clear();
			Thread.sleep(2000);
			NReport_contextmenu_POMobj.RangeCitationText().sendKeys("");
			RangeCitation.pass("✅ New Citation Text has been inserted");
		} catch (Exception e) {
			RangeCitation.fail("❌ Citation Text have not been inserted"+e.getMessage());
		}
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.FigureUpdateCitation().click();
			RangeCitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
		} catch (Exception e) {
			RangeCitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}

		String WarningPopup = NReport_contextmenu_POMobj.WarningPopup().getText();
		System.out.println(WarningPopup);
		RangeCitation.info(WarningPopup);

		if (WarningPopup.equalsIgnoreCase("Please enter a citation using only the selected start and end figure numbers, formatted as a range with a hyphen between the numbers.")) {
			System.out.println("PASS");

		} else {
			System.out.println("FAIL");
		}
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.WarningPopupOK().click();
			RangeCitation.pass("✅ Ok button has selected");
		} catch (Exception e) {
			RangeCitation.fail("❌ Ok button have not selected"+e.getMessage());
		}
		Thread.sleep(2000);
		try {

			NReport_contextmenu_POMobj.RangeCitationText().sendKeys("Figures 1–3");
			RangeCitation.pass("✅ New Citation Text has been inserted");
		} catch (Exception e) {
			RangeCitation.fail("❌ Citation Text have not been inserted"+e.getMessage());
		}
		Thread.sleep(2000);
		try {
			NReport_contextmenu_POMobj.FigureUpdateCitation().click();
			RangeCitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
		} catch (Exception e) {
			RangeCitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
		}
	}
	//table citation


	public int no_of_Tableinpanel;
	public int no_of_Tableinbody;
	public int no_of_Tablecitationinpanel;
	public int no_of_Tablecitationinbody;
	public int no_of_Tablecitationafter;
	public int no_of_Tablepanel;

	int sizetable;

	public void No_of_Table() throws InterruptedException, IOException {
		ExtentTest Tableverify = extent.createTest("Verify the Table functionality in the article");
		ExtentTest No_of_Table1 = Tableverify.createNode("Verify the number of Tables included in the article");
		Thread.sleep(3000);
		driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		sizetable = NReport_contextmenu_POMobj.no_of_tablebody().size();
		No_of_Table1.info("No.of.Table  :"+sizetable);
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		try {
			NReport_contextmenu_POMobj.Tableleftpanel().click();
			No_of_Table1.pass("✅ The Table icon is clickable");
		} catch (Exception e) {
			No_of_Table1.fail("❌ The Table icon is not clickable");
			No_of_Table1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}
	//	public void highlight_Table() throws InterruptedException, IOException {
	//		ExtentTest highlight_Table = Tableverify.createNode("Verify that the Table within the article is properly highlighted");
	//		if (sizetable>0) {
	//			int no_of_tablepanel = NReport_contextmenu_POMobj.no_of_tablepanel().size();
	//			Thread.sleep(2000);
	//			System.out.println("No.of.Table in panel  :"+no_of_tablepanel);
	//
	//			for (int MutipleTablecitationList = 1; MutipleTablecitationList < sizetable+1; MutipleTablecitationList++) {
	//				List<WebElement> listTableinpanel = NReport_contextmenu_POMobj.Tablelist(MutipleTablecitationList);
	//				for (WebElement listofTable : listTableinpanel) {
	//					listofTable.click();
	//					highlight_Table.pass("Table is clickable  :"+MutipleTablecitationList);
	//					Thread.sleep(3000);	
	//				}
	//			}
	//		}
	//		else {
	//			Thread.sleep(2000);
	//			try {
	//				NReport_contextmenu_POMobj.Tableleftpanel().click();
	//				highlight_Table.pass("✅ Table icon is clickable");
	//			} catch (Exception e) {
	//				highlight_Table.fail("❌ Table icon is not clickable"+e.getMessage());
	//				highlight_Table.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
	//			}
	//			highlight_Table.info("In this article no Table are there");
	//			System.out.println("In this article no Table are there");
	//		}
	//	}

	//	public void citationqual_Table() throws InterruptedException {
	//		if (sizetable>0) {
	//			ExtentTest citationinpanel1 = Tableverify.createNode("Verify the total number of citations included in the article");
	//			driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
	//			Thread.sleep(2000);
	//			int no_of_tablecitationinbody = NReport_contextmenu_POMobj.no_of_tablecitationinbody().size();
	//			citationinpanel1.info("No_of_Tablecitationinbody   :" + no_of_tablecitationinbody);
	//			driver.switchTo().defaultContent();
	//			Thread.sleep(2000);
	//			int no_of_tablecitationinpanel = NReport_contextmenu_POMobj.no_of_tablecitationinpanel().size();
	//			citationinpanel1.info("No_of_Tablecitationinpanel   :" + no_of_tablecitationinpanel);
	//			Thread.sleep(2000);
	//			if (no_of_tablecitationinbody==no_of_tablecitationinpanel) {
	//				System.out.println("Pass");
	//				citationinpanel1.pass("The number of Table citations in the panel matches the number of Table citations in the body");
	//			} else {
	//				System.out.println("Fail");
	//				citationinpanel1.fail("The number of Table citations in the panel does not match the number of Table citations in the body");
	//			}
	//		}
	//
	//	}
	//	//	public void citaionsclick_Table() throws InterruptedException {
	//	//		if (sizetable>0) {
	//	//			ExtentTest citaionsclick1 = Tableverify.createNode("Verify that citations within the article are clickable");
	//	//			for (int Contexttable = 1; Contexttable < sizetable+1; Contexttable++) {
	//	//				for (int contexttablecitations = 1; contexttablecitations < 5; contexttablecitations++) {
	//	//					if (!NReport_contextmenu_POMobj.eachTablecitation(Contexttable,contexttablecitations).isEmpty() && NReport_contextmenu_POMobj.eachTablecitation(Contexttable,contexttablecitations).get(0).isDisplayed()) {
	//	//						Thread.sleep(2000);	
	//	//						NReport_contextmenu_POMobj.eachTablecitation(Contexttable,contexttablecitations).get(0).click();
	//	//						citaionsclick1.pass("citation click in the "+"Table no  :"+Contexttable+"Citation no  :"+contexttablecitations);
	//	//					}      
	//	//
	//	//				}
	//	//			}
	//	//		}
	//	//
	//	//	}
	//
	//	public void addcitation_Table() throws InterruptedException {
	//		if (sizetable>0) {
	//			ExtentTest Tablecitation = Tableverify.createNode("Verify that the Table citation has been added to the article");
	//			Thread.sleep(2000);
	//			NReport_contextmenu_POMobj.Tableleftpanel().click();
	//			driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
	//			Thread.sleep(2000);
	//			executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	//			Thread.sleep(2000);
	//
	//			int no_of_tablebody = NReport_contextmenu_POMobj.no_of_tablebody().size();
	//			Tablecitation.info("no_of_Table  :"+no_of_tablebody);
	//
	//
	//			try {
	//				executor.executeScript("arguments[0].scrollIntoView(true);",NReport_contextmenu_POMobj.selectpara13());
	//				Tablecitation.pass("✅ scroll is done");
	//			} catch (Exception e) {
	//				Tablecitation.fail("❌ scroll is not done"+e.getMessage());
	//			}
	//			Thread.sleep(2000);
	//			try {
	//				NReport_contextmenu_POMobj.selectpara13().click();
	//				NReport_contextmenu_POMobj.selectpara13().sendKeys(Keys.HOME);
	//				Tablecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
	//			} catch (Exception e) {
	//				Tablecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//			}
	//			Thread.sleep(2000);
	//			try {
	//				act.moveToElement(NReport_contextmenu_POMobj.selectpara13()).contextClick(NReport_contextmenu_POMobj.selectpara13()).build().perform();
	//				Tablecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//			} catch (Exception e) {
	//				Tablecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//			}
	//			driver.switchTo().defaultContent();
	//			Thread.sleep(2000);	
	//
	//			try {
	//				NReport_contextmenu_POMobj.TableCitation().click();
	//				Tablecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
	//			} catch (Exception e) {
	//				Tablecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//			}
	//			try {
	//				Thread.sleep(3000);
	//				//					optionselectTable
	//				NReport_contextmenu_POMobj.SelectTabledropdown().click();
	//				Tablecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//			} catch (Exception e) {
	//				Tablecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//			}
	//			Thread.sleep(3000);
	//			//int no_of_Table = NReport_contextmenu_POMobj.no_of_Table().size();
	//			//Tablecitation.info("no_of_Table  :"+no_of_Table);
	//			//driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
	//			Thread.sleep(2000);
	//			int no_of_Tablecitationincontextmenu = NReport_contextmenu_POMobj.no_of_Tablecitationincontextmenu().size();
	//			Tablecitation.info("no_of_Tablecitationincontextmenu    :" + no_of_Tablecitationincontextmenu);
	//			Thread.sleep(2000);
	//			if (no_of_Tablecitationincontextmenu==no_of_tablebody) {
	//				System.out.println("Pass");
	//				Tablecitation.pass("✅ Verify the Table ciation matches the left panel Table");
	//			} else {
	//				System.out.println("Fail");
	//				Tablecitation.fail("❌ Verify that the Table ciation does not matches the left panel Table");
	//			}
	//			Thread.sleep(3000);
	//			//				driver.switchTo().defaultContent();
	//
	//			try {
	//				NReport_contextmenu_POMobj.optionselectTable().click();
	//				Tablecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//			} catch (Exception e) {
	//				Tablecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//			}
	//
	//			Thread.sleep(2000);
	//			try {
	//				NReport_contextmenu_POMobj.TableUpdateCitation().click();
	//				Tablecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//			} catch (Exception e) {
	//				Tablecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//			}
	//			Thread.sleep(2000);
	//			try {
	//				NReport_contextmenu_POMobj.Tableleftpanel().click();
	//				Tablecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//			} catch (Exception e) {
	//				Tablecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//			}
	//			Thread.sleep(2000);
	//			int no_of_tablecitationinpanel = NReport_contextmenu_POMobj.no_of_tablecitationinpanel().size();
	//			Tablecitation.info("no_of_Tablecitationinpanel  :"+no_of_tablecitationinpanel);
	//			driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
	//			Thread.sleep(2000);
	//			int no_of_tablecitationinbody = NReport_contextmenu_POMobj.no_of_tablecitationinbody().size();
	//			Tablecitation.info("no_of_Tablecitationinbody    :" + no_of_tablecitationinbody);
	//			Thread.sleep(2000);
	//			if (no_of_tablecitationinbody==no_of_tablecitationinpanel) {
	//				System.out.println("Pass");
	//				Tablecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//			} else {
	//				System.out.println("Fail");
	//				Tablecitation.fail("❌ The paragraph is not clickable or does not respond when clicked");
	//			}
	//
	//		}
	//
	//	}
	//
	//
	//	public void deleteTablecitation() throws InterruptedException {
	//		if (sizetable>0) {
	//			ExtentTest deleteTablecitation1 = Tableverify.createNode("Verify that the Table citation has been deleted from the article");
	//			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_contextmenu_POMobj.Tablecitation1());
	//			try {
	//				act.contextClick(NReport_contextmenu_POMobj.Tablecitation1()).build().perform();
	//				deleteTablecitation1.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//			} catch (Exception e) {
	//				deleteTablecitation1.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//			}
	//			driver.switchTo().defaultContent();
	//			Thread.sleep(2000);
	//			try {
	//				NReport_contextmenu_POMobj.DeleteCitation().click();
	//				deleteTablecitation1.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//			} catch (Exception e) {
	//				deleteTablecitation1.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//			}
	//			Thread.sleep(2000);
	//			try {
	//				NReport_contextmenu_POMobj.confirmdelete().click();
	//				deleteTablecitation1.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//			} catch (Exception e) {
	//				deleteTablecitation1.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//			}
	//		}
	//
	//	}
	//
	//
	//	public void Tablecitation() throws InterruptedException {
	//
	//		ExtentTest Tablecitation = Tableverify.createNode("Verify that the Table citation in negative scenarios");
	//
	//		driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
	//		Thread.sleep(2000);
	//		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	//		Thread.sleep(2000);
	//
	//
	//		try {
	//			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_contextmenu_POMobj.selectpara1());
	//			Tablecitation.pass("✅ scroll is done");
	//		} catch (Exception e) {
	//			Tablecitation.fail("❌ scroll is not done"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.selectpara1().click();
	//			NReport_contextmenu_POMobj.selectpara1().sendKeys(Keys.HOME);
	//			Tablecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
	//		} catch (Exception e) {
	//			Tablecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//
	//
	//		try {
	//			act.moveToElement(NReport_contextmenu_POMobj.selectpara1()).contextClick(NReport_contextmenu_POMobj.selectpara1()).build().perform();
	//			Tablecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//		} catch (Exception e) {
	//			Tablecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//		driver.switchTo().defaultContent();
	//
	//
	//
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.TableCitation().click();
	//			Tablecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
	//		} catch (Exception e) {
	//			Tablecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//		try {
	//			Thread.sleep(3000);
	//			NReport_contextmenu_POMobj.SelectTabledropdown().click();
	//			Tablecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//		} catch (Exception e) {
	//			Tablecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//		try {
	//			NReport_contextmenu_POMobj.optionselectTable().click();
	//			Tablecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//		} catch (Exception e) {
	//			Tablecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.CitationText().clear();
	//			Thread.sleep(2000);
	//			NReport_contextmenu_POMobj.CitationText().sendKeys("Table 2aaaa");
	//			Tablecitation.pass("✅ New Citation Text has been inserted");
	//		} catch (Exception e) {
	//			Tablecitation.fail("❌ Citation Text have not been inserted"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.TableUpdateCitation().click();
	//			Tablecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//		} catch (Exception e) {
	//			Tablecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//
	//		String WarningPopup = NReport_contextmenu_POMobj.WarningPopup().getText();
	//		System.out.println(WarningPopup);
	//		Tablecitation.info(WarningPopup);
	//
	//		if (WarningPopup.equalsIgnoreCase("Please enter a citation that includes the correct Table number.")) {
	//			System.out.println("PASS");
	//
	//		} else {
	//			System.out.println("FAIL");
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.WarningPopupOK().click();
	//			Tablecitation.pass("✅ Ok button has selected");
	//		} catch (Exception e) {
	//			Tablecitation.fail("❌ Ok button have not selected"+e.getMessage());
	//		}
	//
	//		try {
	//			NReport_contextmenu_POMobj.CitationText().clear();
	//			Thread.sleep(2000);
	//			NReport_contextmenu_POMobj.CitationText().sendKeys("Tab 1");
	//			Tablecitation.pass("✅ New Citation Text has been inserted");
	//		} catch (Exception e) {
	//			Tablecitation.fail("❌ Citation Text have not been inserted"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.TableUpdateCitation().click();
	//			Tablecitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//		} catch (Exception e) {
	//			Tablecitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//	}
	//
	//	//	             Empty Table Option
	//	public void EmptyValueFigcitation() throws InterruptedException {
	//
	//		ExtentTest EmptyValueFigcitation = Tableverify.createNode("Verify that the Table citation in negative scenarios");
	//
	//		driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
	//		Thread.sleep(2000);
	//		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	//		Thread.sleep(2000);
	//
	//
	//		try {
	//			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_contextmenu_POMobj.selectpara2());
	//			EmptyValueFigcitation.pass("✅ scroll is done");
	//		} catch (Exception e) {
	//			EmptyValueFigcitation.fail("❌ scroll is not done"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.selectpara2().click();
	//			NReport_contextmenu_POMobj.selectpara2().sendKeys(Keys.HOME);
	//			EmptyValueFigcitation.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
	//		} catch (Exception e) {
	//			EmptyValueFigcitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//
	//
	//		try {
	//			act.moveToElement(NReport_contextmenu_POMobj.selectpara2()).contextClick(NReport_contextmenu_POMobj.selectpara2()).build().perform();
	//			EmptyValueFigcitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//		} catch (Exception e) {
	//			EmptyValueFigcitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//		driver.switchTo().defaultContent();
	//
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.TableCitation().click();
	//			EmptyValueFigcitation.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
	//		} catch (Exception e) {
	//			EmptyValueFigcitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//		try {
	//			Thread.sleep(3000);
	//			NReport_contextmenu_POMobj.SelectTabledropdown().click();
	//			EmptyValueFigcitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//		} catch (Exception e) {
	//			EmptyValueFigcitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//		try {
	//			NReport_contextmenu_POMobj.optionselectTable2().click();
	//			EmptyValueFigcitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//		} catch (Exception e) {
	//			EmptyValueFigcitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.CitationText().clear();
	//			Thread.sleep(2000);
	//			NReport_contextmenu_POMobj.CitationText().sendKeys("");
	//			EmptyValueFigcitation.pass("✅ New Citation Text has been inserted");
	//		} catch (Exception e) {
	//			EmptyValueFigcitation.fail("❌ Citation Text have not been inserted"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.TableUpdateCitation().click();
	//			EmptyValueFigcitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//		} catch (Exception e) {
	//			EmptyValueFigcitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//
	//		String WarningPopup = NReport_contextmenu_POMobj.WarningPopup().getText();
	//		System.out.println(WarningPopup);
	//		EmptyValueFigcitation.info(WarningPopup);
	//
	//		if (WarningPopup.equalsIgnoreCase("Please enter a citation that includes the correct Table number.")) {
	//			System.out.println("PASS");
	//
	//		} else {
	//			System.out.println("FAIL");
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.WarningPopupOK().click();
	//			EmptyValueFigcitation.pass("✅ Ok button has selected");
	//		} catch (Exception e) {
	//			EmptyValueFigcitation.fail("❌ Ok button have not selected"+e.getMessage());
	//		}
	//
	//		try {
	//			NReport_contextmenu_POMobj.CitationText().clear();
	//			Thread.sleep(2000);
	//			NReport_contextmenu_POMobj.CitationText().sendKeys("Table 2");
	//			EmptyValueFigcitation.pass("✅ New Citation Text has been inserted");
	//		} catch (Exception e) {
	//			EmptyValueFigcitation.fail("❌ Citation Text have not been inserted"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.TableUpdateCitation().click();
	//			EmptyValueFigcitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//		} catch (Exception e) {
	//			EmptyValueFigcitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//	}
	//
	//
	//	public void RangeCitation() throws InterruptedException {
	//		ExtentTest RangeCitation = Tableverify.createNode("Verify that the Table citation in Range citation ");
	//
	//		driver.switchTo().frame(NReport_contextmenu_POMobj.iframebodytext());
	//		Thread.sleep(2000);
	//		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
	//		Thread.sleep(2000);
	//
	//
	//		try {
	//			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_contextmenu_POMobj.selectpara2());
	//			RangeCitation.pass("✅ scroll is done");
	//		} catch (Exception e) {
	//			RangeCitation.fail("❌ scroll is not done"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.selectpara2().click();
	//			NReport_contextmenu_POMobj.selectpara2().sendKeys(Keys.HOME);
	//			RangeCitation.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
	//		} catch (Exception e) {
	//			RangeCitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//
	//
	//		try {
	//			act.moveToElement(NReport_contextmenu_POMobj.selectpara2()).contextClick(NReport_contextmenu_POMobj.selectpara2()).build().perform();
	//			RangeCitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//		} catch (Exception e) {
	//			RangeCitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//		driver.switchTo().defaultContent();
	//
	//		Thread.sleep(2000);
	//
	//		try {
	//			NReport_contextmenu_POMobj.TableCitation().click();
	//			RangeCitation.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
	//		} catch (Exception e) {
	//			RangeCitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//		Thread.sleep(3000);
	//		try {
	//			NReport_contextmenu_POMobj.RangeCitation().click();
	//			RangeCitation.pass("✅ The range citation radio button has selected");
	//		} catch (Exception e) {
	//			RangeCitation.fail("❌ The range citation radio button have not selected"+e.getMessage());
	//		}
	//		try {
	//			Thread.sleep(3000);
	//			NReport_contextmenu_POMobj.StartTableRangrcitation().click();
	//			RangeCitation.pass("✅ The Start Table range citation option is selected");
	//		} catch (Exception e) {
	//			RangeCitation.fail("❌ The Start Table range citation option is not selected"+e.getMessage());
	//		}
	//		try {
	//			NReport_contextmenu_POMobj.optionselectTable().click();
	//			RangeCitation.pass("✅ The selected dropdown Table option is selected");
	//		} catch (Exception e) {
	//			RangeCitation.fail("❌ The selected dropdown Table option is not selected"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			Thread.sleep(3000);
	//			NReport_contextmenu_POMobj.EndTableRangrcitation().click();
	//			RangeCitation.pass("✅ The End Table range citation option is selected");
	//		} catch (Exception e) {
	//			RangeCitation.fail("❌ The End Table range citation option is not selected"+e.getMessage());
	//		}
	//		try {
	//			NReport_contextmenu_POMobj.optionselectTable().click();
	//			RangeCitation.pass("✅ The selected dropdown Table option is selected");
	//		} catch (Exception e) {
	//			RangeCitation.fail("❌ The selected dropdown Table option is not selected"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.RangeCitationText().clear();
	//			Thread.sleep(2000);
	//			NReport_contextmenu_POMobj.RangeCitationText().sendKeys("");
	//			RangeCitation.pass("✅ New Citation Text has been inserted");
	//		} catch (Exception e) {
	//			RangeCitation.fail("❌ Citation Text have not been inserted"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.TableUpdateCitation().click();
	//			RangeCitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//		} catch (Exception e) {
	//			RangeCitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//
	//		String WarningPopup = NReport_contextmenu_POMobj.WarningPopup().getText();
	//		System.out.println(WarningPopup);
	//		RangeCitation.info(WarningPopup);
	//
	//		if (WarningPopup.equalsIgnoreCase("Please enter a citation using only the selected start and end Table numbers, formatted as a range with a hyphen between the numbers.")) {
	//			System.out.println("PASS");
	//
	//		} else {
	//			System.out.println("FAIL");
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.WarningPopupOK().click();
	//			RangeCitation.pass("✅ Ok button has selected");
	//		} catch (Exception e) {
	//			RangeCitation.fail("❌ Ok button have not selected"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.RangeCitationText().sendKeys("Tables 1–3");
	//			RangeCitation.pass("✅ New Citation Text has been inserted");
	//		} catch (Exception e) {
	//			RangeCitation.fail("❌ Citation Text have not been inserted"+e.getMessage());
	//		}
	//		Thread.sleep(2000);
	//		try {
	//			NReport_contextmenu_POMobj.TableUpdateCitation().click();
	//			RangeCitation.pass("✅ The paragraph is clickable and responds appropriately when clicked");
	//		} catch (Exception e) {
	//			RangeCitation.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
	//		}
	//	}

}

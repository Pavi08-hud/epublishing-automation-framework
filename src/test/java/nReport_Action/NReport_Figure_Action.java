package nReport_Action;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.NReport_Figure_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;

public class NReport_Figure_Action extends NReport_Runner{

	NReport_Figure_POM NReport_Figure_POMobj=new NReport_Figure_POM();
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	ExtentTest figureverify = extent.createTest("Verify that the No_of_figure");
	public int no_of_figureinpanel;
	public int no_of_figureinbody;
	public int no_of_figurecitationinpanel;
	public int no_of_figurecitationinbody;
	public int no_of_figurecitationafter;
	//	ExtentTest No_of_figure;
	//	ExtentTest highlight_figure;
	//	ExtentTest citationinpanel;
	//	ExtentTest citaionsclick;
	//	ExtentTest addcitationfigure;
	//	ExtentTest deletefigurecitation;
	int size;

	public void No_of_figure() throws InterruptedException, IOException {

		ExtentTest No_of_figure1 = figureverify.createNode("Verify that the no of figure in the article");
		Thread.sleep(3000);
		driver.switchTo().frame(NReport_Figure_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		size = NReport_Figure_POMobj.no_of_Figure().size();
		No_of_figure1.info("No.of.Figure  :"+size);
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		try {
			NReport_Figure_POMobj.figureicon().click();
			No_of_figure1.pass("✅ Figure icon is clickable");
		} catch (Exception e) {
			No_of_figure1.fail("❌ Figure icon is not clickable");
			No_of_figure1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}
	public void highlight_figure() throws InterruptedException, IOException {
		ExtentTest highlight_figure1 = figureverify.createNode("Verify that the highlight figure in the article");
		if (size>0) {
			no_of_figureinpanel = NReport_Figure_POMobj.no_of_Figureinpanel().size();
			Thread.sleep(2000);
			System.out.println("No.of.Figure in panel  :"+no_of_figureinpanel);

			for (figureinpanellist = 1; figureinpanellist < no_of_figureinpanel+1; figureinpanellist++) {
				List<WebElement> listEquationinpanel = NReport_Figure_POMobj.listFigureinpanel();
				for (WebElement listofeq : listEquationinpanel) {
					listofeq.click();
					highlight_figure1.pass("Figures in the list panel"+ figureinpanellist);
					Thread.sleep(2000);	
					//				for (WebElement eqbyli : equationlist) {
					//					String afterColor = eqbyli.getCssValue("background-color");
					//					System.out.println("afterColor  :" + afterColor);
					//					String beforeColor = NReport_Figure_POMobj.Figure1().getCssValue("background-color");
					//					System.out.println("beforeColor  :" + beforeColor);
					//					if (!beforeColor.equals(afterColor)) {
					//					    System.out.println("Element is highlighted after click.");
					//					} else {
					//					    System.out.println("No visual change detected.");
					//					}
					//			}

				}
			}
		}
		else {
			Thread.sleep(2000);
			try {
				NReport_Figure_POMobj.figureicon().click();
				highlight_figure1.pass("✅ Figure icon is clickable");
			} catch (Exception e) {
				highlight_figure1.fail("❌ Figure icon is not clickable"+e.getMessage());
				highlight_figure1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
			highlight_figure1.info("In this article no figure are there");
			System.out.println("In this article no Equation are there");
		}
	}
	public void citationqual_figure() throws InterruptedException {
		if (size>0) {
			ExtentTest citationinpanel1 = figureverify.createNode("Verify that the No_of_citation in the article");
			driver.switchTo().frame(NReport_Figure_POMobj.iframebodytext());
			Thread.sleep(2000);
			no_of_figurecitationinbody = NReport_Figure_POMobj.no_of_figurecitationinbody().size();
			citationinpanel1.info("No_of_figurecitationinbody   :" + no_of_figurecitationinbody);
			driver.switchTo().defaultContent();
			Thread.sleep(2000);
			no_of_figurecitationinpanel = NReport_Figure_POMobj.no_of_figurecitationinpanel().size();
			citationinpanel1.info("No_of_figurecitationinpanel   :" + no_of_figurecitationinpanel);
			Thread.sleep(2000);
			if (no_of_figurecitationinbody==no_of_figurecitationinpanel) {
				System.out.println("Pass");
				citationinpanel1.pass("No of figurecitationinpanel and the No of figurecitationinbody is matched");
			} else {
				System.out.println("Fail");
				citationinpanel1.fail("No of figurecitationinpanel and the No of figurecitationinbody is not matched");
			}
		}

	}
	public void citaionsclick_figure() throws InterruptedException {
		if (size>0) {
			ExtentTest citaionsclick1 = figureverify.createNode("Verify that the citation click in the article");
			for (figure = 1; figure < no_of_figureinpanel+1; figure++) {
				for (figurecitations = 1; figurecitations < 5; figurecitations++) {
					if (!NReport_Figure_POMobj.eachfigurecitation().isEmpty() && NReport_Figure_POMobj.eachfigurecitation().get(0).isDisplayed()) {
						Thread.sleep(2000);	
						NReport_Figure_POMobj.eachfigurecitation().get(0).click();
						citaionsclick1.pass("citation click in the "+"Figure no  :"+figure+"Citation no  :"+figurecitations);

					}      

				}
			}
		}

	}

	//	public void equationupdate_figure() throws InterruptedException {
	//		Thread.sleep(2000);
	//		NReport_Figure_POMobj.equationupdate().click();	
	//	}


	public void addcitation_figure() throws InterruptedException {
		if (size>0) {
			ExtentTest addcitationfigure1 = figureverify.createNode("Verify that the addcitationfigure in the article");
			Thread.sleep(2000);
			NReport_Figure_POMobj.figureicon().click();
			driver.switchTo().frame(NReport_Figure_POMobj.iframebodytext());
			Thread.sleep(2000);
			executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
			Thread.sleep(2000);


			try {
				int no_of_para_in_article = NReport_Figure_POMobj.no_of_para().size();
				addcitationfigure1.info("No_of_para_in_body matter  :"+no_of_para_in_article);
				System.out.println(no_of_para_in_article);
				addeqci = random.nextInt(no_of_para_in_article)+1;
				System.out.println("norandomInt1  "+addeqci);
				addeqci2 = random.nextInt(no_of_para_in_article)+1;
				System.out.println("norandomInt1  "+addeqci2);
			} catch (Exception e) {
				addcitationfigure1.fail("❌ no_of_para_in_article not getable");
			}


			try {
				executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Figure_POMobj.selectpara13());
				addcitationfigure1.pass("✅ scroll is done");
			} catch (Exception e) {
				addcitationfigure1.fail("❌ scroll is not done"+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				NReport_Figure_POMobj.selectpara13().click();
				NReport_Figure_POMobj.selectpara13().sendKeys(Keys.HOME);
				addcitationfigure1.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
			} catch (Exception e) {
				addcitationfigure1.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				String script = "var evt = new MouseEvent('contextmenu', {"
			              + "bubbles: true,"
			              + "cancelable: true,"
			              + "view: window"
			              + "});"
			              + "arguments[0].dispatchEvent(evt);";
				executor.executeScript(script, NReport_Figure_POMobj.selectpara13());
				addcitationfigure1.pass("✅ The user can right-click the paragraph.");
			} catch (Exception e) {
				addcitationfigure1.fail("❌ The user cannot right-click the paragraph."+e.getMessage());
			}
			driver.switchTo().defaultContent();
			Thread.sleep(2000);
			try {
				NReport_Figure_POMobj.figurecitationicon().click();
				addcitationfigure1.pass("✅ The TableCitation icon is clickable.");
			} catch (Exception e) {
				addcitationfigure1.fail("❌ The TableCitation icon is not clickable."+e.getMessage());
			}
			try {
				NReport_Figure_POMobj.selectfiguredrodown().click();
				addcitationfigure1.pass("✅ The SelectReference dropdown is accessible.");
			} catch (Exception e) {
				addcitationfigure1.fail("❌ The SelectReference dropdown is not accessible."+e.getMessage());
			}
			try {
				NReport_Figure_POMobj.optionselectfigure().click();
				addcitationfigure1.pass("✅ The options in the SelectReference dropdown are accessible.");
			} catch (Exception e) {
				addcitationfigure1.fail("❌ The options in the SelectReference dropdown are not accessible."+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				NReport_Figure_POMobj.updatefigure().click();
				addcitationfigure1.pass("✅ The Table Update button is clickable.");
			} catch (Exception e) {
				addcitationfigure1.fail("❌ The Table Update button is not clickable."+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				NReport_Figure_POMobj.figureicon().click();
				addcitationfigure1.pass("✅ The Figure Left Panel icon is clickable.");
			} catch (Exception e) {
				addcitationfigure1.fail("❌ The Figure Left Panel icon is not clickable."+e.getMessage());
			}
			Thread.sleep(2000);
			int no_of_figurecitationinpanel = NReport_Figure_POMobj.no_of_figurecitationinpanel().size();
			addcitationfigure1.info("No_of_figurecitationinpanel  :"+no_of_figurecitationinpanel);
			driver.switchTo().frame(NReport_Figure_POMobj.iframebodytext());
			Thread.sleep(2000);
			int no_of_figurecitationinbody = NReport_Figure_POMobj.no_of_figurecitationinbody().size();
			addcitationfigure1.info("No_of_figurecitationinbody    :" + no_of_figurecitationinbody);
			Thread.sleep(2000);
			if (no_of_figurecitationinbody==no_of_figurecitationinpanel) {
				addcitationfigure1.pass("✅ The number of figure citations in the panel matches the number of figure citations in the body.");
			} else {
				addcitationfigure1.fail("❌ The number of figure citations in the panel does not match the number of figure citations in the body.");
			}
		}

	}


	public void deletefigurecitation() throws InterruptedException {
		if (size>0) {
			ExtentTest deletefigurecitation1 = figureverify.createNode("Verify that the deletefigurecitation in the article");
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Figure_POMobj.figurecitation1());
			try {
				act.contextClick(NReport_Figure_POMobj.figurecitation1()).build().perform();
				deletefigurecitation1.pass("✅ The user can click the newly added Table citation.");
			} catch (Exception e) {
				deletefigurecitation1.fail("❌ The user cannot click the newly added Table citation."+e.getMessage());
			}
			driver.switchTo().defaultContent();
			Thread.sleep(2000);
			try {
				NReport_Figure_POMobj.DeleteCitation().click();
				deletefigurecitation1.pass("✅ The user can click the Delete Citation button.");
			} catch (Exception e) {
				deletefigurecitation1.fail("❌ The user cannot click the Delete Citation button."+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				NReport_Figure_POMobj.confirmdelete().click();
				deletefigurecitation1.pass("✅ The user can click the Confirm Delete button.");
			} catch (Exception e) {
				deletefigurecitation1.fail("❌ The user cannot click the Confirm Delete button."+e.getMessage());
			}
		}

	}
}

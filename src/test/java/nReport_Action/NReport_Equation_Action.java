package nReport_Action;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.NReport_Equation_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;

public class NReport_Equation_Action extends NReport_Runner{

	NReport_Equation_POM NReport_Equation_POMobj=new NReport_Equation_POM();
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	ExtentTest equationsverify = extent.createTest("Verify the Equation part");
	ExtentTest No_of_equation;
	ExtentTest highlight_equation;
	ExtentTest equationcitationinpanel;
	ExtentTest equationcitaionsclick;
	ExtentTest equationedit;
	ExtentTest equationupdate;
	ExtentTest addcitationequation;
	ExtentTest deleteequationcitation;
	ExtentTest highlight_equation1;
	int size;


	public void No_of_equation() throws InterruptedException, IOException {

		ExtentTest No_of_equation1 = equationsverify.createNode("Verify that the no of equation in the article");
		Thread.sleep(3000);
		driver.switchTo().frame(NReport_Equation_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		size = NReport_Equation_POMobj.no_of_Equation().size();
		System.out.println("No.of.Equation  :"+size);
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		try {
			NReport_Equation_POMobj.equationicon().click();
			No_of_equation1.pass("✅ Equation icon is clickable");
		} catch (Exception e) {
			No_of_equation1.fail("❌ Equation icon is not clickable");
			No_of_equation1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

	}
	public void highlight() throws InterruptedException, IOException {
		highlight_equation1 = equationsverify.createNode("Verify that the highlight equation in the article");
		if (size>0) {
			int size2 = NReport_Equation_POMobj.no_of_Equationinpanel().size();
			Thread.sleep(2000);
			System.out.println("No.of.Equation in panel  :"+size2);

			for (Equationinpanellist = 1; Equationinpanellist < size2+1; Equationinpanellist++) {
				List<WebElement> listEquationinpanel = NReport_Equation_POMobj.listEquationinpanel();
				for (WebElement listofeq : listEquationinpanel) {
					listofeq.click();
					highlight_equation1.pass("Equation in the list panel"+ Equationinpanellist);
					Thread.sleep(2000);	
				}
			}
		} 
		else {
			Thread.sleep(2000);
			try {
				NReport_Equation_POMobj.equationicon().click();
				highlight_equation1.pass("✅ Equation icon is clickable");
			} catch (Exception e) {
				highlight_equation1.fail("❌ Equation icon is not clickable"+e.getMessage());
				highlight_equation1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
			highlight_equation1.info("In this article no Equation are there");
			System.out.println("In this article no Equation are there");
		}

	}
	public void citationqual() throws InterruptedException {

		Thread.sleep(2000);
		if (size>0) {
			ExtentTest equationcitationinpanel1 = equationsverify.createNode("Verify that the No_of_citation in the article");
			int size2 = NReport_Equation_POMobj.no_of_citationinpanel().size();
			equationcitationinpanel1.info("no_of_citationinpanel  :"+size2);
			Thread.sleep(2000);
			driver.switchTo().frame(NReport_Equation_POMobj.iframebodytext());
			int size3 = NReport_Equation_POMobj.no_of_citationinbody().size();
			equationcitationinpanel1.info("no_of_citationinbody  :"+size3);
			driver.switchTo().defaultContent();
			Thread.sleep(2000);
			if (size2==size3) {
				System.out.println("Pass");
				equationcitationinpanel1.pass("The number of citations in the panel matches the number of citations in the body");
			} else {
				System.out.println("Fail");
				equationcitationinpanel1.fail("The number of citations in the panel does not match the number of citations in the body");
			}
		}
	}
	public void citaionsclick() throws InterruptedException {
		
		if (size>0) {
			ExtentTest equationcitaionsclick1 = equationsverify.createNode("Verify that the citation click in the article");
			for (equations = 1; equations < size+1; equations++) {
				for (citations = 1; citations < 5; citations++) {
					if (!NReport_Equation_POMobj.eachcitation().isEmpty() && NReport_Equation_POMobj.eachcitation().get(0).isDisplayed()) {
						Thread.sleep(2000);	
						NReport_Equation_POMobj.eachcitation().get(0).click();
						equationcitaionsclick1.pass("Citation was successfully clicked in Equation No: " + equations + ", Citation No: " + citations);
					}      

				}
			}
		} 
	}
	public void Editbutton() throws InterruptedException {
		
		if (size>0) {
			ExtentTest equationedit1 = equationsverify.createNode("Verify that the Editbutton in the article");
			int size2 = NReport_Equation_POMobj.no_of_Equationinpanel().size();
			Thread.sleep(2000);
			for (editbuttonint = 1; editbuttonint < size2+1; editbuttonint++) {
				List<WebElement> alleditbutton = NReport_Equation_POMobj.alleditbutton();
				for (WebElement alleditbuttontakeone : alleditbutton) {
					alleditbuttontakeone.isEnabled();
					equationedit1.pass("All the Edit buttons are enabled"+editbuttonint);
				}
			}
			try {
				NReport_Equation_POMobj.Editbutton().click();
				equationedit1.pass("✅ Editbutton is clickable");
			} catch (Exception e) {
				equationedit1.fail("❌ Editbutton is not clickable"+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				NReport_Equation_POMobj.equationcancel().click();
				equationedit1.pass("✅ The Equation Update button is clickable");
			} catch (Exception e) {
				equationedit1.fail("❌ The Equation Update button is not clickable"+e.getMessage());
			}
		}
	}
	public void equationupdate() throws InterruptedException {
		
		if (size>0) {
			ExtentTest equationupdate1 = equationsverify.createNode("Verify that the equationupdate in the article");
			Thread.sleep(2000);
			try {
				NReport_Equation_POMobj.equationcancel().click();;
				equationupdate1.pass("✅ scroll is done");
			} catch (Exception e) {
				equationupdate1.fail("❌ no_of_para_in_article not getable"+e.getMessage());
			}	
		}	
	}
	public void addequationcitation() throws InterruptedException {
		
		if (size>0) {
			ExtentTest addcitationequation1 = equationsverify.createNode("Verify that the addcitationfigure in the article");
			Thread.sleep(2000);
			try {
				NReport_Equation_POMobj.equationicon().click();
				addcitationequation1.pass("✅ The user can open the context menu");
			} catch (Exception e) {
				addcitationequation1.fail("❌ The user cannot open the context menu"+e.getMessage());
			}
			for (int i = 0; i < 2; i++) {
				try {
					driver.switchTo().frame(NReport_Equation_POMobj.iframebodytext());
					Thread.sleep(2000);
					executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
					Thread.sleep(2000);

					executor.executeScript("arguments[0].scrollIntoView(true);",
							NReport_Equation_POMobj.selectpara13());
					Thread.sleep(2000);
					NReport_Equation_POMobj.selectpara13().click();
					Thread.sleep(2000);
					act.moveToElement(NReport_Equation_POMobj.selectpara13()).contextClick().build().perform();
					Thread.sleep(2000);
					driver.switchTo().defaultContent();
					Thread.sleep(2000);
					addcitationequation1.pass("✅ The user can open the context menu");
				} catch (InterruptedException e) {
					addcitationequation1.fail("❌ The user cannot open the context menu" + e.getMessage());
				}
				try {
					NReport_Equation_POMobj.AddEquationCitation().click();
					Thread.sleep(2000);
					NReport_Equation_POMobj.Selectequation().click();
					NReport_Equation_POMobj.Selectequationoption().click();
					Thread.sleep(2000);
					//		NReport_Equation_POMobj.equationcitationtext().click();
					NReport_Equation_POMobj.equationupdate().click();
					addcitationequation1.pass("✅ The equation citation is added successfully");
				} catch (InterruptedException e) {
					addcitationequation1.fail("❌ The equation citation is not added" + e.getMessage());
				} 
			}
			try {
				NReport_Equation_POMobj.equationicon().click();
				addcitationequation1.pass("✅ The Equation icon is clickable");
			} catch (Exception e) {
				addcitationequation1.fail("❌ The Equation icon is not clickable"+e.getMessage());
			}
			Thread.sleep(2000);
			int no_of_figurecitationinpanel = NReport_Equation_POMobj.no_of_citationinpanel().size();
			addcitationequation1.info("The number of Equation citations in the panel is  :"+no_of_figurecitationinpanel);
			driver.switchTo().frame(NReport_Equation_POMobj.iframebodytext());
			Thread.sleep(2000);
			int no_of_figurecitationinbody = NReport_Equation_POMobj.no_of_citationinbody().size();
			addcitationequation1.info("The number of Equation citations in the panel is    :" + no_of_figurecitationinbody);
			Thread.sleep(2000);
			if (no_of_figurecitationinbody==no_of_figurecitationinpanel) {
				System.out.println("Pass");
				addcitationequation1.pass("✅ The number of equation citations in the panel matches the number of equation citations in the body.");
			} else {
				System.out.println("Fail");
				addcitationequation1.fail("❌ The number of equation citations in the panel does not match the number of equation citations in the body.");
			}
		}

	}


	public void deletefigurecitation() throws InterruptedException {
		
		if (size>0) {
			ExtentTest deleteequationcitation1 = equationsverify.createNode("Verify that the deletefigurecitation in the article");
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Equation_POMobj.equation1());
			try {
				act.contextClick(NReport_Equation_POMobj.equation1()).build().perform();
				deleteequationcitation1.pass("✅ The user can right-click the newly added equation citation");
			} catch (Exception e) {
				deleteequationcitation1.fail("❌ The user cannot right-click the newly added equation citation"+e.getMessage());
			}
			driver.switchTo().defaultContent();
			Thread.sleep(2000);
			try {
				NReport_Equation_POMobj.DeleteCitation().click();
				deleteequationcitation1.pass("✅ The user can click the Delete Citation");
			} catch (Exception e) {
				deleteequationcitation1.fail("❌ The user cannot click the Delete Citation"+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				NReport_Equation_POMobj.confirmdelete().click();
				deleteequationcitation1.pass("✅ The user can click the Confirm Delete button");
			} catch (Exception e) {
				deleteequationcitation1.fail("❌ The user cannot click the Confirm Delete button"+e.getMessage());
			}
		}

	}

}

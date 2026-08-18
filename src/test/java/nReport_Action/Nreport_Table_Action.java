package nReport_Action;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.Nreport_Table_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;

public class Nreport_Table_Action extends NReport_Runner{

	Nreport_Table_POM Nreport_Table_POMobj = new Nreport_Table_POM();
	
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	ExtentTest Tableverify = extent.createTest("Verify the Table functionality in the article");
	public int no_of_Tableinpanel;
	public int no_of_Tableinbody;
	public int no_of_Tablecitationinpanel;
	public int no_of_Tablecitationinbody;
	public int no_of_Tablecitationafter;
	public int no_of_tablepanel;
	//	ExtentTest No_of_Table;
	//	ExtentTest highlight_Table;
	//	ExtentTest citationinpanel;
	//	ExtentTest citaionsclick;
	//	ExtentTest addcitationTable;
	//	ExtentTest deleteTablecitation;
	int size;
 
	public void No_of_Table() throws InterruptedException, IOException {
 
		ExtentTest No_of_Table1 = Tableverify.createNode("Verify the number of tables included in the article");
		Thread.sleep(3000);
		driver.switchTo().frame(Nreport_Table_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		size = Nreport_Table_POMobj.no_of_tablebody().size();
		No_of_Table1.info("No.of.Table  :"+size);
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		try {
			Nreport_Table_POMobj.Tableleftpanel().click();
			No_of_Table1.pass("✅ The table icon is clickable");
		} catch (Exception e) {
			No_of_Table1.fail("❌ The table icon is not clickable");
			No_of_Table1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}
	public void highlight_Table() throws InterruptedException, IOException {
		ExtentTest highlight_Table1 = Tableverify.createNode("Verify that the table within the article is properly highlighted");
		if (size>0) {
			no_of_tablepanel = Nreport_Table_POMobj.no_of_tablepanel().size();
			Thread.sleep(2000);
			System.out.println("No.of.Table in panel  :"+no_of_tablepanel);
			
			 for (MutipleTableList = 1; MutipleTableList < size+1; MutipleTableList++) {
					List<WebElement> listtableinpanel = Nreport_Table_POMobj.TableList01();
					for (WebElement listoftable : listtableinpanel) {
						listoftable.click();
						highlight_Table1.pass("Table is clikable  :"+MutipleTableList);
						Thread.sleep(2000);	
		              }
			 }
		}
		else {
			Thread.sleep(2000);
			try {
				Nreport_Table_POMobj.Tableleftpanel().click();
				highlight_Table1.pass("✅ Table icon is clickable");
			} catch (Exception e) {
				highlight_Table1.fail("❌ Table icon is not clickable"+e.getMessage());
				highlight_Table1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
			highlight_Table1.info("In this article no Table are there");
			System.out.println("In this article no Equation are there");
		}
 }
	
	public void citationqual_Table() throws InterruptedException {
		if (size>0) {
			ExtentTest citationinpanel1 = Tableverify.createNode("Verify the total number of citations included in the article");
			driver.switchTo().frame(Nreport_Table_POMobj.iframebodytext());
			Thread.sleep(2000);
			int no_of_tablecitationinbody = Nreport_Table_POMobj.no_of_tablecitationinbody().size();
			citationinpanel1.info("No_of_Tablecitationinbody   :" + no_of_tablecitationinbody);
			driver.switchTo().defaultContent();
			Thread.sleep(2000);
			int no_of_tablecitationinpanel = Nreport_Table_POMobj.no_of_tablecitationinpanel().size();
			citationinpanel1.info("No_of_Tablecitationinpanel   :" + no_of_tablecitationinpanel);
			Thread.sleep(2000);
			if (no_of_tablecitationinbody==no_of_tablecitationinpanel) {
				System.out.println("Pass");
				citationinpanel1.pass("The number of table citations in the panel matches the number of table citations in the body");
			} else {
				System.out.println("Fail");
				citationinpanel1.fail("The number of table citations in the panel does not match the number of table citations in the body");
			}
		}
 
	}
	public void citaionsclick_Table() throws InterruptedException {
		if (size>0) {
			ExtentTest citaionsclick1 = Tableverify.createNode("Verify that citations within the article are clickable");
			for (table = 1; table < size+1; table++) {
				for (tablecitations = 1; tablecitations < 5; tablecitations++) {
					if (!Nreport_Table_POMobj.eachTablecitation().isEmpty() && Nreport_Table_POMobj.eachTablecitation().get(0).isDisplayed()) {
						Thread.sleep(2000);	
						Nreport_Table_POMobj.eachTablecitation().get(0).click();
						citaionsclick1.pass("Citation clicked in Table No: " + table + ", Citation No: " + tablecitations);
 
					}      
 
				}
			}
		}
 
	}
 
	//	public void equationupdate_Table() throws InterruptedException {
	//		Thread.sleep(2000);
	//		Nreport_Table_POMobj.equationupdate().click();	
	//	}
 
 
	public void addcitation_Table() throws InterruptedException {
		if (size>0) {
			ExtentTest addcitationTable1 = Tableverify.createNode("Verify that the table citation has been added to the article");
			Thread.sleep(2000);
			Nreport_Table_POMobj.Tableleftpanel().click();
			driver.switchTo().frame(Nreport_Table_POMobj.iframebodytext());
			Thread.sleep(2000);
//			executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
			Thread.sleep(2000);
			try {
				executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_Table_POMobj.selectpara13());
				addcitationTable1.pass("✅ scroll is done");
			} catch (Exception e) {
				addcitationTable1.fail("❌ scroll is not done"+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				Nreport_Table_POMobj.selectpara13().click();
				Nreport_Table_POMobj.selectpara13().sendKeys(Keys.HOME);
				addcitationTable1.pass("✅ The paragraph is clickable and responds appropriately when clicked.");
			} catch (Exception e) {
				addcitationTable1.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				String script = "var evt = new MouseEvent('contextmenu', {"
			              + "bubbles: true,"
			              + "cancelable: true,"
			              + "view: window"
			              + "});"
			              + "arguments[0].dispatchEvent(evt);";
				executor.executeScript(script, Nreport_Table_POMobj.selectpara13());
				addcitationTable1.pass("✅ The user can right-click the paragraph.");
			} catch (Exception e) {
				addcitationTable1.fail("❌ The user cannot right-click the paragraph."+e.getMessage());
			}
			driver.switchTo().defaultContent();
			Thread.sleep(2000);
			try {
				Nreport_Table_POMobj.TableCitation().click();
				addcitationTable1.pass("✅ The TableCitation icon is clickable.");
			} catch (Exception e) {
				addcitationTable1.fail("❌ The TableCitation icon is not clickable."+e.getMessage());
			}
			try {
				Thread.sleep(3000);
				Nreport_Table_POMobj.SelectTabledropdown().click();
				addcitationTable1.pass("✅ The SelectReference dropdown is accessible.");
			} catch (Exception e) {
				addcitationTable1.fail("❌ The SelectReference dropdown is not accessible."+e.getMessage());
			}
			try {
				Nreport_Table_POMobj.optionselectTable().click();
				addcitationTable1.pass("✅ The options in the SelectReference dropdown are accessible.");
			} catch (Exception e) {
				addcitationTable1.fail("❌ The options in the SelectReference dropdown are not accessible."+e.getMessage());
			}
			
			Thread.sleep(2000);
			try {
				Nreport_Table_POMobj.TableUpdateCitation().click();
				addcitationTable1.pass("✅ The Table Update button is clickable.");
			} catch (Exception e) {
				addcitationTable1.fail("❌ The Table Update button is not clickable."+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				Nreport_Table_POMobj.Tableleftpanel().click();
				addcitationTable1.pass("✅ The Table Left Panel icon is clickable.");
			} catch (Exception e) {
				addcitationTable1.fail("❌ The Table Left Panel icon is not clickable."+e.getMessage());
			}
			Thread.sleep(2000);
			int no_of_tablecitationinpanel = Nreport_Table_POMobj.no_of_tablecitationinpanel().size();
			addcitationTable1.info("No_of_Tablecitationinpanel  :"+no_of_tablecitationinpanel);
			driver.switchTo().frame(Nreport_Table_POMobj.iframebodytext());
			Thread.sleep(2000);
			int no_of_tablecitationinbody = Nreport_Table_POMobj.no_of_tablecitationinbody().size();
			addcitationTable1.info("No_of_Tablecitationinbody    :" + no_of_tablecitationinbody);
			Thread.sleep(2000);
			if (no_of_Tablecitationinbody==no_of_Tablecitationinpanel) {
				System.out.println("Pass");
				addcitationTable1.pass("✅ The number of table citations in the panel matches the number of table citations in the body.");
			} else {
				System.out.println("Fail");
				addcitationTable1.fail("❌ The number of table citations in the panel does not match the number of table citations in the body.");
			}
		}
 
	}
 
 
	public void deleteTablecitation() throws InterruptedException {
		if (size>0) {
			ExtentTest deleteTablecitation1 = Tableverify.createNode("Verify that the table citation has been deleted from the article");
			executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_Table_POMobj.Tablecitation1());
			try {
				act.contextClick(Nreport_Table_POMobj.Tablecitation1()).build().perform();
				deleteTablecitation1.pass("✅ The user can click the newly added Table citation.");
			} catch (Exception e) {
				deleteTablecitation1.fail("❌ The user cannot click the newly added Table citation."+e.getMessage());
			}
			driver.switchTo().defaultContent();
			Thread.sleep(2000);
			try {
				Nreport_Table_POMobj.DeleteCitation().click();
				deleteTablecitation1.pass("✅ The user can click the Delete Citation button.");
			} catch (Exception e) {
				deleteTablecitation1.fail("❌ The user cannot click the Delete Citation button."+e.getMessage());
			}
			Thread.sleep(2000);
			try {
				Nreport_Table_POMobj.confirmdelete().click();
				deleteTablecitation1.pass("✅ The user can click the Confirm Delete button.");
			} catch (Exception e) {
				deleteTablecitation1.fail("❌ The user cannot click the Confirm Delete button."+e.getMessage());
			}
		}
 
	}

}

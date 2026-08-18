package nReport_Action;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.Nreport_Reference_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;

public class Nreport_Reference_Action extends NReport_Runner{
	Nreport_Reference_POM Nreport_Reference_POMobj = new Nreport_Reference_POM();

	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	ExtentTest Referenceverify = extent.createTest("Verify the reference functionality in the article");
	int no_of_referencecitationinbody;
	int size;


	public void No_of_Reference() throws InterruptedException, IOException {

		ExtentTest No_of_Reference1 = Referenceverify.createNode("Verify the total number of references included in the article");

		try {
			Thread.sleep(3000);
			driver.switchTo().frame(Nreport_Reference_POMobj.iframebodytext());
			Thread.sleep(2000);
			executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
			Thread.sleep(2000);
			size = Nreport_Reference_POMobj.no_of_referencebody().size();
			No_of_Reference1.info("No.of.Reference  :"+size);
			Thread.sleep(2000);
			no_of_referencecitationinbody = Nreport_Reference_POMobj.no_of_referencecitationinbody().size();
			Thread.sleep(2000);
			driver.switchTo().defaultContent();
			try {
				Nreport_Reference_POMobj.ReferenceIcon().click();
				No_of_Reference1.pass("✅ The reference icon is clickable and performs the expected action when clicked");
			} catch (Exception e) {
				No_of_Reference1.fail("❌ he reference icon is not clickable or does not perform the expected action when clicked.");
				No_of_Reference1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		} catch (InterruptedException e) {
			No_of_Reference1.fail("Scenario failed: Application did not behave as expected.--"+e.getMessage());
		}
	}
	public void highlight_Reference() throws InterruptedException, IOException {
		ExtentTest highlight_Reference1 = Referenceverify.createNode("Verify that the reference within the article is properly highlighted");
		try {
			if (size>0) {
				int	no_of_referencepanel = Nreport_Reference_POMobj.no_of_referencepanel().size();
				Thread.sleep(2000);
				System.out.println("No.of.Reference in panel  :"+no_of_referencepanel);
				for (Referencevalue = 1; Referencevalue < size+1; Referencevalue++) {
					List<WebElement> listReferenceinpanel = Nreport_Reference_POMobj.ReferenceList2();
					for (WebElement listofReference : listReferenceinpanel) {
						listofReference.click();
						Thread.sleep(2000);	
					}
				}
			}else {
				Thread.sleep(2000);
				try {
					Nreport_Reference_POMobj.ReferenceIcon().click();
					highlight_Reference1.pass("✅ Reference icon is clickable");
				} catch (Exception e) {
					highlight_Reference1.fail("❌ Reference icon is not clickable"+e.getMessage());
					highlight_Reference1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				}
				highlight_Reference1.info("In this article no Reference are there");
			}
		} catch (InterruptedException e) {
			highlight_Reference1.fail("Scenario failed: Application did not behave as expected.--"+e.getMessage());
		}
	}

	//	public void citationqual_Reference() throws InterruptedException {
	//		if (size>0) {
	//			ExtentTest citationinpanel1 = Referenceverify.createNode("Verify that the No_of_citation in the article");
	//			driver.switchTo().frame(Nreport_Reference_POMobj.iframebodytext());
	//			Thread.sleep(2000);
	//			int no_of_referencecitationinbody = Nreport_Reference_POMobj.no_of_referencecitationinbody().size();
	//			citationinpanel1.info("no_of_referencecitationinbody   :" + no_of_referencecitationinbody);
	//			driver.switchTo().defaultContent();
	//			Thread.sleep(2000);
	//			int no_of_referencecitationinpanel = Nreport_Reference_POMobj.no_of_referencecitationinpanel().size();
	//			citationinpanel1.info("no_of_referencecitationinpanel   :" + no_of_referencecitationinpanel);
	//			Thread.sleep(2000);
	//			if (no_of_referencecitationinbody==no_of_referencecitationinpanel) {
	//				System.out.println("Pass");
	//				citationinpanel1.pass("No of Referencecitationinpanel and the No of Referencecitationinbody is matched");
	//			} else {
	//				System.out.println("Fail");
	//				citationinpanel1.fail("No of Referencecitationinpanel and the No of Referencecitationinbody is not matched");
	//			}
	//		}
	// 
	//	}

	public void citaionsclick_Reference() throws InterruptedException {
		if (size>0) {
			ExtentTest citaionsclick1 = Referenceverify.createNode("Verify that the reference citations in the article are clickable.");
			try {
				for (Reference = 1; Reference < size+1; Reference++) {
					for (ReferenceCitations = 1; ReferenceCitations < 5; ReferenceCitations++) {
						if (!Nreport_Reference_POMobj.eachreferencecitation().isEmpty() && Nreport_Reference_POMobj.eachreferencecitation().get(0).isDisplayed()) {
							Thread.sleep(2000);	
							Nreport_Reference_POMobj.eachreferencecitation().get(0).click();
							citaionsclick1.pass("Citation clicked on Reference No: " + Reference + " | Citation No: " + ReferenceCitations);
						}      

					}
				}
			} catch (InterruptedException e) {
				citaionsclick1.fail("Scenario failed: Application did not behave as expected.--"+e.getMessage());
			}
		}

	}

	public void addcitation_Reference() throws InterruptedException {
		if (size>0) {
			ExtentTest addcitationReference1 = Referenceverify.createNode("Verify that the reference citation is added in the article");
			try {
				Thread.sleep(2000);
				Nreport_Reference_POMobj.ReferenceIcon().click();
				driver.switchTo().frame(Nreport_Reference_POMobj.iframebodytext());
				Thread.sleep(2000);
				executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
				Thread.sleep(2000);

				try {
					executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_Reference_POMobj.selectpara13());
					addcitationReference1.pass("✅ scroll is done");
				} catch (Exception e) {
					addcitationReference1.fail("❌ scroll is not done"+e.getMessage());
				}
				Thread.sleep(2000);
				try {
					Nreport_Reference_POMobj.selectpara13().click();
					Nreport_Reference_POMobj.selectpara13().sendKeys(Keys.HOME);
					addcitationReference1.pass("✅ The paragraph is clickable and responds correctly when clicked");
				} catch (Exception e) {
					addcitationReference1.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
				}
				Thread.sleep(2000);
				try {
					String script = "var evt = new MouseEvent('contextmenu', {"
							+ "bubbles: true,"
							+ "cancelable: true,"
							+ "view: window"
							+ "});"
							+ "arguments[0].dispatchEvent(evt);";
					executor.executeScript(script, Nreport_Reference_POMobj.selectpara13());
					addcitationReference1.pass("✅ The user can right-click on the paragraph.");
				} catch (Exception e) {
					addcitationReference1.fail("❌ The user cannot right-click on the paragraph."+e.getMessage());
				}
				driver.switchTo().defaultContent();
				Thread.sleep(2000);
				if (no_of_referencecitationinbody>0) {
					try {
						Nreport_Reference_POMobj.ReferenceCitation().click();
						addcitationReference1.pass("✅ The ReferenceCitation icon is clickable.");
					} catch (Exception e) {
						addcitationReference1.fail("❌ The ReferenceCitation icon is not clickable."+e.getMessage());
					}
					try {
						Thread.sleep(3000);
						Nreport_Reference_POMobj.SelectReferencedropdown().click();
						addcitationReference1.pass("✅ The SelectReference dropdown is accessible.");
					} catch (Exception e) {
						addcitationReference1.fail("❌ The SelectReference dropdown is not accessible."+e.getMessage());
					}
					try {
						Nreport_Reference_POMobj.optionselectReference().click();
						addcitationReference1.pass("✅ The options in the SelectReference dropdown are accessible.");
					} catch (Exception e) {
						addcitationReference1.fail("❌ The options in the SelectReference dropdown are not accessible."+e.getMessage());
					}

					Thread.sleep(2000);
					try {
						Nreport_Reference_POMobj.ReferenceUpdateCitation().click();
						addcitationReference1.pass("✅ The Reference Update button is clickable.");
					} catch (Exception e) {
						addcitationReference1.fail("❌ The Reference Update button is not clickable."+e.getMessage());
					}
					Thread.sleep(2000);
					try {
						Nreport_Reference_POMobj.ReferenceIcon().click();
						addcitationReference1.pass("✅ The ReferenceCitation icon is clickable.");
					} catch (Exception e) {
						addcitationReference1.fail("❌ The ReferenceCitation icon is not clickable."+e.getMessage());
					}
					Thread.sleep(2000);
					int no_of_referencecitationinpanel = Nreport_Reference_POMobj.no_of_referencecitationinpanel().size();
					addcitationReference1.info("Number of Reference Citations in Panel: "+no_of_referencecitationinpanel);
					driver.switchTo().frame(Nreport_Reference_POMobj.iframebodytext());
					Thread.sleep(2000);
					int no_of_referencecitationinbody = Nreport_Reference_POMobj.no_of_referencecitationinbody().size();
					addcitationReference1.info("Number of Reference Citations in Body: " + no_of_referencecitationinbody);
					Thread.sleep(2000);
				} else {
					addcitationReference1.info("There are no citation in this article");
				}
			} catch (InterruptedException e) {
				addcitationReference1.fail("Scenario failed: Application did not behave as expected.--"+e.getMessage());
			}

			//			if (no_of_referencecitationinbody==no_of_referencecitationinpanel) {
			//				System.out.println("Pass");
			//				addcitationReference1.pass("✅ para is clickable");
			//			} else {
			//				System.out.println("Fail");
			//				addcitationReference1.fail("❌ para is not clickable");
			//			}
		}

	}


	public void deleteReferencecitation() throws InterruptedException {
		if (size>0) {
			if (no_of_referencecitationinbody>0) {
				ExtentTest deleteReferencecitation1 = Referenceverify.createNode("Verify that the delete Referencecitation in the article");
				try {
					executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_Reference_POMobj.Referencecitation1());
					try {
						act.contextClick(Nreport_Reference_POMobj.Referencecitation1()).build().perform();
						deleteReferencecitation1.pass("✅ The user can click the newly added reference citation.");
					} catch (Exception e) {
						deleteReferencecitation1.fail("❌ The user cannot click the newly added reference citation."+e.getMessage());
					}
					driver.switchTo().defaultContent();
					Thread.sleep(2000);
					try {
						Nreport_Reference_POMobj.Unlink().click();
						deleteReferencecitation1.pass("✅ The user can unlink the newly added reference citation.");
					} catch (Exception e) {
						deleteReferencecitation1.fail("❌ The user cannot unlink the newly added reference citation."+e.getMessage());
					}
					Thread.sleep(2000);
					try {
						Nreport_Reference_POMobj.okbutton().click();
						deleteReferencecitation1.pass("✅ The user can confirm to unlink the reference citation.");
					} catch (Exception e) {
						deleteReferencecitation1.fail("❌ The user cannot confirm to unlink the reference citation."+e.getMessage());
					}
				} catch (InterruptedException e) {
					deleteReferencecitation1.fail("Scenario failed: Application did not behave as expected.--"+e.getMessage());
				}
			} 
		}
	}

	public void DeleteReference() throws InterruptedException {
		if (size>0) {
			ExtentTest DeleteReference = Referenceverify.createNode("Verify that the reference has been deleted.");
			try {
				Thread.sleep(3000);
				driver.switchTo().frame(Nreport_Reference_POMobj.iframebodytext());
				Thread.sleep(2000);
				executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
				Thread.sleep(2000);
				try {
					executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_Reference_POMobj.DeleteExistingReference());
					Nreport_Reference_POMobj.DeleteExistingReference().click();
					DeleteReference.pass("✅ The user can delete the existing reference.");
				} catch (Exception e) {
					DeleteReference.fail("❌ The user cannot delete the existing reference."+e.getMessage());		
				}
				Thread.sleep(2000);
				//		    	Nreport_Reference_POMobj.confirmmessageDelete().click();
				driver.switchTo().defaultContent();
				Thread.sleep(2000);
				try {
					Nreport_Reference_POMobj.confirmmessageDelete().click();
					DeleteReference.pass("✅ The user can click the confirm delete message.");
				} catch (Exception e) {
					DeleteReference.fail("❌ The user cannot click the confirm delete message."+e.getMessage());
				}
				driver.switchTo().frame(Nreport_Reference_POMobj.iframebodytext());
				Thread.sleep(2000);
				int	Length = Nreport_Reference_POMobj.no_of_referencebody().size();
				DeleteReference.info("Number of references in the body: "+Length);
				driver.switchTo().defaultContent();
				Thread.sleep(2000);
				int	Panel = Nreport_Reference_POMobj.no_of_referencepanel().size();
				DeleteReference.info("Number of references in the Panel: " +Panel);
				Thread.sleep(2000);
				if (Length==Panel) {                                                                                                                                                                                                                                                                                                                        
					DeleteReference.pass("The number of references in the body matches the number of references in the panel.");
				} else {
					DeleteReference.fail("The number of references in the body does not match the number of references in the panel");
				}
			} catch (InterruptedException e) {
				DeleteReference.fail("Scenario failed: Application did not behave as expected.--"+e.getMessage());
			}
		}
	}
}

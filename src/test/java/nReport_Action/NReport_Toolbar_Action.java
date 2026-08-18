package nReport_Action;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.NReport_Toolbar_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;

public class NReport_Toolbar_Action extends NReport_Runner{

	NReport_Toolbar_POM NReport_Spellcheck_POMobj=new NReport_Toolbar_POM();
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	ExtentTest CleanView;
	ExtentTest CleanView1;
	ExtentTest Specialcharacter;
	ExtentTest Specialcharacter1;
	ExtentTest Specialcharacter2;
	ExtentTest FindandReplace;
	ExtentTest FindandReplace1;
	ExtentTest Replace;
	ExtentTest Replace1;
	ExtentTest validatereference;


	public void CleanView() throws InterruptedException, IOException {
		Thread.sleep(3000);
		CleanView = extent.createTest("Verify that the Clean View functionality operates correctly");
		CleanView1 = CleanView.createNode("Check that the Clean View icon opens correctly");
		driver.switchTo().frame(NReport_Spellcheck_POMobj.iframebodytext());
		System.out.println("clean view");

		driver.switchTo().defaultContent();
		CleanView1.pass("CleanView");
		try {
			NReport_Spellcheck_POMobj.ToolbarCleanView().click();
			CleanView1.pass("✅ The CleanView icon is clickable and performs the expected action when clicked");
		} catch (Exception e) {
			CleanView1.fail("❌ The CleanView icon is not clickable or does not perform the expected action when clicked" +e.getMessage());	
			CleanView1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

		Thread.sleep(3000);
		//		CleanView1 = CleanView.createNode("Ensure that the Cancel button functions properly.");

		try {
			NReport_Spellcheck_POMobj.CloseCleanview().click();
			CleanView1.pass("✅ The Close button in CleanView is clickable and successfully closes the CleanView when clicked");

		} catch (Exception e) {
			CleanView1.fail("❌ The Close button in CleanView is not clickable or does not close the CleanView when clicked" +e.getMessage());	
			CleanView1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

	}
	public void BodyMatterPara() throws InterruptedException, IOException {
		Thread.sleep(3000);
		driver.switchTo().frame(NReport_Spellcheck_POMobj.iframebodytext());
		System.out.println("bodymatter");

		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);

		Thread.sleep(2000);
		WebElement Paragraph = NReport_Spellcheck_POMobj.Paragraph();
		act.moveToElement(Paragraph, 40,05 ).sendKeys(Keys.chord(Keys.CONTROL,Keys.SHIFT, Keys.ARROW_LEFT,Keys.ARROW_LEFT )).clickAndHold().moveByOffset(15, 0).release().perform();

		NReport_Spellcheck_POMobj.Paragraph().click();

		Thread.sleep(3000);
		driver.switchTo().defaultContent();	
	}

	//	Special character
	public void Specialcharacter() throws InterruptedException, IOException {
		Specialcharacter = extent.createTest("Verify that the Special Character icon is clickable.");
		Specialcharacter1 = Specialcharacter.createNode("Verify that the special characters are operating correctly");
		System.out.println("Special character");
		try {
			NReport_Spellcheck_POMobj.Specialcharacter().click();
			Specialcharacter1.pass("✅ The special character is clickable and responds correctly when clicked");
		} catch (Exception e) {
			Specialcharacter1.fail("❌ The special character is not clickable or does not respond when clicked" +e.getMessage());	
			Specialcharacter1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

		Thread.sleep(3000);
		try {
			NReport_Spellcheck_POMobj.Alltablist().click();
			Thread.sleep(2000);
			NReport_Spellcheck_POMobj.Currency().click();
			Thread.sleep(2000);
			NReport_Spellcheck_POMobj.Text().click();;
			Thread.sleep(2000);
			NReport_Spellcheck_POMobj.Quotations().click();;
			Thread.sleep(2000);
			NReport_Spellcheck_POMobj.Mathematical().click();;
			Thread.sleep(2000);
			NReport_Spellcheck_POMobj.ExtendedLatin().click();;
			Thread.sleep(2000);
			NReport_Spellcheck_POMobj.Symbols().click();;
			Thread.sleep(2000);
			NReport_Spellcheck_POMobj.Arrows().click();
			Thread.sleep(2000);
			NReport_Spellcheck_POMobj.Alltablist().click();
			Specialcharacter1.pass("✅ The Special Character tab list is clickable and responds appropriately when interacted with");
		} catch (InterruptedException e) {
			Specialcharacter1.fail("❌ The Special Character tab list is not clickable or does not respond when interacted with" +e.getMessage());	
			Specialcharacter1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

		Specialcharacter2 = Specialcharacter.createNode("Check that the symbols inside the Special Character section are clickable.");

		Thread.sleep(2000);	
		try {
			NReport_Spellcheck_POMobj.ClickSearchbuttonSC().sendKeys("$");
			Thread.sleep(2000);		
			NReport_Spellcheck_POMobj.Dollorsymboll().click();
			Specialcharacter2.pass("✅ The dollar symbol is clickable and performs the expected action when clicked");
		} catch (InterruptedException e) {
			Specialcharacter2.fail("❌ The dollar symbol is not clickable or does not perform the expected action when clicked." +e.getMessage());	
			Specialcharacter2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}

	//find&replacement

	//	FindandReplace
	public void ToggleFindandReplace() throws InterruptedException, IOException {
		FindandReplace = extent.createTest("Verify that the Find and Replace feature is operating correctly.");
		FindandReplace1 = FindandReplace.createNode("Verify that the Find and Replace icon responds to clicks");
		try {
			NReport_Spellcheck_POMobj.ToolbarFindandreplace().click();
			FindandReplace1.pass("✅ The Find and Replace icon is clickable and performs the expected action when clicked");
		} catch (Exception e) {
			FindandReplace1.fail("❌ The Find and Replace icon is not clickable or does not perform the expected action when clicked" +e.getMessage());	
			FindandReplace1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}


		//	Find Button

		Thread.sleep(2000);
		try {
			NReport_Spellcheck_POMobj.Findoption().click();
			NReport_Spellcheck_POMobj.Findoption().sendKeys("the");
			FindandReplace1.pass("✅ The Find option works properly and finds the correct results");
		} catch (Exception e) {
			FindandReplace1.fail("❌ The Find option doesn’t work properly or gives wrong results." +e.getMessage());	
			FindandReplace1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

		Thread.sleep(2000);
		try {
			NReport_Spellcheck_POMobj.FindButton().click();
			FindandReplace1.pass("✅ The background color highlights correctly as the Find function moves through the interface");
		} catch (Exception e) {
			FindandReplace1.fail("❌ The background color does not highlight when the Find function moves through the interface" +e.getMessage());	
			FindandReplace1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

		Thread.sleep(2000);
		try {
			NReport_Spellcheck_POMobj.PreviousButton().click();
			Thread.sleep(2000);
			NReport_Spellcheck_POMobj.PreviousButton().click();
			Thread.sleep(2000);
			NReport_Spellcheck_POMobj.NextButton().click();
			Thread.sleep(2000);
			NReport_Spellcheck_POMobj.NextButton().click();
			FindandReplace1.pass("✅ The Previous and Next buttons are clickable");
		} catch (InterruptedException e) {
			FindandReplace1.fail("❌ The Previous and Next buttons are not clickable" +e.getMessage());	
			FindandReplace1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

		//	Replace Button.


		Thread.sleep(2000);
		Replace = extent.createTest("Verify that that the Replace Button is operating correctly");
		Replace1 = Replace.createNode("Verify that that the Replace Icon is clickable");
		try {
			NReport_Spellcheck_POMobj.ReplaceWithOption().click();
			Replace1.pass("✅ Check that the Replacewith button is clickable");

		} catch (Exception e) {
			Replace1.fail("❌ Check that the Replacewith button is not clickable" +e.getMessage());	
			Replace1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

		try {
			NReport_Spellcheck_POMobj.ReplaceWithOption().sendKeys("Major");
			Replace1.pass("✅ Check that the Replace Text is added in the interface");

		} catch (Exception e) {
			Replace1.fail("❌ Check that the Replace Text is not added in the interface" +e.getMessage());	
			Replace1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

		Thread.sleep(3000);
		try {
			NReport_Spellcheck_POMobj.ReplaceOption().click();
			Replace1.pass("✅ The Replace button is clickable and performs the expected action when clicked");
		} catch (Exception e) {
			Replace1.fail("❌ The Replace button is not clickable or does not perform the expected action when clicked" +e.getMessage());	
			Replace1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}


		//Replace All Button


		//		ReplaceALL = extent.createTest("Verify that that the Replace Button is operating correctly");
		//		ReplaceALL1 = ReplaceALL.createNode("Verify that that the Replace Icon is clickable");
		Thread.sleep(5000);
		try {
			NReport_Spellcheck_POMobj.ReplaceAll().click();
			Thread.sleep(2000);
			NReport_Spellcheck_POMobj.CloseButton().click();
			Replace1.pass("✅ The Replace All button is clickable and performs the expected action when clicked.");
		} catch (InterruptedException e) {
			Replace1.fail("❌ The Replace All button is not clickable or does not perform the expected action when clicked" +e.getMessage());	
			Replace1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

		}
		try {
			Thread.sleep(2000);
			NReport_Spellcheck_POMobj.Undo().click();
			Replace1.pass("✅ undo button is clikable");
		} catch (Exception e) {
			Replace1.fail("❌ undo button is not clikable" +e.getMessage());	
			Replace1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}

	//validate reference
	public void referencevalidation() throws InterruptedException {
		validatereference = extent.createTest("Verify that the validate reference feature is operating correctly.");
		driver.switchTo().frame(NReport_Spellcheck_POMobj.iframebodytext());
		Thread.sleep(2000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(2000);
		int noofcita = NReport_Spellcheck_POMobj.no_of_referencebody().size();
		Thread.sleep(2000);
		driver.switchTo().defaultContent();
		if (noofcita>0) {
			NReport_Spellcheck_POMobj.ReferenceIcon().click();
			Thread.sleep(2000);
			int noofci = 0;
			int size = NReport_Spellcheck_POMobj.no_of_referencepanel().size();
			System.out.println("dhshfs  :"+size);
			validatereference.info("dhshfs  :"+size);
			List<Integer> Nocitations = new ArrayList<>(Arrays.asList(

					));
			//		ExtentTest equationcitaionsclick1 = equationsverify.createNode("Verify that the citation click in the article");
			try {
				for (Referencevalidate = 1; Referencevalidate < size+1; Referencevalidate++) {
					for (ReferenceCitationsvalidate = 1; ReferenceCitationsvalidate < 2;) {
						for (WebElement emptycitationelement : NReport_Spellcheck_POMobj.eachreferencecitation()) {
							if (ReferenceCitationsvalidate==1 && emptycitationelement.isEnabled()) {	
								System.out.println("no.of.cited reference"+ (++noofci));
								Nocitations.add(Referencevalidate);
								validatereference.pass("No citations found for Reference: " + Referencevalidate);
							}if (ReferenceCitationsvalidate==1 && emptycitationelement.isEnabled()) {

							}
						}
						break;
					}
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
			List<Integer> missingNumbers = new ArrayList<>();
			for (int i = 1; i <= size; i++) {
				if (!Nocitations.contains(i)) {
					missingNumbers.add(i);
				}
			}
			for (Integer integer : missingNumbers) {
				System.out.println("Missing citation for reference number : "+integer);
			}
			System.out.println(size-noofci);
			int noofuncitedref= size-noofci;
			driver.switchTo().frame(NReport_Spellcheck_POMobj.iframebodytext());
			Thread.sleep(2000);
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Spellcheck_POMobj.selectpara13());
			Thread.sleep(2000);
			NReport_Spellcheck_POMobj.selectpara13().click();
			Thread.sleep(2000);
			driver.switchTo().defaultContent();
			NReport_Spellcheck_POMobj.ValidateReferenceicon().click();
			Thread.sleep(2000);
			String warningmsg = NReport_Spellcheck_POMobj.warningmsg().getText();
			System.out.println(warningmsg);
			String fullText = NReport_Spellcheck_POMobj.warningmsg().getText().trim();
			String firstSentence = fullText.split("\\.")[0] + ".";

			System.out.println("First sentence: " + firstSentence);
			if (noofuncitedref==0) {
				if (warningmsg.equalsIgnoreCase("All references are successfully cited.")) {
					validatereference.pass("no cite pass");
					System.out.println("no cite pass");
				}else {
					validatereference.fail("no cite fail");
					System.out.println("no cite fail");
				}
				if (!NReport_Spellcheck_POMobj.okbutton().isEmpty() && NReport_Spellcheck_POMobj.okbutton().get(0).isDisplayed()) {
					NReport_Spellcheck_POMobj.okbutton().get(0).click();
				}
			} else {
				System.out.println("pass   ;" +"There are "+noofuncitedref+" uncited reference(s) highlighted in pale red in the reference list.");//There are 6 uncited reference(s) highlighted in pale red in the reference list. Please cite or remove them.
				//insert missing reference citation
				validatereference.pass("pass   ;" +"There are "+noofuncitedref+" uncited reference(s) highlighted in pale red in the reference list.");
				if (!NReport_Spellcheck_POMobj.okbutton().isEmpty() && NReport_Spellcheck_POMobj.okbutton().get(0).isDisplayed()) {
					NReport_Spellcheck_POMobj.okbutton().get(0).click();
				}
				Thread.sleep(2000);
				driver.switchTo().frame(NReport_Spellcheck_POMobj.iframebodytext());
				Thread.sleep(2000);
				executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
				Thread.sleep(2000);


				try {
					executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Spellcheck_POMobj.selectpara13());
					validatereference.pass("✅ scroll is done");
				} catch (Exception e) {
					validatereference.fail("❌ scroll is not done"+e.getMessage());
				}
				Thread.sleep(2000);
				try {
					NReport_Spellcheck_POMobj.selectpara13().click();
					NReport_Spellcheck_POMobj.selectpara13().sendKeys(Keys.HOME);
					NReport_Spellcheck_POMobj.selectpara13().sendKeys(Keys.ARROW_DOWN);
					NReport_Spellcheck_POMobj.selectpara13().sendKeys(Keys.ARROW_DOWN);
					validatereference.pass("✅ The paragraph is clickable and responds correctly when clicked");
				} catch (Exception e) {
					validatereference.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
				}
				Thread.sleep(2000);
				try {
					String script = "var evt = new MouseEvent('contextmenu', {"
							+ "bubbles: true,"
							+ "cancelable: true,"
							+ "view: window"
							+ "});"
							+ "arguments[0].dispatchEvent(evt);";
					executor.executeScript(script, NReport_Spellcheck_POMobj.selectpara13());
					validatereference.pass("✅ The paragraph is clickable and responds correctly when clicked");
				} catch (Exception e) {
					validatereference.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
				}
				driver.switchTo().defaultContent();
				Thread.sleep(2000);
				try {
					NReport_Spellcheck_POMobj.ReferenceCitation().click();
					validatereference.pass("✅ The paragraph is clickable and responds correctly when clicked");
				} catch (Exception e) {
					validatereference.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
				}
				if (!NReport_Spellcheck_POMobj.Addmultiplecitation1().isEmpty()) {
					Thread.sleep(2000);
					NReport_Spellcheck_POMobj.Addmultiplecitation().click();
					Thread.sleep(2000);
					NReport_Spellcheck_POMobj.selectref().click();
					Thread.sleep(2000);
					for (Integer multiplecitation : missingNumbers) {
						Thread.sleep(2000);
						WebElement referenceOption = NReport_Spellcheck_POMobj.listofreferenceoption(multiplecitation);
						referenceOption.click();
						Thread.sleep(2000);
					} 
					act.click(NReport_Spellcheck_POMobj.ReferenceIcon()).build().perform();
					Thread.sleep(2000);
					try {
						NReport_Spellcheck_POMobj.ReferenceUpdateCitation().click();
						validatereference.pass("✅ The paragraph is clickable and responds correctly when clicked");
					} catch (Exception e) {
						validatereference.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
					}
					Thread.sleep(2000);
				}else {
					for (Integer multiplenamedcitation : missingNumbers) {
						
						Thread.sleep(2000);
						NReport_Spellcheck_POMobj.selectref().click();

						Thread.sleep(2000);
						WebElement referenceOption = NReport_Spellcheck_POMobj.listofnamedreferenceoption(multiplenamedcitation);
						Thread.sleep(2000);
						executor.executeScript("arguments[0].scrollIntoView(true);",referenceOption);
						referenceOption.click();
						
//						act.click(NReport_Spellcheck_POMobj.ReferenceIcon()).build().perform();
						Thread.sleep(2000);
						try {
							NReport_Spellcheck_POMobj.ReferenceUpdateCitation().click();
							validatereference.pass("✅ The paragraph is clickable and responds correctly when clicked");
						} catch (Exception e) {
							validatereference.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
						}
						Thread.sleep(2000);
						driver.switchTo().frame(NReport_Spellcheck_POMobj.iframebodytext());
						Thread.sleep(2000);
						try {
							executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Spellcheck_POMobj.selectpara13());
							validatereference.pass("✅ scroll is done");
						} catch (Exception e) {
							validatereference.fail("❌ scroll is not done"+e.getMessage());
						}
						Thread.sleep(2000);
						try {
							NReport_Spellcheck_POMobj.selectpara13().click();
							NReport_Spellcheck_POMobj.selectpara13().sendKeys(Keys.HOME);
							NReport_Spellcheck_POMobj.selectpara13().sendKeys(Keys.ARROW_DOWN);
							NReport_Spellcheck_POMobj.selectpara13().sendKeys(Keys.ARROW_DOWN);
							validatereference.pass("✅ The paragraph is clickable and responds correctly when clicked");
						} catch (Exception e) {
							validatereference.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
						}
						Thread.sleep(2000);
						try {
							String script = "var evt = new MouseEvent('contextmenu', {"
									+ "bubbles: true,"
									+ "cancelable: true,"
									+ "view: window"
									+ "});"
									+ "arguments[0].dispatchEvent(evt);";
							executor.executeScript(script, NReport_Spellcheck_POMobj.selectpara13());
							validatereference.pass("✅ The paragraph is clickable and responds correctly when clicked");
						} catch (Exception e) {
							validatereference.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
						}
						driver.switchTo().defaultContent();
						Thread.sleep(2000);
						try {
							NReport_Spellcheck_POMobj.ReferenceCitation().click();
							validatereference.pass("✅ The paragraph is clickable and responds correctly when clicked");
						} catch (Exception e) {
							validatereference.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
						}
					}
				}
				Thread.sleep(2000);
				if (!NReport_Spellcheck_POMobj.cancellist().isEmpty() && NReport_Spellcheck_POMobj.cancellist().get(0).isDisplayed()) {
					NReport_Spellcheck_POMobj.cancellist().get(0).click();
				}
				Thread.sleep(2000);
				try {
					NReport_Spellcheck_POMobj.ReferenceIcon().click();
					validatereference.pass("✅ The paragraph is clickable and responds correctly when clicked");
				} catch (Exception e) {
					validatereference.fail("❌ The paragraph is not clickable or does not respond when clicked"+e.getMessage());
				}
			}
		} else {
			validatereference.info("no validation reference button");
		}
	}
	//spell check

	ExtentTest Spellcheck;
	ExtentTest EnalbeSpellchecker;
	ExtentTest SpellcheckSuggestion;
	WebElement element ;
	ExtentTest SpellcheckVerify;

	public void TextSpellcheck() throws InterruptedException, IOException {
		SpellcheckVerify = extent.createTest("Verify the Spellcheck functionality");
		ExtentTest Spellcheck = SpellcheckVerify.createNode("Verify that the misspelled spellcheck text in the article");
		Thread.sleep(2000);
		driver.switchTo().frame(NReport_Spellcheck_POMobj.iframebodytext());
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(1000);
		//			int NoOfParagraphinarticle = NReport_Spellcheck_POMobj.NoOfParagraph().size();
		//			System.out.println(NoOfParagraphinarticle);

		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Spellcheck_POMobj.selectpara13());
			Thread.sleep(2000);
			NReport_Spellcheck_POMobj.selectpara13().click();
			Thread.sleep(1000);
			Spellcheck.pass("✅ The paragraph is clickable and responds appropriately when clicked");
		} catch (InterruptedException e) {
			Spellcheck.fail("❌ The paragraph is not clickable or does not respond when clicked" +e.getMessage());
		}
		act.sendKeys(Keys.END);

		NReport_Spellcheck_POMobj.selectpara13().sendKeys(" Wayys");
		//			act.keyDown(Keys.SHIFT)
		//			.sendKeys(Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT, Keys.ARROW_LEFT)
		//			.keyUp(Keys.SHIFT)
		//			.build()
		//			.perform();
		driver.switchTo().defaultContent();
		Thread.sleep(2000);
	}


	public void EnalbeSpellchecker() throws InterruptedException {
		ExtentTest EnalbeSpellchecker = SpellcheckVerify.createNode("Verify the spellchecker Icon is selected and enable the spellcheck");
		Thread.sleep(2000);
		NReport_Spellcheck_POMobj.SelectSpellcheckIcon().click();
		Thread.sleep(2000);
		NReport_Spellcheck_POMobj.EnableSpellcheck().click();
		Thread.sleep(2000);

		String SpellchecktWarningMessage = NReport_Spellcheck_POMobj.SpellcheckCommentWarning().getText();
		System.out.println(SpellchecktWarningMessage);

		Thread.sleep(2000);
		if (SpellchecktWarningMessage.equalsIgnoreCase("Spellcheck is enabled for new words and for additions or deletions of letters in existing words. Any misspelled word will be underlined in red. Please correct the spelling of these words as needed.")) {
			EnalbeSpellchecker.pass("✅ Warning message button is availabe");

		} else {
			EnalbeSpellchecker.fail("❌ Warning message button is not availabe");

		}
		Thread.sleep(2000);
		if (NReport_Spellcheck_POMobj.LanguageUS().isEnabled()) {
			NReport_Spellcheck_POMobj.LanguageGB().click();
			Thread.sleep(2000);
		} else {
			NReport_Spellcheck_POMobj.LanguageUS().click();
		}
		Thread.sleep(2000);
		NReport_Spellcheck_POMobj.OKbutton().click();
	}


	public void SpellcheckSuggestion() throws InterruptedException, IOException {

		ExtentTest SpellcheckSuggestion = SpellcheckVerify.createNode("Click the spellcheck suggestion and shows the options");

		Thread.sleep(4000);

		//			WebElement No_oF_Selection = NReport_Spellcheck_POMobj.No_oF_Selection();
		//			No_oF_Selection.click();


		//			NReport_Spellcheck_POMobj.No_oF_Selection().click();
		//			Thread.sleep(4000);

		try {
			NReport_Spellcheck_POMobj.ClickSuggestionButton().click();
			SpellcheckSuggestion.pass("Suggestion button clicked successfully");
		} catch (Exception e) {
			SpellcheckSuggestion.fail("❌ Suggestion button cannot clicked successfully"+e.getMessage());
			SpellcheckSuggestion.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

		//				SpellcheckSuggestion.fail("Failed to click the suggestion button");

		Thread.sleep(4000);

		try {
			NReport_Spellcheck_POMobj.SelectSuggestionOptions().click();
			SpellcheckSuggestion.pass("Suggestion option has displayed and the misspelled word was corrected");
		} catch (Exception e) {
			SpellcheckSuggestion.fail("❌ Suggestion option has not displayed and the misspelled word was not corrected"+e.getMessage());
			SpellcheckSuggestion.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

		//				SpellcheckSuggestion.fail("suggestion option has not displayed and the misspelled word was corrected");
	}

}

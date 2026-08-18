package nReport_Action;

import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.NReport_Editedbook_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.NReport_TestInputManager;
import nReport_Utility.ScreenshotUtils;

public class NReport_Editedbook_Action extends NReport_Runner{
	NReport_Editedbook_POM NReport_Editedbook_POMobj = new NReport_Editedbook_POM();

	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	NReport_TestInputManager NReport_TestInputManagerobj=new NReport_TestInputManager();
	ExtentTest InsertReference = extent.createTest("Verify that the Editedbook reference");
	String EditedBooktext1;
	String EditedBooktext2;
	String EditedBooktext3;
	String EditedBooktext4;

	int ash2;
	int sub2;

	public void ReferenceDOI() throws InterruptedException, IOException {
		ExtentTest ReferenceDOI1 = InsertReference.createNode("Verify that the user can provide the DOI number for Edited-Book.");
		Thread.sleep(2000);
		try {
			driver.switchTo().frame(NReport_Editedbook_POMobj.iframebodytext());
			Thread.sleep(2000);
			executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
			Thread.sleep(2000);
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Editedbook_POMobj.selectpara1());
			Thread.sleep(2000);
			NReport_Editedbook_POMobj.selectpara1().click();
			act.sendKeys(Keys.HOME).build().perform();
			driver.switchTo().defaultContent();
			ReferenceDOI1.pass("✅ The user can click the paragraph.");
		} catch (InterruptedException e) {
			ReferenceDOI1.fail("❌ The user cannot click the paragraph.  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_Editedbook_POMobj.Insertreferenceicon().click();
			ReferenceDOI1.pass("✅ The user can click the Insertreferenceicon");
		} catch (Exception e) {
			ReferenceDOI1.fail("❌ The user cannot click the Insertreferenceicon  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_Editedbook_POMobj.inputDOI().sendKeys("1234");
			ReferenceDOI1.pass("✅ The user can send the input to DOI/PubMed.");
		} catch (Exception e) {
			ReferenceDOI1.fail("❌ The user cannot send the input to DOI/PubMed.  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}//10.1016/j.jretconser.2021.102542
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Editedbook_POMobj.NextButton());
			NReport_Editedbook_POMobj.NextButton().click();
			ReferenceDOI1.pass("✅ The user can click the Next button.");
		} catch (Exception e) {
			ReferenceDOI1.fail("❌ The user cannot click the Next button.  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
	}
	public void referencetext() throws InterruptedException {
		ExtentTest ReferenceDOI3 = InsertReference.createNode("Verify that the user can provide the Reference Text for Edited-Book.");
		Thread.sleep(2000);
		try {
			NReport_Editedbook_POMobj.inputDOI().clear();
			Thread.sleep(2000);
			NReport_Editedbook_POMobj.RefText().sendKeys("Freedman M, Hofmann T, Rhee S, et al. Studies of hyperimmune restricted and partially restricted anti-pneumococcal polysaccharide antibodies from allotype-defined pedigreed rabbits--IV. Amino-terminal light chain sequence analyses of restricted homozygous b4 rabbit anti-SIII and SVIII antibodies from partially inbred rabbits. Immunochemistry. London: Sage, 1975; 2nd edition, 12(263–272)");
			ReferenceDOI3.pass("✅ Click the Reference Text and insert the Book reference format");

		} catch (Exception e) {
			ReferenceDOI3.fail("❌ The user clicks on the Reference Text but the Book reference format does not appear");

		}
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Editedbook_POMobj.NextButton());
			NReport_Editedbook_POMobj.NextButton().click();
			ReferenceDOI3.pass("✅ Click the Next Button");
		} catch (Exception e) {
			ReferenceDOI3.fail("❌ The Next button is not visible");
		}
	}
	public void manualtext() throws InterruptedException {
		ExtentTest ReferenceDOI4 = InsertReference.createNode("Verify that the user can provide the Reference Text for Edited-Book.");
		Thread.sleep(2000);
		try {
			NReport_Editedbook_POMobj.inputDOI().clear();
			Thread.sleep(2000);
			NReport_Editedbook_POMobj.RefText().clear();
			Thread.sleep(2000);
			Select s1=new Select(NReport_Editedbook_POMobj.selectreftype());
			s1.selectByVisibleText(" Edited-book ");
			ReferenceDOI4.pass("✅ Click the Reference Text and insert the Book reference format");

		} catch (Exception e) {
			ReferenceDOI4.fail("❌ The user clicks on the Reference Text but the Book reference format does not appear");

		}
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Editedbook_POMobj.NextButton());
			NReport_Editedbook_POMobj.NextButton().click();
			ReferenceDOI4.pass("✅ Click the Next Button");
		} catch (Exception e) {
			ReferenceDOI4.fail("❌ The Next button is not visible");
		}
	}
	//editedbook
	public void ReferenceText() throws InterruptedException, IOException {
		ExtentTest ReferenceText = InsertReference.createNode("Verify the Edited-Book Reference");
		String Previewpublisherlocation = null;
		String Previewetal = null;
		//		Thread.sleep(2000);
		//		driver.switchTo().frame(NReport_Editedbook_POMobj.iframebodytext());
		//		Thread.sleep(2000);
		//		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		//		Thread.sleep(2000);
		//		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Editedbook_POMobj.selectpara1());
		//		Thread.sleep(2000);
		//		try {
		//			NReport_Editedbook_POMobj.selectpara1().click();
		//			ReferenceText.pass("✅ Select the random Paragraph in the Interface");
		//		} catch (Exception e) {
		//			ReferenceText.fail("❌ Random Paragraph has not been selected");
		//		}
		//		act.sendKeys(Keys.HOME).build().perform();
		//		driver.switchTo().defaultContent();
		//		Thread.sleep(2000);
		//		try {
		//			NReport_Editedbook_POMobj.InsertReferenceIcon().click();
		//			ReferenceText.pass("✅ Select the Insert Reference Icon From the toolbar");
		//		} catch (Exception e) {
		//			ReferenceText.fail("❌ Clicking the icon does not open the Insert Reference dialog box.");
		//		}
		//		Thread.sleep(2000);
		//		try {
		//			NReport_Editedbook_POMobj.RefText().sendKeys("");
		//			ReferenceText.pass("✅ Click the Reference Text and insert the Book reference format");
		//		} catch (Exception e) {
		//			ReferenceText.fail("❌ The user clicks on the Reference Text but the Book reference format does not appear");
		//		}
		//		try {
		//			NReport_Editedbook_POMobj.NextButton().click();
		//			ReferenceText.pass("✅ Click the Next Button");
		//		} catch (Exception e) {
		//			ReferenceText.fail("❌ The Next button is not visible");
		//		}
		//		Thread.sleep(4000);
		sub2++;
		ash2 = sub2;
		//		GetTextinPreview.info("1233   -"+ash2);
		Select selectref=new Select(NReport_Editedbook_POMobj.ReferenceType());
		WebElement selectedreferencetype = selectref.getFirstSelectedOption();
		String selectedText = selectedreferencetype.getText();
		//System.out.println("Selected Option Text: " + selectedText);
		ReferenceText.info("Selected Option Text: " + selectedText);
		Thread.sleep(4000);
		if (!selectedText.equalsIgnoreCase(" Edited-book ")) {
			Select editedbook = new Select(NReport_Editedbook_POMobj.EditedbookRefType());
			editedbook.selectByVisibleText(" Edited-book ");
			//	ReferenceText.pass("✅ Changing The Reference into EditedBook");
		}
		//ReferenceText.fail("❌ The reference is not being changed into EditedBook.");

		//		try {
		//			String CommentWarningMessage;
		//			Thread.sleep(2000);
		//			CommentWarningMessage = NReport_Editedbook_POMobj.Conversionwarningmref().getText();
		//			//		System.out.println(CommentWarningMessage);
		//			ReferenceText.info(CommentWarningMessage);
		//			if (CommentWarningMessage.equalsIgnoreCase("Conversion from one reference type to the other may not be styled correctly. Kindly click OK to change the reference type.")) {
		//				System.out.println("PASS");
		//			} else {
		//				System.out.println("FAIL");
		//			}
		//		} catch (InterruptedException e) {
		//			// TODO Auto-generated catch block
		//			e.printStackTrace();
		//		}

		//		try {
		//			NReport_Editedbook_POMobj.oKpopupbutton().click();
		//			ReferenceText.pass("✅ Conformation popup Ok button is Selected");
		// 
		//		} catch (Exception e) {
		//			ReferenceText.fail("❌ The confirmation popup OK button is not selected");
		// 
		//		}
		//	
		if (!NReport_Editedbook_POMobj.okButtonlist().isEmpty() && NReport_Editedbook_POMobj.okButtonlist().get(0).isDisplayed()) {
			NReport_Editedbook_POMobj.okButtonlist().get(0).click();
		}
		Thread.sleep(1000);
		if (!NReport_Editedbook_POMobj.okButtonlist().isEmpty() && NReport_Editedbook_POMobj.okButtonlist().get(0).isDisplayed()) {
			NReport_Editedbook_POMobj.okButtonlist().get(0).click();
		}

		List<String> AexpectedTextsref = new ArrayList<>(Arrays.asList(
				"Author Name 1",
				"Suffix 1 ",
				"More Author ",
				"Collab "
				));
		int Anoofreferenceformateforjourna2 = NReport_Editedbook_POMobj.Anoofreferenceformateforjournal().size();
		if (Anoofreferenceformateforjourna2>8) {
			for (int boss = Anoofreferenceformateforjourna2-3; boss >= 7; boss -= 2) {
				List<WebElement> Areferenceformateforjournal = NReport_Editedbook_POMobj.listAnoofreferenceformateforjournal(boss);
				for (WebElement webElement : Areferenceformateforjournal) {
					webElement.click();
					Thread.sleep(2000);
					robot.keyPress(KeyEvent.VK_ENTER);
					robot.keyRelease(KeyEvent.VK_ENTER);
					Thread.sleep(2000);
				}
			}
		}
		Thread.sleep(2000);
		
		int AnoofreferenceformateforEditedBook = NReport_Editedbook_POMobj.AnoofreferenceformateforEditedBook().size();
		if (AnoofreferenceformateforEditedBook>5 && AnoofreferenceformateforEditedBook < 8) {
			AexpectedTextsref.add(2, "Author Name 2");
			AexpectedTextsref.add(3, "Suffix 2");
		}if (AnoofreferenceformateforEditedBook>7 && AnoofreferenceformateforEditedBook < 9) {
			AexpectedTextsref.add(2, "Author Name 2");
			AexpectedTextsref.add(3, "Suffix 2");
			AexpectedTextsref.add(4, "Author Name 3");
			AexpectedTextsref.add(5, "Suffix 3");
		}

		int AnoofreferenceformateforEditedBook1 = NReport_Editedbook_POMobj.AnoofreferenceformateforEditedBook().size();
		for (int ReferenceTagEditedBook = 1; ReferenceTagEditedBook < AnoofreferenceformateforEditedBook1+1; ReferenceTagEditedBook++) {
			List<WebElement> Areferenceformateforjournal = NReport_Editedbook_POMobj.AreferenceformateforEditedBook(ReferenceTagEditedBook);
			for (WebElement webElement : Areferenceformateforjournal) {
				String AactualText = webElement.getText();
				String expectedTextrefre = AexpectedTextsref.get(ReferenceTagEditedBook-1);
				if (!AactualText.trim().equalsIgnoreCase(expectedTextrefre.trim())) {
					//		                System.out.println("❌ Text mismatch at index " + ReferenceTagList01 + ": Expected \"" + expectedTextrefre + "\", but found \"" + AactualText + "\"");
					ReferenceText.fail("❌ Text mismatch at index " + ReferenceTagEditedBook + ": Expected \"" + expectedTextrefre + "\", but found \"" + AactualText + "\"");
					ReferenceText.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceText.pass("✅ Text match at index " + ReferenceTagEditedBook + ": \"" + AactualText + "\"");
				}
			}
		}
		List<String> expectedTextsref = new ArrayList<>(Arrays.asList(
				//				"Etal",
				//				"Chapter title",
				//				"ed-etal", "Book Title", "Edition" ,"Volume", "Publisher Loc", "Publisher Name", "Year", "First Page", "Last Page", "Comment"
				));
		for (int i = 15; i < 16; i++) {
			XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				expectedTextsref.add(cell.toString());
			}
		}
		wbook.close();
		int noofreferenceformateforEditedBook = NReport_Editedbook_POMobj.noofreferenceformateforEditedBook().size();
		for (int ReferenceEditedBookTag01 = 1; ReferenceEditedBookTag01 < noofreferenceformateforEditedBook+1; ReferenceEditedBookTag01++) {
			List<WebElement> noofreferenceformateforEditedBook1 = NReport_Editedbook_POMobj.referenceformateforEditedBook(ReferenceEditedBookTag01);
			for (WebElement webElement : noofreferenceformateforEditedBook1) {
				String actualText = webElement.getText();
				String expectedTextrefre = expectedTextsref.get(ReferenceEditedBookTag01-1).trim();
				if (!actualText.equalsIgnoreCase(expectedTextrefre)) {
					ReferenceText.fail("❌ Text mismatch at index " + ReferenceEditedBookTag01 + ": Expected \"" + expectedTextrefre + "\", but found \"" + actualText + "\"");
					ReferenceText.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceText.pass("✅ Text match at index " + ReferenceEditedBookTag01 + ": \"" + actualText + "\"");
				}
			}
		}
		//		try {
		//			NReport_Editedbook_POMobj.MoreEditor().click();
		//			ReferenceText.pass("✅ Select the More Editor1 Option");
		//		} catch (Exception e) {
		//			ReferenceText.fail("❌ The More Editor1 option is not selected");
		//		}
		//		Thread.sleep(3000);
		//		try {
		//			NReport_Editedbook_POMobj.MoreEditor().click();
		//			ReferenceText.pass("✅ Select the More Editor2 Option");
		//		} catch (Exception e) {
		//			ReferenceText.fail("❌ The More Editor2 option is not selected");
		//		}
		//		Thread.sleep(3000);
		//		try {
		//			NReport_Editedbook_POMobj.MoreEditor().click();
		//			ReferenceText.pass("✅ Select the More Editor3 Option");
		//		} catch (Exception e) {
		//			ReferenceText.fail("❌ The More Editor3 option is not selected");
		//		}

		int no_of_editorname = NReport_Editedbook_POMobj.no_of_editorname().size();
		ReferenceText.info(no_of_editorname+"udd");
		Thread.sleep(2000);
		if (no_of_editorname==1) {
			for (int i = 1; i <= 3; i++) {
				NReport_Editedbook_POMobj.add_moreeditor().click();
				ReferenceText.info("Add three authors");
			}
		}if (no_of_editorname==3) {
			for (int i = 1; i < 3; i++) {
				NReport_Editedbook_POMobj.add_moreeditor().click();
				ReferenceText.info("Add two authors");
			}
		}if (no_of_editorname==5) {
			NReport_Editedbook_POMobj.add_moreeditor().click();
			ReferenceText.info("Add one authors");
		}
		Thread.sleep(2000);
		int no_of_authorname = NReport_Editedbook_POMobj.no_of_authorname().size();
		Thread.sleep(2000);
		if (no_of_authorname==1) {
			for (int i = 1; i < 3; i++) {
				NReport_Editedbook_POMobj.add_moreauthor().click();
				ReferenceText.info("Add two authors");
			}
		}if (no_of_authorname==2) {
			NReport_Editedbook_POMobj.add_moreauthor().click();
			ReferenceText.info("Add one authors");
		}
		Thread.sleep(2000);

		for (int Editedbookaddorremove= 1; Editedbookaddorremove < noofreferenceformateforEditedBook; Editedbookaddorremove++) {
			List<WebElement> addtagorremove = NReport_Editedbook_POMobj.addtagorremove(Editedbookaddorremove);
			for (WebElement addtagorremove12 : addtagorremove) {
				String titleName = addtagorremove12.getAttribute("title");
				String tagName = addtagorremove12.getAttribute("tag-name");
				if (NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("Vancouver")) {
					if (titleName.equalsIgnoreCase("Click to add.")) {
						addtagorremove12.click();
						ReferenceText.info(tagName+" - "+"Element is not filled");
					}
				}else {
					if (Editedbookaddorremove != 1&&Editedbookaddorremove != 3 && titleName.equalsIgnoreCase("Click to add.")) {
						addtagorremove12.click();
						ReferenceText.info(tagName+" - "+"Element is not filled");
					}
				}
			}
		}

		//		Surname and Given Name delimeter(
		List<String> namedelimiter = new ArrayList<>(Arrays.asList(
				//", ",
				//" and "
				));
		for (int i = 16; i < 17; i++) {
			XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				namedelimiter.add(cell.toString());
			}
		}
		wbook.close();
		int no_of_editing_box_Delimiter_person = NReport_Editedbook_POMobj.no_of_editing_box_Delimiter_person().size();
		for (int EditedBookdelimiter = 1; EditedBookdelimiter < no_of_editing_box_Delimiter_person+1; EditedBookdelimiter++) {
			List<WebElement> editing_box_Delimiter_person = NReport_Editedbook_POMobj.editing_box_Delimiter_person(EditedBookdelimiter);
			for (WebElement webElement : editing_box_Delimiter_person) {
				String actualText = webElement.getText().trim();
				System.out.println(actualText);
				String namedelimiter1 = namedelimiter.get(EditedBookdelimiter-1).trim();
				if (!actualText.equalsIgnoreCase(namedelimiter1)){
					ReferenceText.fail("❌ Delimiter in the author group is mismatched. " + EditedBookdelimiter + ": Expected \"" + namedelimiter + "\", but found \"" + actualText + "\"");
					ReferenceText.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceText.pass("✅ Delimiter in the author group is matched. " + EditedBookdelimiter + ": \"" + actualText + "\"");
				}
			}
		}

		//Common Delimeters

		NReport_Editedbook_POMobj.SwitchToAdvance().click();
		Thread.sleep(2000);

		List<String> predefinedelimiter = new ArrayList<>(Arrays.asList(
				//				".",". In:","‌","(eds)", ".",
				//				",", ".",":",",",";","–","."
				));
		for (int i = 17; i < 18; i++) {
			XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				DataFormatter formatter = new DataFormatter();
				String value = formatter.formatCellValue(cell);
				predefinedelimiter.add(value);
			}
		}
		wbook.close();
		int noofdelimiter = NReport_Editedbook_POMobj.noofediting_box_Delimiter().size();
		for (int EditiedBookdelimiter = 1; EditiedBookdelimiter < noofdelimiter+1; EditiedBookdelimiter++) {
			List<WebElement> editing_box_Delimiter = NReport_Editedbook_POMobj.editing_box_Delimiter(EditiedBookdelimiter);
			for (WebElement webElement : editing_box_Delimiter) {
				String actualText = webElement.getText().trim();
				System.out.println(actualText);
				String expectedTextrefre = predefinedelimiter.get(EditiedBookdelimiter-1).trim();
				if (!actualText.equalsIgnoreCase(expectedTextrefre)) {
					//	                System.out.println("❌ Text mismatch at index " + delimiter + ": Expected \"" + expectedTextrefre + "\", but found \"" + actualText + "\"");
					ReferenceText.fail("❌ Text mismatch at index " + EditiedBookdelimiter + ": Expected \"" + expectedTextrefre + "\", but found \"" + actualText + "\"");
					ReferenceText.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

				} else {
					ReferenceText.pass("✅ Text match at index " + EditiedBookdelimiter + ": \"" + actualText + "\"");

					//	                System.out.println("✅ Text match at index " + delimiter + ": \"" + actualText + "\"");
				}
			}
		}

		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Editedbook_POMobj.ChapterTitle());
		String ChapterTitle = NReport_Editedbook_POMobj.ChapterTitle().getText();
		System.out.println("verication     ..."+ChapterTitle);
		if (ChapterTitle == null || ChapterTitle.trim().isEmpty()|| ChapterTitle.trim().equals("\u200C")) {
			NReport_Editedbook_POMobj.ChapterTitle().sendKeys("Presented at the Proceedings of the 2018 International Conference");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + ChapterTitle);
		}

		String year = NReport_Editedbook_POMobj.year().getText();
		System.out.println("verication     ..."+year);
		if (year == null || year.trim().isEmpty()|| year.trim().equals("\u200C")) {
			NReport_Editedbook_POMobj.year().sendKeys("1998");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + year);
		}

		String BookTitle = NReport_Editedbook_POMobj.BookTitle().getText();
		System.out.println("verication     ..."+BookTitle);
		if (BookTitle == null || BookTitle.trim().isEmpty()|| BookTitle.trim().equals("\u200C")) {
			NReport_Editedbook_POMobj.BookTitle().sendKeys("Immunochemistry. London: Sage");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + BookTitle);
		}


		String EditornameSurname1 = NReport_Editedbook_POMobj.EditornameSurname1().getText();
		System.out.println("verication     ..."+EditornameSurname1);
		if (EditornameSurname1 == null || EditornameSurname1.trim().isEmpty()|| EditornameSurname1.trim().equals("\u200C")) {
			NReport_Editedbook_POMobj.EditornameSurname1().sendKeys("Anu");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + EditornameSurname1);
		}


		Thread.sleep(2000);
		String EditorGivenName2 = NReport_Editedbook_POMobj.EditornameGivenname1().getText();
		System.out.println("verication     ..."+EditorGivenName2);
		if (EditorGivenName2 == null || EditorGivenName2.trim().isEmpty()|| EditorGivenName2.trim().equals("\u200C")) {
			NReport_Editedbook_POMobj.EditornameGivenname1().sendKeys("Y");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + EditorGivenName2);
		}
		Thread.sleep(5000);
		String EditorSurname2 = NReport_Editedbook_POMobj.EditornameSurname2().getText();
		System.out.println("verication     ..."+EditorSurname2);
		if (EditorSurname2 == null || EditorSurname2.trim().isEmpty()|| EditorSurname2.trim().equals("\u200C")) {
			NReport_Editedbook_POMobj.EditornameSurname2().sendKeys("Thomas");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + EditorSurname2);
		}

		String EditorGivenName3 = NReport_Editedbook_POMobj.EditornameGivenname2().getText();
		System.out.println("verication     ..."+EditorGivenName3);
		if (EditorGivenName3 == null || EditorGivenName3.trim().isEmpty()|| EditorGivenName3.trim().equals("\u200C")) {
			NReport_Editedbook_POMobj.EditornameGivenname2().sendKeys("T");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + EditorGivenName3);
		}

		String EditorSurname3 = NReport_Editedbook_POMobj.EditornameSurname3().getText();
		System.out.println("verication     ..."+EditorSurname3);
		if (EditorSurname3 == null || EditorSurname3.trim().isEmpty()|| EditorSurname3.trim().equals("\u200C")) {
			NReport_Editedbook_POMobj.EditornameSurname3().sendKeys("William");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + EditorSurname3);
		}

		String EditorGivenName4 = NReport_Editedbook_POMobj.EditornameGivenname3().getText();
		System.out.println("verication     ..."+EditorGivenName4);
		if (EditorGivenName4 == null || EditorGivenName4.trim().isEmpty()|| EditorGivenName4.trim().equals("\u200C")) {
			NReport_Editedbook_POMobj.EditornameSurname3().sendKeys("E");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + EditorGivenName4);
		}


		if (!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("APA7")&&!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("AMA")) {
			String etal = NReport_Editedbook_POMobj.etal().getText();
			System.out.println("verication     ..." + etal);
			if (etal == null || etal.trim().isEmpty() || etal.trim().equals("\u200C")) {
				NReport_Editedbook_POMobj.etal().sendKeys("Et al");
				System.out.println("The input field is empty.");
			} else {
				System.out.println("The input field is filled with: " + etal);
			} 
		}
		String Edition = NReport_Editedbook_POMobj.AddtextinEdition().getText();
		System.out.println("verication     ..."+Edition);
		if (Edition == null || Edition.trim().isEmpty()|| Edition.trim().equals("\u200C")){
			NReport_Editedbook_POMobj.AddtextinEdition().sendKeys("2nd Edition");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + Edition);
		}

		String EdVolume = NReport_Editedbook_POMobj.Volume().getText();
		System.out.println("verication     ..."+EdVolume);
		if (EdVolume == null || EdVolume.trim().isEmpty()|| EdVolume.trim().equals("\u200C")){
			NReport_Editedbook_POMobj.Volume().sendKeys("20");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + EdVolume);
		}

		if (!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("APA7")&&!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("AMA")) {
			String EdPublisher = NReport_Editedbook_POMobj.AddtextinPublisherLocation().getText();
			System.out.println("verication     ..." + EdPublisher);
			if (EdPublisher == null || EdPublisher.trim().isEmpty() || EdPublisher.trim().equals("\u200C")) {
				NReport_Editedbook_POMobj.AddtextinPublisherLocation().sendKeys("New York");
				System.out.println("The input field is empty.");
			} else {
				System.out.println("The input field is filled with: " + EdPublisher);
			} 
		}
		String Edpublishername = NReport_Editedbook_POMobj.Publishername().getText();
		System.out.println("verication     ..."+Edpublishername);
		if (Edpublishername == null || Edpublishername.trim().isEmpty()|| Edpublishername.trim().equals("\u200C")) {
			NReport_Editedbook_POMobj.Publishername().sendKeys("Richard");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + Edpublishername);
		}

		String Edfirstpage = NReport_Editedbook_POMobj.FirstPage().getText();
		System.out.println("verication     ..."+Edfirstpage);
		if (Edfirstpage == null || Edfirstpage.trim().isEmpty()|| Edfirstpage.trim().equals("\u200C")) {
			NReport_Editedbook_POMobj.FirstPage().sendKeys("254");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + Edfirstpage);
		}

		String Edlastpage = NReport_Editedbook_POMobj.LastPage().getText();
		System.out.println("verication     ..."+Edlastpage);
		if (Edlastpage == null || Edlastpage.trim().isEmpty()|| Edlastpage.trim().equals("\u200C")) {
			NReport_Editedbook_POMobj.LastPage().sendKeys("764");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + Edlastpage);
		}

		Thread.sleep(2000);
		for (int EditedBooksurname = 1; EditedBooksurname < 4; EditedBooksurname++) {
			List<WebElement> input_surname = NReport_Editedbook_POMobj.input_surname(EditedBooksurname);
			for (WebElement webElement : input_surname) {
				String text = webElement.getText();
				if (text == null || text.trim().isEmpty()|| text.trim().equals("\u200C")) {
					webElement.sendKeys("Subash");
				}
			}
		}
		Thread.sleep(2000);
		for (int EditedBookgivennames = 1; EditedBookgivennames < 4; EditedBookgivennames++) {
			List<WebElement> input_givennames = NReport_Editedbook_POMobj.input_givennames(EditedBookgivennames);
			for (WebElement webElement : input_givennames) {
				String text = webElement.getText();
				if (text == null || text.trim().isEmpty()|| text.trim().equals("\u200C")) {
					webElement.sendKeys("S");
				}
			}
		}

		ExtentTest GetTextinPreview = InsertReference.createNode("Verify that the editing box and the preview section match perfectly.");	

		// Author Group
		for (int EditedBooksurname = 1; EditedBooksurname < 4; EditedBooksurname++) {
			List<WebElement> input_surname = NReport_Editedbook_POMobj.input_surname(EditedBooksurname);
			List<WebElement> preview_surname = NReport_Editedbook_POMobj.preview_surname(EditedBooksurname);
			for (WebElement webElement1 : input_surname) {
				EditedBooktext1 = webElement1.getText();
			}
			for (WebElement webElement2 : preview_surname) {
				EditedBooktext2 = webElement2.getText();
			}
			if (EditedBooktext1.trim().equals("\u200C")==(EditedBooktext2.trim().equals("\u200C"))) {
				GetTextinPreview.pass("✅ Matched the surname " + EditedBooksurname + ": " + EditedBooktext1);
			} else {
				GetTextinPreview.fail("❌ MISMATCH the surname " + EditedBooksurname + ": " + EditedBooktext1 + " != " + EditedBooktext2);
				GetTextinPreview.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		}
		for (int EditedBookgivennames = 1; EditedBookgivennames < 4; EditedBookgivennames++) {
			List<WebElement> input_givennames = NReport_Editedbook_POMobj.input_givennames(EditedBookgivennames);
			List<WebElement> preview_givennames = NReport_Editedbook_POMobj.preview_givennames(EditedBookgivennames);
			for (WebElement webElement1 : input_givennames) {
				EditedBooktext3 = webElement1.getText();
			}
			for (WebElement webElement2 : preview_givennames) {
				EditedBooktext4 = webElement2.getText();
			}
			if (EditedBooktext4.trim().equals("\u200C")==EditedBooktext2.trim().equals("\u200C")) {
				GetTextinPreview.pass("✅ Matched the surname " + EditedBookgivennames + ": " + EditedBooktext3);
			} else {
				GetTextinPreview.fail("❌ MISMATCH the surname " + EditedBookgivennames + ": " + EditedBooktext3 + " != " + EditedBooktext4);
				GetTextinPreview.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		}
		//		Editor Group book

		for (int Editorsurname = 1; Editorsurname < 4; Editorsurname++) {
			List<WebElement> input_surname = NReport_Editedbook_POMobj.Editorinput_surname(Editorsurname);
			List<WebElement> preview_surname = NReport_Editedbook_POMobj.Editorpreview_surname(Editorsurname);
			for (WebElement webElement1 : input_surname) {
				EditedBooktext1 = webElement1.getText();
			}
			for (WebElement webElement2 : preview_surname) {
				EditedBooktext2 = webElement2.getText();
			}
			if (EditedBooktext1.trim().equals("\u200C")==(EditedBooktext2.trim().equals("\u200C"))) {
				GetTextinPreview.pass("✅ Matched the surname " + Editorsurname + ": " + EditedBooktext1);
			} else {
				GetTextinPreview.fail("❌ MISMATCH the surname " + Editorsurname + ": " + EditedBooktext1 + " != " + EditedBooktext2);
				GetTextinPreview.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		}
		for (int Editorgivennames = 1; Editorgivennames < 4; Editorgivennames++) {
			List<WebElement> input_givennames = NReport_Editedbook_POMobj.Editorinput_givennames(Editorgivennames);
			List<WebElement> preview_givennames = NReport_Editedbook_POMobj.Editorpreview_givennames(Editorgivennames);
			for (WebElement webElement1 : input_givennames) {
				EditedBooktext3 = webElement1.getText();
			}
			for (WebElement webElement2 : preview_givennames) {
				EditedBooktext4 = webElement2.getText();
			}
			if (EditedBooktext4.trim().equals("\u200C")==EditedBooktext2.trim().equals("\u200C")) {
				GetTextinPreview.pass("✅ Matched the surname " + Editorgivennames + ": " + EditedBooktext3);
			} else {
				GetTextinPreview.fail("❌ MISMATCH the surname " + Editorgivennames + ": " + EditedBooktext3 + " != " + EditedBooktext4);
				GetTextinPreview.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		}
		Thread.sleep(2000);
		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Editedbook_POMobj.PreviewChapterTitle());
		String PreviewChapterTitle = NReport_Editedbook_POMobj.PreviewChapterTitle().getText();
		
		if (!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("APA7")&&!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("AMA")) {
			Previewetal = NReport_Editedbook_POMobj.Previewetal().getText();
		}else {
			Previewetal="dsd";
		}
		String PreviewBooktitle = NReport_Editedbook_POMobj.PreviewBooktitle().getText();
		String Previewedition = NReport_Editedbook_POMobj.Previewedition().getText();
		String Previewvolume = NReport_Editedbook_POMobj.Previewvolume().getText();
		
		if (!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("APA7")&&!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("AMA")) {
			Previewpublisherlocation = NReport_Editedbook_POMobj.Previewpublisherlocation().getText();
		}else {
			Previewpublisherlocation="dsd";
		}
		String Previewpublishername = NReport_Editedbook_POMobj.Previewpublishername().getText();
		String Previewyear = NReport_Editedbook_POMobj.Previewyear().getText();
		String Previewfirstpage = NReport_Editedbook_POMobj.Previewfirstpage().getText();
		String Previewlpage = NReport_Editedbook_POMobj.Previewlpage().getText();

		List<String> previewlist = new ArrayList<>(Arrays.asList(
				PreviewChapterTitle,
				Previewetal,
				PreviewBooktitle,
				Previewedition,
				Previewvolume,
				Previewpublisherlocation,
				Previewpublishername,
				Previewyear,
				Previewfirstpage, Previewlpage
				));


		if (!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("APA7")) {
			previewlist.remove(5);
			previewlist.remove(1);
		}
		for (String string : previewlist) {
			System.out.println(string+"ssssss");
		}
		int count = previewlist.size();
		System.out.println(count+"firstsdsfdfds");
		String ChapterTitle1 = NReport_Editedbook_POMobj.ChapterTitle().getText();
		String etal01 = null;
		String AddtextinPublisherLocation = null;
		if (!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("APA7")&&!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("AMA")) {
			etal01 = NReport_Editedbook_POMobj.etal().getText();
			AddtextinPublisherLocation = NReport_Editedbook_POMobj.AddtextinPublisherLocation().getText();
		}else {
			etal01 ="ds";
			AddtextinPublisherLocation="ss";
		}
		String BookTitle1 = NReport_Editedbook_POMobj.BookTitle().getText();
		String AddtextinEdition = NReport_Editedbook_POMobj.AddtextinEdition().getText();
		String Volume = NReport_Editedbook_POMobj.Volume().getText();
		
		String Publishername = NReport_Editedbook_POMobj.Publishername().getText();
		String year1 = NReport_Editedbook_POMobj.Year().getText();
		String fpagepreviewinput = NReport_Editedbook_POMobj.FirstPage().getText();
		String lpagepreviewinput = NReport_Editedbook_POMobj.LastPage().getText();

		List<String> inputlist = new ArrayList<>(Arrays.asList(
				ChapterTitle1,
				etal01,
				BookTitle1,
				AddtextinEdition,
				Volume,
				AddtextinPublisherLocation,
				Publishername,
				year1,
				fpagepreviewinput, lpagepreviewinput
				));
		if (!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("APA7")) {
		    inputlist.remove(5); // remove the 6th element first
		    inputlist.remove(1); // then remove the 2nd element
		}
		int count2= inputlist.size();
		System.out.println(count2+"sdsfdfds");
		for (int i = 0; i < count-1; i++) {
			String preview = previewlist.get(i).replaceAll("\\u200C", "");
			String input = inputlist.get(i).replaceAll("\\u200C", "");

			if (preview.equalsIgnoreCase(input)) {
				GetTextinPreview.pass("✅ "+ input+"  --preview pass");
			} else {
				GetTextinPreview.fail("❌ "+ preview+"----"+input+"  --preview fail");
				GetTextinPreview.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		}

		List<String> delimiters = (List<String>) executor.executeScript(
				"let el = arguments[0];" +
						"let nodes = document.evaluate('text()', el, null, XPathResult.ORDERED_NODE_SNAPSHOT_TYPE, null);" +
						"let result = [];" +
						"for (let i = 0; i < nodes.snapshotLength; i++) {" +
						"   let text = nodes.snapshotItem(i).textContent.trim();" +
						"   if (text.length > 0) result.push(text);" +  // filter out empty
						"}" +
						"return result;",
						NReport_Editedbook_POMobj.delimiter()  // passed WebElement
				);
		int c1= inputlist.size();
		System.out.println(c1+"sdsfdfds");
		List<String> previewdelimiter = new ArrayList<>(Arrays.asList(
				//				" , ",
				//				" and "
				));
		
		for (int i = 18; i < 19; i++) {
			XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				DataFormatter formatter = new DataFormatter();
				String value = formatter.formatCellValue(cell);
				previewdelimiter.add(value);
			}
		}
		wbook.close();
		for (int i = 0; i < 2; i++) {
			String expectedTextrefre = delimiters.get(i).trim();
			String previewdelimiter1 = previewdelimiter.get(i).trim();
			if (!expectedTextrefre.equalsIgnoreCase(previewdelimiter1)) {
				GetTextinPreview.fail("❌ Delimiter is mismatched. " + i + ": Expected \"" + expectedTextrefre + "\", but found \"" + previewdelimiter1 + "\"");
				GetTextinPreview.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			} else {
				GetTextinPreview.pass("✅ Delimiter is matched.  " + i + ": \"" + previewdelimiter1 + "\"");
			}
		}
		List<String> delimiters2 = (List<String>) executor.executeScript(
				"let el = arguments[0];" +
						"let nodes = document.evaluate('text()', el, null, XPathResult.ORDERED_NODE_SNAPSHOT_TYPE, null);" +
						"let result = [];" +
						"for (let i = 0; i < nodes.snapshotLength; i++) {" +
						"   let text = nodes.snapshotItem(i).textContent.trim();" +
						"   if (text.length > 0) result.push(text);" +  // filter out empty
						"}" +
						"return result;",
						NReport_Editedbook_POMobj.preview_box()  // passed WebElement
				);

		for (String string : delimiters2) {
			System.out.println(string+ "  --new");
		}
		List<String> previewdelimiter1 = new ArrayList<>(Arrays.asList(
				//				" . ", ". ",
				//				" . ", " : ",
				//				" , ", " . "
				));
		for (int i = 19; i < 20; i++) {
			XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				DataFormatter formatter = new DataFormatter();
				String value = formatter.formatCellValue(cell);
				previewdelimiter1.add(value);
			}
		}
		wbook.close();
		for (int i = 0; i < 6; i++) {
			String expectedTextrefre1 = delimiters2.get(i).trim();
			String actualText = previewdelimiter1.get(i).trim();
			if (!expectedTextrefre1.equalsIgnoreCase(actualText)) {
				GetTextinPreview.fail("❌ Delimiter is mismatched. " + i + ": Expected \"" + expectedTextrefre1 + "\", but found \"" + actualText + "\"");
				GetTextinPreview.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			} else {
				GetTextinPreview.pass("✅ Delimiter is matched.  " + i + ": \"" + actualText + "\"");
			}
		}

		if (ash2<3) {
			executor.executeScript("arguments[0].scrollIntoView(true);", NReport_Editedbook_POMobj.previousbutton());
			NReport_Editedbook_POMobj.previousbutton().click();		
		}if (ash2==3) {
			Thread.sleep(2000);
			//			NReport_Editedbook_POMobj.cancelpreview().click();
		}
	}


}


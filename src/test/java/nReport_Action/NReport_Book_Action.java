package nReport_Action;

import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.NReport_Book_POM;
import nReport_Utility.NReport_Runner;import nReport_Utility.NReport_TestInputManager;
import nReport_Utility.ScreenshotUtils;

public class NReport_Book_Action extends NReport_Runner{

	NReport_Book_POM NReport_Book_POMobj=new NReport_Book_POM();
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	NReport_TestInputManager NReport_TestInputManagerobj=new NReport_TestInputManager();
	ExtentTest InsertReference = extent.createTest("Verify that the book reference");

	String Booktext1;
	String Booktext2;
	String Booktext3;
	String Booktext4;

	int ash1;
	int sub1;

	public void ReferenceDOI() throws InterruptedException, IOException {
		ExtentTest ReferenceDOI1 = InsertReference.createNode("Verify that the user can provide the DOI number  for Book.");
		Thread.sleep(2000);
		try {
			driver.switchTo().frame(NReport_Book_POMobj.iframebodytext());
			Thread.sleep(2000);
			executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
			Thread.sleep(2000);
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Book_POMobj.selectpara1());
			Thread.sleep(2000);
			NReport_Book_POMobj.selectpara1().click();
			act.sendKeys(Keys.HOME).build().perform();
			driver.switchTo().defaultContent();
			ReferenceDOI1.pass("✅ The user can click the paragraph.");
		} catch (InterruptedException e) {
			ReferenceDOI1.fail("❌ The user cannot click the paragraph.  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_Book_POMobj.Insertreferenceicon().click();
			ReferenceDOI1.pass("✅ The user can click the Insertreferenceicon");
		} catch (Exception e) {
			ReferenceDOI1.fail("❌ The user cannot click the Insertreferenceicon  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_Book_POMobj.inputDOI().sendKeys("1234");
			//10.1002/9781119466642
			ReferenceDOI1.pass("✅ The user can send the input to DOI/PubMed.");
		} catch (Exception e) {
			ReferenceDOI1.fail("❌ The user cannot send the input to DOI/PubMed.  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}//10.1016/j.jretconser.2021.102542
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Book_POMobj.NextButton());
			NReport_Book_POMobj.NextButton().click();
			ReferenceDOI1.pass("✅ The user can click the Next button.");
		} catch (Exception e) {
			ReferenceDOI1.fail("❌ The user cannot click the Next button.  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);

	}
	public void referencetext() throws InterruptedException {
		ExtentTest ReferenceDOI3 = InsertReference.createNode("Verify that the user can provide the Reference Text for Book.");
		Thread.sleep(2000);
		try {
			NReport_Book_POMobj.inputDOI().clear();
			Thread.sleep(2000);
			NReport_Book_POMobj.RefText().sendKeys("Cohan S, Chen C, Baraban E, et al. MRI utility in the detection of disease activity in clinically stable patients with multiple sclerosis: a retrospective analysis of a community based cohort. BMC Neurol 2016; 16: 184.");
			ReferenceDOI3.pass("✅ Click the Reference Text and insert the Book reference format");

		} catch (Exception e) {
			ReferenceDOI3.fail("❌ The user clicks on the Reference Text but the Book reference format does not appear");

		}
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Book_POMobj.NextButton());
			NReport_Book_POMobj.NextButton().click();
			ReferenceDOI3.pass("✅ Click the Next Button");
		} catch (Exception e) {
			ReferenceDOI3.fail("❌ The Next button is not visible");
		}
	}
	public void manualtext() throws InterruptedException {
		ExtentTest ReferenceDOI4 = InsertReference.createNode("Verify that the user can provide the Reference Text for Book.");
		Thread.sleep(2000);
		try {
			NReport_Book_POMobj.inputDOI().clear();
			Thread.sleep(2000);
			NReport_Book_POMobj.RefText().clear();
			Thread.sleep(2000);
			Select s1=new Select(NReport_Book_POMobj.selectreftype());
			s1.selectByVisibleText(" Book ");
			ReferenceDOI4.pass("✅ Click the Reference Text and insert the Book reference format");

		} catch (Exception e) {
			ReferenceDOI4.fail("❌ The user clicks on the Reference Text but the Book reference format does not appear");

		}
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Book_POMobj.NextButton());
			NReport_Book_POMobj.NextButton().click();
			ReferenceDOI4.pass("✅ Click the Next Button");
		} catch (Exception e) {
			ReferenceDOI4.fail("❌ The Next button is not visible");
		}
	}
	public void book() throws InterruptedException, IOException {
		ExtentTest ReferenceText = InsertReference.createNode("Verify the Book Reference");
		String Previewpublisherlocation=null;
		String PublisherLocationinput=null;
		Thread.sleep(2000);
		Select selectref=new Select(NReport_Book_POMobj.ReferenceType());
		WebElement selectedreferencetype = selectref.getFirstSelectedOption();
		String selectedText = selectedreferencetype.getText();
		if (!selectedText.equalsIgnoreCase(" Book ")) {
			Select editedbook = new Select(NReport_Book_POMobj.EditedbookRefType());
			editedbook.selectByVisibleText(" Book ");
			//ReferenceText.pass("✅ Changing The Reference into EditedBook");
		}
		//System.out.println("Selected Option Text: " + selectedText);
		if (!NReport_Book_POMobj.okButtonlist().isEmpty() && NReport_Book_POMobj.okButtonlist().get(0).isDisplayed()) {
			NReport_Book_POMobj.okButtonlist().get(0).click();
		}
		Thread.sleep(1000);
		if (!NReport_Book_POMobj.okButtonlist().isEmpty() && NReport_Book_POMobj.okButtonlist().get(0).isDisplayed()) {
			NReport_Book_POMobj.okButtonlist().get(0).click();
		}
		ReferenceText.info("Selected Option Text: " + selectedText);
		List<String> AexpectedTextsref = new ArrayList<>(Arrays.asList(
				"Author Name 1",
				"Suffix 1",
				"More Author",
				"Collab"
				));

		int Anoofreferenceformateforjournal = NReport_Book_POMobj.Anoofreferenceformateforjournal().size();



		if (Anoofreferenceformateforjournal>8) {
			for (int ReferenceTagList = Anoofreferenceformateforjournal-3; ReferenceTagList >= 7; ReferenceTagList -= 2) {
				List<WebElement> Areferenceformateforjournal = NReport_Book_POMobj.Anoofreferenceformateforjournal1(ReferenceTagList);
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
		int Anoofreferenceformateforjourna2 = NReport_Book_POMobj.Anoofreferenceformateforjournal().size();
		if (Anoofreferenceformateforjourna2>5 && Anoofreferenceformateforjourna2 < 8) {
			AexpectedTextsref.add(2, "Author Name 2");
			AexpectedTextsref.add(3, "Suffix 2");
		}if (Anoofreferenceformateforjourna2>7 && Anoofreferenceformateforjourna2 < 9) {
			AexpectedTextsref.add(2, "Author Name 2");
			AexpectedTextsref.add(3, "Suffix 2");
			AexpectedTextsref.add(4, "Author Name 3");
			AexpectedTextsref.add(5, "Suffix 3");
		}
		int Anoofreferenceformateforjournal01 = NReport_Book_POMobj.Anoofreferenceformateforjournal().size();

		for (int ReferenceTagList01 = 1; ReferenceTagList01 < Anoofreferenceformateforjournal01+1; ReferenceTagList01++) {
			List<WebElement> Areferenceformateforjournal = NReport_Book_POMobj.Areferenceformateforjournal(ReferenceTagList01);
			for (WebElement webElement : Areferenceformateforjournal) {
				String AactualText = webElement.getText();
				String expectedTextrefre = AexpectedTextsref.get(ReferenceTagList01-1);
				if (!AactualText.trim().equalsIgnoreCase(expectedTextrefre.trim())){
					//System.out.println("❌ Text mismatch at index " + ReferenceTagList01 + ": Expected \"" + expectedTextrefre + "\", but found \"" + AactualText + "\"");
					ReferenceText.fail("❌ Text mismatch at index " + ReferenceTagList01 + ": Expected \"" + expectedTextrefre + "\", but found \"" + AactualText + "\"");
					ReferenceText.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceText.pass("✅ Text match at index " + ReferenceTagList01 + ": \"" + AactualText + "\"");
				}
			}
		}
		List<String> expectedTextsref = new ArrayList<>(Arrays.asList(
//				"Etal",
//				"Book Title", "Edition",
//				"Publisher Loc", "Publisher Name", "Year" ,"Comment"
				));
        for (int i = 8; i < 9; i++) {
        	XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				expectedTextsref.add(cell.toString());
			}
		}
        wbook.close();
		int noofreferenceformateforjournal = NReport_Book_POMobj.noofreferenceformateforjournal().size();
		for (int ReferenceTagList02 = 1; ReferenceTagList02 < noofreferenceformateforjournal+1; ReferenceTagList02++) {
			List<WebElement> referenceformateforjournal = NReport_Book_POMobj.referenceformateforjournal(ReferenceTagList02);
			for (WebElement webElement : referenceformateforjournal) {
				String actualText = webElement.getText();
				String expectedTextrefre = expectedTextsref.get(ReferenceTagList02-1).trim();
				if (!actualText.equalsIgnoreCase(expectedTextrefre)) {
					ReferenceText.fail("❌ Text mismatch at index " + ReferenceTagList02 + ": Expected \"" + expectedTextrefre + "\", but found \"" + actualText + "\"");
					ReferenceText.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceText.pass("✅ Text match at index " + ReferenceTagList02 + ": \"" + actualText + "\"");
				}
			}
		}


		for (int bookaddorremove= 2; bookaddorremove < noofreferenceformateforjournal; bookaddorremove++) {
			List<WebElement> addtagorremove = NReport_Book_POMobj.addtagorremove(bookaddorremove);
			for (WebElement addtagorremove12 : addtagorremove) {
				String titleName = addtagorremove12.getAttribute("title");
				String tagName = addtagorremove12.getAttribute("tag-name");
				System.out.println(tagName+"     "+titleName);
				if (titleName.equalsIgnoreCase("Click to add.")) {
					addtagorremove12.click();
				} 
			}
		}

		int no_of_authorname = NReport_Book_POMobj.no_of_authorname().size();
		Thread.sleep(2000);
		if (no_of_authorname==1) {
			for (int i = 1; i < 3; i++) {
				NReport_Book_POMobj.add_moreauthor().click();
				ReferenceText.info("Add two authors");
			}
		}if (no_of_authorname==2) {
			NReport_Book_POMobj.add_moreauthor().click();
			ReferenceText.info("Add one authors");
		}

		//		Surname and Given Name delimeter(
		List<String> namedelimiter = new ArrayList<>(Arrays.asList(
//				" , ",
//				" , ",
//				" , "
				));
        for (int i = 9; i < 10; i++) {
        	XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				namedelimiter.add(cell.toString());
			}
		}
        wbook.close();
		int no_of_editing_box_Delimiter_person = NReport_Book_POMobj.no_of_editing_box_Delimiter_person().size();
		for (int Bookdelimiter = 1; Bookdelimiter < no_of_editing_box_Delimiter_person+1; Bookdelimiter++) {
			List<WebElement> editing_box_Delimiter_person = NReport_Book_POMobj.editing_box_Delimiter_person(Bookdelimiter);
			for (WebElement webElement : editing_box_Delimiter_person) {
				String actualText = webElement.getText().trim();
				System.out.println(actualText);
				String namedelimiter1 = namedelimiter.get(Bookdelimiter-1).trim();
				if (!actualText.equalsIgnoreCase(namedelimiter1)) {
					ReferenceText.fail("❌ Delimiter in the author group is mismatched. " + Bookdelimiter + ": Expected \"" + namedelimiter + "\", but found \"" + actualText + "\"");
					ReferenceText.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceText.pass("✅ Delimiter in the author group is matched. " + Bookdelimiter + ": \"" + actualText + "\"");
				}
			}
		}

		//		Common Delimeters

		NReport_Book_POMobj.SwitchToAdvance().click();
		Thread.sleep(2000);
		List<String> predefinedelimiter = new ArrayList<>(Arrays.asList(
//				".",".", ".",
//				":", ",", "."
				));
        for (int i = 10; i < 11; i++) {
        	XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				DataFormatter formatter = new DataFormatter();
				String value = formatter.formatCellValue(cell);
				predefinedelimiter.add(value.toString());
			}
		}
        wbook.close();
		int noofdelimiter = NReport_Book_POMobj.noofediting_box_Delimiter().size();
		for (int bookdelimiter2 = 1; bookdelimiter2 < noofdelimiter+1; bookdelimiter2++) {
			List<WebElement> editing_box_Delimiter = NReport_Book_POMobj.editing_box_Delimiter(bookdelimiter2);
			for (WebElement webElement : editing_box_Delimiter) {
				String actualText = webElement.getText().trim();
				System.out.println(actualText);
				String expectedTextrefre = predefinedelimiter.get(bookdelimiter2-1).trim();
				if (!actualText.equalsIgnoreCase(expectedTextrefre)) {
					//	                System.out.println("❌ Text mismatch at index " + delimiter + ": Expected \"" + expectedTextrefre + "\", but found \"" + actualText + "\"");
					ReferenceText.fail("❌ Text mismatch at index " + bookdelimiter2 + ": Expected \"" + expectedTextrefre + "\", but found \"" + actualText + "\"");
					ReferenceText.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

				} else {
					ReferenceText.pass("✅ Text match at index " + bookdelimiter2 + ": \"" + actualText + "\"");

					//	                System.out.println("✅ Text match at index " + delimiter + ": \"" + actualText + "\"");
				}
			}
		}

		//		ExtentTest TextInEditingBox = InsertReference.createNode("Insert the text input into the newly inserted tag.");

		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Book_POMobj.BookTitle());
		String BookTitle = NReport_Book_POMobj.BookTitle().getText();
		System.out.println("verication     ..."+BookTitle);
		if (BookTitle == null || BookTitle.trim().isEmpty()|| BookTitle.trim().equals("\u200C")) {
			NReport_Book_POMobj.BookTitle().sendKeys("Journal of Political Economy");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + BookTitle);
		}

		String year = NReport_Book_POMobj.Year().getText();
		System.out.println("verication     ..."+year);
		if (year == null || year.trim().isEmpty()|| year.trim().equals("\u200C")) {
			NReport_Book_POMobj.Year().sendKeys("2014");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + year);
		}

		String Edition = NReport_Book_POMobj.AddtextinEdition().getText();
		System.out.println("verication     ..."+Edition);
		if (Edition == null || Edition.trim().isEmpty()|| Edition.trim().equals("\u200C")) {
			NReport_Book_POMobj.AddtextinEdition().sendKeys("2nd Edition");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + Edition);
		}

		if (!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("APA7")&& !NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("AMA")) {
			Thread.sleep(2000);
			String PublisherLocation = NReport_Book_POMobj.AddtextinPublisherLocation().getText();
			System.out.println("verication     ..." + PublisherLocation);
			if (PublisherLocation == null || PublisherLocation.trim().isEmpty()
					|| PublisherLocation.trim().equals("\u200C")) {
				NReport_Book_POMobj.AddtextinPublisherLocation().sendKeys("New York");
				System.out.println("The input field is empty.");
			} else {
				System.out.println("The input field is filled with: " + PublisherLocation);
			} 
		}
		Thread.sleep(2000);

		String PublisherName = NReport_Book_POMobj.PublisherName().getText();
		System.out.println("verication     ..."+PublisherName);
		if (PublisherName == null || PublisherName.trim().isEmpty()|| PublisherName.trim().equals("\u200C")) {
			NReport_Book_POMobj.PublisherName().sendKeys("Thomas");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + PublisherName);
		}
		Thread.sleep(5000);
		
		for (int Booksurname = 1; Booksurname < 4; Booksurname++) {
			List<WebElement> input_surname = NReport_Book_POMobj.input_surname(Booksurname);
			for (WebElement webElement : input_surname) {
				String text = webElement.getText();
				if (text == null || text.trim().isEmpty()|| text.trim().equals("\u200C")) {
					webElement.sendKeys("Subash");
				} 
			}
		}
		for (int Bookgivennames = 1; Bookgivennames < 4; Bookgivennames++) {
			List<WebElement> input_givennames = NReport_Book_POMobj.input_givennames(Bookgivennames);
			for (WebElement webElement : input_givennames) {
				String text = webElement.getText();
				if (text == null || text.trim().isEmpty()|| text.trim().equals("\u200C")) {
					webElement.sendKeys("S");
				} 
			}
		}
		//				String Firstpage = NReport_Book_POMobj.FirstPage().getText();
		//				System.out.println("verication     ..."+Firstpage);
		//				if (Firstpage == null || Firstpage.trim().isEmpty()) {
		//					NReport_Book_POMobj.FirstPage().sendKeys("234");
		//					System.out.println("The input field is empty.");
		//				} else {
		//					System.out.println("The input field is filled with: " + Firstpage);
		//				}
		//				Thread.sleep(5000);
		//				
		//				executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Book_POMobj.LastPage());
		//
		//				String LastPage = NReport_Book_POMobj.LastPage().getText();
		//				System.out.println("verication     ..."+LastPage);
		//				if (LastPage == null || LastPage.trim().isEmpty()) {
		//					NReport_Book_POMobj.LastPage().sendKeys("764");
		//					System.out.println("The input field is empty.");
		//				} else {
		//					System.out.println("The input field is filled with: " + LastPage);


		ExtentTest GetTextinPreview = InsertReference.createNode("Verify that the editing box and the preview section match perfectly.");	


		for (int Booksurname = 1; Booksurname < 4; Booksurname++) {
			List<WebElement> input_surname = NReport_Book_POMobj.input_surname(Booksurname);
			List<WebElement> preview_surname = NReport_Book_POMobj.preview_surname(Booksurname);
			for (WebElement webElement1 : input_surname) {
				Booktext1 = webElement1.getText();
			}
			for (WebElement webElement2 : preview_surname) {
				Booktext2 = webElement2.getText();
			}
			if (Booktext1.trim().equals("\u200C")==(Booktext2.trim().equals("\u200C"))) {
				GetTextinPreview.pass("✅ Matched the surname " + Booksurname + ": " + Booktext1);
			} else {
				GetTextinPreview.fail("❌ MISMATCH the surname " + Booksurname + ": " + Booktext1 + " != " + Booktext2);
				GetTextinPreview.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		}
		for (int Bookgivennames = 1; Bookgivennames < 4; Bookgivennames++) {
			List<WebElement> input_givennames = NReport_Book_POMobj.input_givennames(Bookgivennames);
			List<WebElement> preview_givennames = NReport_Book_POMobj.preview_givennames(Bookgivennames);
			for (WebElement webElement1 : input_givennames) {
				Booktext3 = webElement1.getText();
			}
			for (WebElement webElement2 : preview_givennames) {
				Booktext4 = webElement2.getText();
			}
			if (Booktext4.trim().equals("\u200C")==Booktext2.trim().equals("\u200C")) {
				GetTextinPreview.pass("✅ Matched the surname " + Bookgivennames + ": " + Booktext3);
			} else {
				GetTextinPreview.fail("❌ MISMATCH the surname " + Bookgivennames + ": " + Booktext3 + " != " + Booktext4);
				GetTextinPreview.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		}
		String Previewyear = NReport_Book_POMobj.Previewyear().getText();
		String PreviewBooktitle = NReport_Book_POMobj.PreviewBooktitle().getText();
		String Previewedition = NReport_Book_POMobj.Previewedition().getText();
//		Previewpublisherlocation = NReport_Book_POMobj.Previewpublisherlocation().getText();
		String PreviewPublishername = NReport_Book_POMobj.PreviewPublishername().getText();
		
		if (!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("APA7")&& !NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("AMA")) {
			Previewpublisherlocation = NReport_Book_POMobj.Previewpublisherlocation().getText();
		}else {
			Previewpublisherlocation="dsd";
		}
		//				String Previewfirstpage = NReport_Book_POMobj.Previewfirstpage().getText();
		//				String PreviewLastpage = NReport_Book_POMobj.PreviewLastpage().getText();

		List<String> previewlist = new ArrayList<>(Arrays.asList(
				Previewyear,
				PreviewBooktitle,
				Previewedition,
				Previewpublisherlocation,
				PreviewPublishername
				//						Previewfirstpage, PreviewLastpage
				));

		String BookYearinput = NReport_Book_POMobj.Year().getText();
		String BookTitleinput = NReport_Book_POMobj.BookTitle().getText();
		String Editioninput = NReport_Book_POMobj.AddtextinEdition().getText();
//		String PublisherLocationinput = NReport_Book_POMobj.AddtextinPublisherLocation().getText();
		String PublisherNameinput = NReport_Book_POMobj.PublisherName().getText();
		//				String fpagepreviewinput = NReport_Book_POMobj.FirstPage().getText();
		//				String lpagepreviewinput = NReport_Book_POMobj.LastPage().getText();
		if (!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("APA7")&& !NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("AMA")) {
			PublisherLocationinput = NReport_Book_POMobj.AddtextinPublisherLocation().getText();
		}else {
			PublisherLocationinput="dsd";
		}

		List<String> inputlist = new ArrayList<>(Arrays.asList(
				BookYearinput,
				BookTitleinput,
				Editioninput,
				PublisherLocationinput,
				PublisherNameinput
				//						fpagepreviewinput, lpagepreviewinput
				));
		for (int i = 0; i < 5; i++) {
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
						NReport_Book_POMobj.delimiter()  // passed WebElement
				);
		int size1 = delimiters.size();
		List<String> previewdelimiter = new ArrayList<>(Arrays.asList(
//				" , ",
//				" and "
				));
        for (int i = 11; i < 12; i++) {
        	XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				previewdelimiter.add(cell.toString());
			}
		}
        wbook.close();
		for (int i = 0; i < size1; i++) {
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
						NReport_Book_POMobj.preview_box()  // passed WebElement
				);
		int size2 = delimiters2.size();
		for (String string : delimiters2) {
			System.out.println(string+ "  --new");
		}
		List<String> previewdelimiter1 = new ArrayList<>(Arrays.asList(
//				" . ", ". ",
//				" . ", " : ",
//				" , ", " . "
				));
        for (int i = 12; i < 13; i++) {
        	XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				previewdelimiter1.add(cell.toString());
			}
		}
        wbook.close();
		for (int i = 0; i < size2; i++) {
			String expectedTextrefre1 = delimiters2.get(i).trim();
			String actualText = previewdelimiter1.get(i).trim();
			if (!expectedTextrefre1.equalsIgnoreCase(actualText)) {
				GetTextinPreview.fail("❌ Delimiter is mismatched. " + i + ": Expected \"" + expectedTextrefre1 + "\", but found \"" + actualText + "\"");
				GetTextinPreview.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			} else {
				GetTextinPreview.pass("✅ Delimiter is matched.  " + i + ": \"" + actualText + "\"");
			}
		}
		sub1++;
		ash1 = sub1;
		GetTextinPreview.info("1233   -"+ash1);
		if (ash1<3){
			executor.executeScript("arguments[0].scrollIntoView(true);", NReport_Book_POMobj.previousbutton());
			NReport_Book_POMobj.previousbutton().click();		
		}if (ash1==3){
			Thread.sleep(2000);
			NReport_Book_POMobj.cancelpreview().click();
		}
	}



}

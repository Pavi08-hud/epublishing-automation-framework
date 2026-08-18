package nReport_Action;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.Nreport_Thesis_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;

public class Nreport_Thesis_Action extends NReport_Runner {

	Nreport_Thesis_POM Nreport_Thesis_POMobj= new Nreport_Thesis_POM();


	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	ExtentTest InsertReference = extent.createTest("Verify the Insert Reference functionality in the article");
	String Thesistext1;
	String Thesistext2;
	String Thesistext3;
	String Thesistext4;
	int ash4;
	int sub4;

	public void ReferenceDOI() throws InterruptedException, IOException {
		ExtentTest ReferenceDOI1 = InsertReference.createNode("Verify that the user can provide the DOI number.");
		Thread.sleep(2000);
		try {
			driver.switchTo().frame(Nreport_Thesis_POMobj.iframebodytext());
			Thread.sleep(2000);
			executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
			Thread.sleep(2000);
			executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_Thesis_POMobj.selectpara1());
			Thread.sleep(2000);
			Nreport_Thesis_POMobj.selectpara1().click();
			act.sendKeys(Keys.HOME).build().perform();
			driver.switchTo().defaultContent();
			ReferenceDOI1.pass("✅ The user can click the paragraph.");
		} catch (InterruptedException e) {
			ReferenceDOI1.fail("❌ The user cannot click the paragraph.  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			Nreport_Thesis_POMobj.Insertreferenceicon().click();
			ReferenceDOI1.pass("✅ The user can click the Insertreferenceicon");
		} catch (Exception e) {
			ReferenceDOI1.fail("❌ The user cannot click the Insertreferenceicon  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			Nreport_Thesis_POMobj.inputDOI().sendKeys("10.1002/9781119466642");
			ReferenceDOI1.pass("✅ The user can send the input to DOI/PubMed.");
		} catch (Exception e) {
			ReferenceDOI1.fail("❌ The user cannot send the input to DOI/PubMed.  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}//10.1016/j.jretconser.2021.102542
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_Thesis_POMobj.NextButton());
			Nreport_Thesis_POMobj.NextButton().click();
			ReferenceDOI1.pass("✅ The user can click the Next button.");
		} catch (Exception e) {
			ReferenceDOI1.fail("❌ The user cannot click the Next button.  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);

	}
	public void referencetext() throws InterruptedException {
		ExtentTest ReferenceDOI3 = InsertReference.createNode("Verify that the user can provide the Reference Text.");
		Thread.sleep(2000);
		try {
			Nreport_Thesis_POMobj.inputDOI().clear();
			Thread.sleep(2000);
			Nreport_Thesis_POMobj.RefText().sendKeys("Cohan S, Chen C, Baraban E, et al. MRI utility in the detection of disease activity in clinically stable patients with multiple sclerosis: a retrospective analysis of a community based cohort. BMC Neurol 2016; 16: 184.");
			ReferenceDOI3.pass("✅ Click the Reference Text and insert the Book reference format");

		} catch (Exception e) {
			ReferenceDOI3.fail("❌ The user clicks on the Reference Text but the Book reference format does not appear");

		}
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_Thesis_POMobj.NextButton());
			Nreport_Thesis_POMobj.NextButton().click();
			ReferenceDOI3.pass("✅ Click the Next Button");
		} catch (Exception e) {
			ReferenceDOI3.fail("❌ The Next button is not visible");
		}
	}
	public void manualtext() throws InterruptedException {
		ExtentTest ReferenceDOI4 = InsertReference.createNode("Verify that the user can provide the Reference Text.");
		Thread.sleep(2000);
		try {
			Nreport_Thesis_POMobj.inputDOI().clear();
			Thread.sleep(2000);
			Nreport_Thesis_POMobj.RefText().clear();
			Thread.sleep(2000);
			Select s1=new Select(Nreport_Thesis_POMobj.selectreftype());
			s1.selectByVisibleText(" Other ");
			ReferenceDOI4.pass("✅ Click the Reference Text and insert the Book reference format");

		} catch (Exception e) {
			ReferenceDOI4.fail("❌ The user clicks on the Reference Text but the Book reference format does not appear");

		}
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_Thesis_POMobj.NextButton());
			Nreport_Thesis_POMobj.NextButton().click();
			ReferenceDOI4.pass("✅ Click the Next Button");
		} catch (Exception e) {
			ReferenceDOI4.fail("❌ The Next button is not visible");
		}
	}
	public void thesis() throws InterruptedException, IOException {

		ExtentTest ReferenceText = InsertReference.createNode("Verify the Thesis Reference");
//		Thread.sleep(2000);
//		driver.switchTo().frame(Nreport_Thesis_POMobj.iframebodytext());
//		Thread.sleep(2000);
//		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
//		Thread.sleep(2000);
//		executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_Thesis_POMobj.selectpara1());
//		Thread.sleep(2000);
//
//		try {
//			Nreport_Thesis_POMobj.selectpara1().click();
//			ReferenceText.pass("✅ Select the random Paragraph in the Interface");
//		} catch (Exception e) {
//			ReferenceText.fail("❌ Random Paragraph has not been selected");
//		}
//		act.sendKeys(Keys.HOME).build().perform();
//		driver.switchTo().defaultContent();
//		Thread.sleep(2000);
//		try {
//			Nreport_Thesis_POMobj.InsertReferenceIcon().click();
//			ReferenceText.pass("✅ Select the Insert Reference Icon From the toolbar");
//		} catch (Exception e) {
//			ReferenceText.fail("❌ Clicking the icon does not open the Insert Reference dialog box.");
//		}
//		Thread.sleep(2000);
//		try {
//			Nreport_Thesis_POMobj.RefText().sendKeys("Deleixhe M, Beaton D and Wang Y (2018) Conflicts in common(s)? Radical democracy and the governance of the commons. Thesis Eleven 144(1): 59–79.");
//			ReferenceText.pass("✅ Click the Reference Text and insert the Thesis reference format");
//		} catch (Exception e) {
//			ReferenceText.fail("❌ The user clicks on the Reference Text but the Thesis reference format does not appear");
//		}
//		try {
//			Nreport_Thesis_POMobj.NextButton().click();
//			ReferenceText.pass("✅ Click the Next Button");
//		} catch (Exception e) {
//			ReferenceText.fail("❌ The Next button is not visible");
//		}
		Thread.sleep(2000);
		Nreport_Thesis_POMobj.ThesisRefType().click();
		try {
			Thread.sleep(2000);
			Nreport_Thesis_POMobj.okButton().click();
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		Select selectref=new Select(Nreport_Thesis_POMobj.ReferenceType());
		WebElement selectedreferencetype = selectref.getFirstSelectedOption();
		String selectedText = selectedreferencetype.getText();

		ReferenceText.info("Selected Option Text: " + selectedText);
		List<String> AexpectedTextsref = new ArrayList<>(Arrays.asList(
				"Author Name 1  ",
				"Suffix 1 ",
				"More Author ",
				"Collab "
				));
		int Anoofreferenceformateforjournal = Nreport_Thesis_POMobj.Anoofreferenceformateforjournal().size();
		if (Anoofreferenceformateforjournal>5 && Anoofreferenceformateforjournal < 8) {
			AexpectedTextsref.add(2, "Author Name 2  ");
			AexpectedTextsref.add(3, "Suffix 2 ");
		}if (Anoofreferenceformateforjournal>7 && Anoofreferenceformateforjournal < 9) {
			AexpectedTextsref.add(2, "Author Name 2  ");
			AexpectedTextsref.add(3, "Suffix 2 ");
			AexpectedTextsref.add(4, "Author Name 3  ");
			AexpectedTextsref.add(5, "Suffix 3 ");
		}

		int Anoofreferenceformateforjournal01 = Nreport_Thesis_POMobj.Anoofreferenceformateforjournal().size();
		for (int ThesisType = 1; ThesisType < Anoofreferenceformateforjournal01+1; ThesisType++) {
			List<WebElement> Areferenceformateforjournal = Nreport_Thesis_POMobj.Areferenceformateforjournal(ThesisType);
			for (WebElement webElement : Areferenceformateforjournal) {
				String AactualText = webElement.getText();
				String expectedTextrefre = AexpectedTextsref.get(ThesisType-1);
				if (!AactualText.trim().equalsIgnoreCase(expectedTextrefre.trim())) {
					ReferenceText.fail("❌ Text mismatch at index " + ThesisType + ": Expected \"" + expectedTextrefre + "\", but found \"" + AactualText + "\"");
					ReferenceText.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceText.pass("✅ Text match at index " + ThesisType + ": \"" + AactualText + "\"");
				}
			}
		}

		List<String> expectedTextsref = Arrays.asList(
				"Etal",
				"Thesis Title", "Thesis", "Institution", "Location", "Year"
				);

		int noofreferenceformateforjournal = Nreport_Thesis_POMobj.noofreferenceformateforjournal().size();

		for (int ThesisTagList = 1; ThesisTagList < noofreferenceformateforjournal+1; ThesisTagList++) {
			List<WebElement> referenceformateforjournal = Nreport_Thesis_POMobj.referenceformateforjournal(ThesisTagList);
			for (WebElement webElement : referenceformateforjournal) {
				String actualText = webElement.getText();
				String expectedTextrefre = expectedTextsref.get(ThesisTagList-1).trim();
				if (!actualText.equalsIgnoreCase(expectedTextrefre)) {
					ReferenceText.fail("❌ Text mismatch at index " + ThesisTagList + ": Expected \"" + expectedTextrefre + "\", but found \"" + actualText + "\"");
					ReferenceText.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceText.pass("✅ Text match at index " + ThesisTagList + ": \"" + actualText + "\"");
				}
			}
		}


		int no_of_authorname = Nreport_Thesis_POMobj.no_of_authorname().size();
		Thread.sleep(2000);
		if (no_of_authorname==1) {
			for (int i = 1; i < 3; i++) {
				Nreport_Thesis_POMobj.add_moreauthor().click();
				ReferenceText.info("Add two authors");
			}
		}if (no_of_authorname==2) {
			Nreport_Thesis_POMobj.add_moreauthor().click();
			ReferenceText.info("Add one authors");
		}

		for (int Thesisaddorremove= 1; Thesisaddorremove < noofreferenceformateforjournal; Thesisaddorremove++) {
			List<WebElement> addtagorremove = Nreport_Thesis_POMobj.addtagorremove(Thesisaddorremove);
			for (WebElement addtagorremove12 : addtagorremove) {
				String titleName = addtagorremove12.getAttribute("title");
				String tagName = addtagorremove12.getAttribute("tag-name");
				System.out.println(tagName+"     "+titleName);
				if (titleName.equalsIgnoreCase("Click to add.")) {
					addtagorremove12.click();
				}
			}
		}



		//		Surname and Given Name delimeter(

		List<String> namedelimiter = Arrays.asList(
				", ",",",
				","
				);

		int no_of_editing_box_Delimiter_person = Nreport_Thesis_POMobj.no_of_editing_box_Delimiter_person().size();

		for (int Thesisdelimiter = 1; Thesisdelimiter < no_of_editing_box_Delimiter_person+1; Thesisdelimiter++) {
			List<WebElement> editing_box_Delimiter_person = Nreport_Thesis_POMobj.editing_box_Delimiter_person(Thesisdelimiter);
			for (WebElement webElement : editing_box_Delimiter_person) {
				String actualText = webElement.getText().trim();
				System.out.println(actualText);
				String namedelimiter1 = namedelimiter.get(Thesisdelimiter-1).trim();
				if (!actualText.equalsIgnoreCase(namedelimiter1)) {
					ReferenceText.fail("❌ Delimiter in the author group is mismatched. " + Thesisdelimiter + ": Expected \"" + namedelimiter + "\", but found \"" + actualText + "\"");
					ReferenceText.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceText.pass("✅ Delimiter in the author group is matched. " + Thesisdelimiter + ": \"" + actualText + "\"");
				}

			}

		}

		//		Common Delimeters

		Nreport_Thesis_POMobj.SwitchToAdvance().click();
		Thread.sleep(2000);
		List<String> predefinedelimiter = Arrays.asList(
				".",".", ".",
				".",".","."
				);

		int noofdelimiter = Nreport_Thesis_POMobj.noofediting_box_Delimiter().size();
		for (int Thesisdelimiter02 = 1; Thesisdelimiter02 < noofdelimiter+1; Thesisdelimiter02++) {
			List<WebElement> editing_box_Delimiter = Nreport_Thesis_POMobj.editing_box_Delimiter(Thesisdelimiter02);
			for (WebElement webElement : editing_box_Delimiter) {
				String actualText = webElement.getText().trim();
				System.out.println(actualText);
				String expectedTextrefre = predefinedelimiter.get(Thesisdelimiter02-1).trim();
				if (!actualText.equalsIgnoreCase(expectedTextrefre)) {
					//	                System.out.println("❌ Text mismatch at index " + delimiter + ": Expected \"" + expectedTextrefre + "\", but found \"" + actualText + "\"");
					ReferenceText.fail("❌ Text mismatch at index " + Thesisdelimiter02 + ": Expected \"" + expectedTextrefre + "\", but found \"" + actualText + "\"");
					ReferenceText.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));

				} else {
					ReferenceText.pass("✅ Text match at index " + Thesisdelimiter02 + ": \"" + actualText + "\"");

					//	                System.out.println("✅ Text match at index " + delimiter + ": \"" + actualText + "\"");
				}
			}
		}

		executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_Thesis_POMobj.ThesisTitle());
		String etal = Nreport_Thesis_POMobj.Etal().getText();
		System.out.println("verication     ..."+etal);
		if (etal == null || etal.trim().isEmpty()|| etal.trim().equals("\u200C")) {
			Nreport_Thesis_POMobj.Etal().sendKeys("Et al");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + etal);
		}

		String ThesisTitle = Nreport_Thesis_POMobj.ThesisTitle().getText();
		System.out.println("verication     ..."+ThesisTitle);
		if (ThesisTitle == null || ThesisTitle.trim().isEmpty()|| ThesisTitle.trim().equals("\u200C")) {
			Nreport_Thesis_POMobj.ThesisTitle().sendKeys("Herstory if caught by the camera’s eye”: Photographers of Oregon’s lesbian lands");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + ThesisTitle);
		}

		String Thesis = Nreport_Thesis_POMobj.Thesis().getText();
		System.out.println("verication     ..."+Thesis);
		if (Thesis == null || Thesis.trim().isEmpty()|| Thesis.trim().equals("\u200C")) {
			Nreport_Thesis_POMobj.Thesis().sendKeys("MA thesis");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + Thesis);
		}

		String Institution = Nreport_Thesis_POMobj.Institution().getText();
		System.out.println("verication     ..."+Institution);
		if (Institution == null || Institution.trim().isEmpty()|| Institution.trim().equals("\u200C")) {
			Nreport_Thesis_POMobj.Institution().sendKeys("University of Oregon");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + Institution);
		}

		String Location = Nreport_Thesis_POMobj.Location().getText();
		System.out.println("verication     ..."+Location);
		if (Location == null || Location.trim().isEmpty()|| Location.trim().equals("\u200C")) {
			Nreport_Thesis_POMobj.Location().sendKeys("USA");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + Location);
		}

		String year = Nreport_Thesis_POMobj.Year().getText();
		System.out.println("verication     ..."+year);
		if (year == null || year.trim().isEmpty()|| year.trim().equals("\u200C")) {
			Nreport_Thesis_POMobj.Year().sendKeys("2020");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + year);
		}


		Thread.sleep(5000);
		for (int Thesissurname = 1; Thesissurname < 4; Thesissurname++) {
			List<WebElement> input_surname = Nreport_Thesis_POMobj.input_surname(Thesissurname);
			for (WebElement webElement : input_surname) {
				String text = webElement.getText();
				if (text == null || text.trim().isEmpty()|| text.trim().equals("\u200C")) {
					webElement.sendKeys("Richard");
				}
			}
		}
		for (int Thesisgivennames = 1; Thesisgivennames < 4; Thesisgivennames++) {
			List<WebElement> input_givennames = Nreport_Thesis_POMobj.input_givennames(Thesisgivennames);
			for (WebElement webElement : input_givennames) {
				String text = webElement.getText();
				if (text == null || text.trim().isEmpty()|| text.trim().equals("\u200C")) {
					webElement.sendKeys("R");
				}
			}
		}


		ExtentTest GetTextinPreview = InsertReference.createNode("Verify that the editing box and the preview section match perfectly.");	


		for (int Thesissurname = 1; Thesissurname < 4; Thesissurname++) {
			List<WebElement> input_surname = Nreport_Thesis_POMobj.input_surname(Thesissurname);
			List<WebElement> preview_surname = Nreport_Thesis_POMobj.preview_surname(Thesissurname);
			for (WebElement webElement1 : input_surname) {
				Thesistext1 = webElement1.getText();
			}
			for (WebElement webElement2 : preview_surname) {
				Thesistext2 = webElement2.getText();
			}
			if (Thesistext1.trim().equals("\u200C")==(Thesistext2.trim().equals("\u200C"))) {
				GetTextinPreview.pass("✅ Matched the surname " + Thesissurname + ": " + Thesistext1);
			} else {
				GetTextinPreview.fail("❌ MISMATCH the surname " + Thesissurname + ": " + Thesistext1 + " != " + Thesistext2);
				GetTextinPreview.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		}
		for (int Thesisgivennames = 1; Thesisgivennames < 4; Thesisgivennames++) {
			List<WebElement> input_givennames = Nreport_Thesis_POMobj.input_givennames(Thesisgivennames);
			List<WebElement> preview_givennames = Nreport_Thesis_POMobj.preview_givennames(Thesisgivennames);
			for (WebElement webElement1 : input_givennames) {
				Thesistext3 = webElement1.getText();
			}
			for (WebElement webElement2 : preview_givennames) {
				Thesistext4 = webElement2.getText();
			}
			if (Thesistext4.trim().equals("\u200C")==Thesistext2.trim().equals("\u200C")) {
				GetTextinPreview.pass("✅ Matched the surname " + Thesisgivennames + ": " + Thesistext3);
			} else {
				GetTextinPreview.fail("❌ MISMATCH the surname " + Thesisgivennames + ": " + Thesistext3 + " != " + Thesistext4);
				GetTextinPreview.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		}

		String PreviewEtal = Nreport_Thesis_POMobj.PreviewEtal().getText();
		String PreviewThesisTitle = Nreport_Thesis_POMobj.PreviewThesisTitle().getText();
		String Previewthesis = Nreport_Thesis_POMobj.Previewthesis().getText();
		String Previewinstitution = Nreport_Thesis_POMobj.Previewinstitution().getText();
		String Previewlocation = Nreport_Thesis_POMobj.Previewlocation().getText();
		String Previewyear = Nreport_Thesis_POMobj.Previewyear().getText();

		List<String> previewlist = new ArrayList<>(Arrays.asList(
				PreviewEtal,
				PreviewThesisTitle,
				Previewthesis,
				Previewinstitution,
				Previewlocation,
				Previewyear		
				));

		String Etalinput = Nreport_Thesis_POMobj.Etal().getText();
		String ThesisTitleinput = Nreport_Thesis_POMobj.ThesisTitle().getText();
		String Thesisinput = Nreport_Thesis_POMobj.Thesis().getText();
		String Institutioninput = Nreport_Thesis_POMobj.Institution().getText();
		String Locationinput = Nreport_Thesis_POMobj.Location().getText();
		String Yearinput = Nreport_Thesis_POMobj.Year().getText();




		List<String> inputlist = new ArrayList<>(Arrays.asList(
				Etalinput,
				ThesisTitleinput,
				Thesisinput,
				Institutioninput,
				Locationinput,
				Yearinput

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
						Nreport_Thesis_POMobj.delimiter()  // passed WebElement
				);

		List<String> previewdelimiter = new ArrayList<>(Arrays.asList(
				" , ",
				" and "
				));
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
						Nreport_Thesis_POMobj.preview_box()  // passed WebElement
				);

		for (String string : delimiters2) {
			System.out.println(string+ "  --new");
		}
		List<String> previewdelimiter1 = new ArrayList<>(Arrays.asList(
				" . ", ". ",
				" . "," "
				));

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
		sub4++;
		ash4 = sub4;
		GetTextinPreview.info("1233   -"+ash4);
		if (ash4<3) {
			executor.executeScript("arguments[0].scrollIntoView(true);", Nreport_Thesis_POMobj.previousbutton());
			Nreport_Thesis_POMobj.previousbutton().click();		
		}if (ash4==3) {
			Thread.sleep(2000);
			Nreport_Thesis_POMobj.cancelpreview().click();
		}
	}

}

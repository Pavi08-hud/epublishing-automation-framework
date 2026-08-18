package nReport_Action;

import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.NReport_Other_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.NReport_TestInputManager;
import nReport_Utility.ScreenshotUtils;

public class NReport_Other_Action extends NReport_Runner{

	NReport_Other_POM NReport_Other_POMobj= new NReport_Other_POM();
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	NReport_TestInputManager NReport_TestInputManagerobj=new NReport_TestInputManager();
	ExtentTest InsertReference = extent.createTest("Verify that the Other reference");
	String Othertext1;
	String Othertext2;
	String Othertext3;

	String Othertext4;
	int ash3;
	int sub3;

	public void ReferenceDOI() throws InterruptedException, IOException {
		ExtentTest ReferenceDOI1 = InsertReference.createNode("Verify that the user can provide the DOI number for other.");
		Thread.sleep(2000);
		try {
			driver.switchTo().frame(NReport_Other_POMobj.iframebodytext());
			Thread.sleep(2000);
			executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
			Thread.sleep(2000);
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Other_POMobj.selectpara1());
			Thread.sleep(2000);
			NReport_Other_POMobj.selectpara1().click();
			act.sendKeys(Keys.HOME).build().perform();
			driver.switchTo().defaultContent();
			ReferenceDOI1.pass("✅ The user can click the paragraph.");
		} catch (InterruptedException e) {
			ReferenceDOI1.fail("❌ The user cannot click the paragraph.  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_Other_POMobj.Insertreferenceicon().click();
			ReferenceDOI1.pass("✅ The user can click the Insertreferenceicon");
		} catch (Exception e) {
			ReferenceDOI1.fail("❌ The user cannot click the Insertreferenceicon  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			NReport_Other_POMobj.inputDOI().sendKeys("10.1002/9781119466642");
			ReferenceDOI1.pass("✅ The user can send the input to DOI/PubMed.");
		} catch (Exception e) {
			ReferenceDOI1.fail("❌ The user cannot send the input to DOI/PubMed.  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}//10.1016/j.jretconser.2021.102542
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Other_POMobj.NextButton());
			NReport_Other_POMobj.NextButton().click();
			ReferenceDOI1.pass("✅ The user can click the Next button.");
		} catch (Exception e) {
			ReferenceDOI1.fail("❌ The user cannot click the Next button.  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);

	}
	public void referencetext() throws InterruptedException {
		ExtentTest ReferenceDOI3 = InsertReference.createNode("Verify that the user can provide the Reference Text for other.");
		Thread.sleep(2000);
		try {
			NReport_Other_POMobj.inputDOI().clear();
			Thread.sleep(2000);
			NReport_Other_POMobj.RefText().sendKeys("Cohan S, Chen C, Baraban E, et al. MRI utility in the detection of disease activity in clinically stable patients with multiple sclerosis: a retrospective analysis of a community based cohort. BMC Neurol 2016; 16: 184.");
			ReferenceDOI3.pass("✅ Click the Reference Text and insert the Book reference format");

		} catch (Exception e) {
			ReferenceDOI3.fail("❌ The user clicks on the Reference Text but the Book reference format does not appear");

		}
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Other_POMobj.NextButton());
			NReport_Other_POMobj.NextButton().click();
			ReferenceDOI3.pass("✅ Click the Next Button");
		} catch (Exception e) {
			ReferenceDOI3.fail("❌ The Next button is not visible");
		}
	}
	public void manualtext() throws InterruptedException {
		ExtentTest ReferenceDOI4 = InsertReference.createNode("Verify that the user can provide the Reference Text for other.");
		Thread.sleep(2000);
		try {
			NReport_Other_POMobj.inputDOI().clear();
			Thread.sleep(2000);
			NReport_Other_POMobj.RefText().clear();
			Thread.sleep(2000);
			Select s1=new Select(NReport_Other_POMobj.selectreftype());
			s1.selectByVisibleText(" Other ");
			ReferenceDOI4.pass("✅ Click the Reference Text and insert the Book reference format");

		} catch (Exception e) {
			ReferenceDOI4.fail("❌ The user clicks on the Reference Text but the Book reference format does not appear");

		}
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Other_POMobj.NextButton());
			NReport_Other_POMobj.NextButton().click();
			ReferenceDOI4.pass("✅ Click the Next Button");
		} catch (Exception e) {
			ReferenceDOI4.fail("❌ The Next button is not visible");
		}
	}
	public void ReferenceText() throws InterruptedException, IOException {

		ExtentTest ReferenceText = InsertReference.createNode("Verify the Other Reference");
		Thread.sleep(2000);
		//		NReport_Other_POMobj.OtherkRefType().click();
		Select selectref=new Select(NReport_Other_POMobj.ReferenceType());
		selectref.selectByVisibleText(" Other ");
		Thread.sleep(2000);
		if (!NReport_Other_POMobj.okButtonlist().isEmpty() && NReport_Other_POMobj.okButtonlist().get(0).isDisplayed()) {
			NReport_Other_POMobj.okButtonlist().get(0).click();
		}
		Thread.sleep(1000);
		if (!NReport_Other_POMobj.okButtonlist().isEmpty() && NReport_Other_POMobj.okButtonlist().get(0).isDisplayed()) {
			NReport_Other_POMobj.okButtonlist().get(0).click();
		}
		Thread.sleep(3000);
		//		Select selectref2=new Select(NReport_Other_POMobj.ReferenceType());
		//		WebElement selectedreferencetype = selectref2.getFirstSelectedOption();

		//		String selectedText = selectedreferencetype.getText();

		//		ReferenceText.info("Selected Option Text: " + selectedText);

		List<String> AexpectedTextsref = new ArrayList<>(Arrays.asList(
				"Author Name 1  ",
				"Suffix 1 ",
				"More Author ",
				"Collab "
				));
		int Anoofreferenceformateforjournal = NReport_Other_POMobj.Anoofreferenceformateforjournal().size();
		if (Anoofreferenceformateforjournal>8) {
			for (int ReferenceTagList = Anoofreferenceformateforjournal-3; ReferenceTagList >= 7; ReferenceTagList -= 2) {
				List<WebElement> Areferenceformateforjournal = NReport_Other_POMobj.Anoofreferenceformateforjournal1(ReferenceTagList);
				for (WebElement webElement : Areferenceformateforjournal) {
					webElement.click();
					Thread.sleep(2000);
					robot.keyPress(KeyEvent.VK_ENTER);
					robot.keyRelease(KeyEvent.VK_ENTER);
					Thread.sleep(2000);
				}
			}
		}
		int Anoofreferenceformateforjournal2 = NReport_Other_POMobj.Anoofreferenceformateforjournal().size();
		if (Anoofreferenceformateforjournal2>5 && Anoofreferenceformateforjournal2 < 8) {
			AexpectedTextsref.add(2, "Author Name 2");
			AexpectedTextsref.add(3, "Suffix 2");
		}if (Anoofreferenceformateforjournal2>7 && Anoofreferenceformateforjournal2 < 9) {
			AexpectedTextsref.add(2, "Author Name 2");
			AexpectedTextsref.add(3, "Suffix 2");
			AexpectedTextsref.add(4, "Author Name 3");
			AexpectedTextsref.add(5, "Suffix 3");
		}
		int Anoofreferenceformateforjournal01 = NReport_Other_POMobj.Anoofreferenceformateforjournal().size();
		for (int ReferenceTypeTagList04 = 1; ReferenceTypeTagList04 < Anoofreferenceformateforjournal01+1; ReferenceTypeTagList04++) {
			List<WebElement> Areferenceformateforjournal = NReport_Other_POMobj.Areferenceformateforjournal(ReferenceTypeTagList04);
			for (WebElement webElement : Areferenceformateforjournal) {
				String AactualText = webElement.getText();
				String expectedTextrefre = AexpectedTextsref.get(ReferenceTypeTagList04-1);
				if (!AactualText.trim().equalsIgnoreCase(expectedTextrefre.trim())) {
					ReferenceText.fail("❌ Text mismatch at index " + ReferenceTypeTagList04 + ": Expected \"" + expectedTextrefre + "\", but found \"" + AactualText + "\"");
					ReferenceText.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceText.pass("✅ Text match at index " + ReferenceTypeTagList04 + ": \"" + AactualText + "\"");
				}
			}
		}
		List<String> expectedTextsref = new ArrayList<>(Arrays.asList(
				//				"Etal",
				//				"Other Info",
				//				"Year"
				));
		for (int i = 22; i < 23; i++) {
			XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				expectedTextsref.add(cell.toString());
			}
		}
		wbook.close();
		int noofreferenceformateforjournal = NReport_Other_POMobj.noofreferenceformateforjournal().size();
		for (int ReferenceTagList04 = 1; ReferenceTagList04 < noofreferenceformateforjournal+1; ReferenceTagList04++) {
			List<WebElement> referenceformateforjournal = NReport_Other_POMobj.referenceformateforjournal(ReferenceTagList04);
			for (WebElement webElement : referenceformateforjournal) {
				String actualText = webElement.getText();
				String expectedTextrefre = expectedTextsref.get(ReferenceTagList04-1).trim();
				if (!actualText.equalsIgnoreCase(expectedTextrefre)) {
					ReferenceText.fail("❌ Text mismatch at index " + ReferenceTagList04 + ": Expected \"" + expectedTextrefre + "\", but found \"" + actualText + "\"");
					ReferenceText.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceText.pass("✅ Text match at index " + ReferenceTagList04 + ": \"" + actualText + "\"");
				}
			}
		}
		int no_of_authorname = NReport_Other_POMobj.no_of_authorname().size();
		Thread.sleep(2000);
		if (no_of_authorname==4) {
			for (int i = 1; i < 3; i++) {
				NReport_Other_POMobj.add_moreauthor().click();
				ReferenceText.info("Add two authors");
			}
		}if (no_of_authorname==6) {
			NReport_Other_POMobj.add_moreauthor().click();
			ReferenceText.info("Add one authors");
		}


		for (int Otheraddareremove= 1; Otheraddareremove < noofreferenceformateforjournal+1; Otheraddareremove++) {
			List<WebElement> addtagorremove = NReport_Other_POMobj.addtagorremove(Otheraddareremove);
			for (WebElement addtagorremove12 : addtagorremove) {
				String titleName = addtagorremove12.getAttribute("title");
				String tagName = addtagorremove12.getAttribute("tag-name");
				if (NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("Vancouver")) {
					if (titleName.equalsIgnoreCase("Click to add.")) {
						addtagorremove12.click();
						ReferenceText.info(tagName+" - "+"Element is not filled");
					}
				}else {
					if (Otheraddareremove != 1 && titleName.equalsIgnoreCase("Click to add.")) {
						addtagorremove12.click();
						ReferenceText.info(tagName+" - "+"Element is not filled");
					}
				}
			}
		}
		//Surname and Given Name delimeter(
		List<String> namedelimiter = new ArrayList<>(Arrays.asList(
				//				", ",
				//				" , "," , "
				));
		for (int i = 23; i < 24; i++) {
			XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				namedelimiter.add(cell.toString());
			}
		}
		wbook.close();
		int no_of_editing_box_Delimiter_person = NReport_Other_POMobj.no_of_editing_box_Delimiter_person().size();
		for (int Otherdelimiter = 1; Otherdelimiter < no_of_editing_box_Delimiter_person+1; Otherdelimiter++) {
			List<WebElement> editing_box_Delimiter_person = NReport_Other_POMobj.editing_box_Delimiter_person(Otherdelimiter);
			for (WebElement webElement : editing_box_Delimiter_person) {
				String actualText = webElement.getText().trim();
				System.out.println(actualText);
				String namedelimiter1 = namedelimiter.get(Otherdelimiter-1).trim();
				if (!actualText.equalsIgnoreCase(namedelimiter1)) {
					ReferenceText.fail("❌ Delimiter in the author group is mismatched. " + Otherdelimiter + ": Expected \"" + namedelimiter + "\", but found \"" + actualText + "\"");
					ReferenceText.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceText.pass("✅ Delimiter in the author group is matched. " + Otherdelimiter + ": \"" + actualText + "\"");
				}
			}
		}

		//		Common Delimeters
		NReport_Other_POMobj.SwitchToAdvance().click();
		Thread.sleep(2000);
		List<String> predefinedelimiter = new ArrayList<>(Arrays.asList(
				//				".",".","."
				));
		for (int i = 24; i < 25; i++) {
			XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				predefinedelimiter.add(cell.toString());
			}
		}
		wbook.close();
		int noofdelimiter = NReport_Other_POMobj.noofediting_box_Delimiter().size();
		for (int Otherdelimiter02 = 1; Otherdelimiter02 < noofdelimiter+1; Otherdelimiter02++) {
			List<WebElement> editing_box_Delimiter = NReport_Other_POMobj.editing_box_Delimiter(Otherdelimiter02);
			for (WebElement webElement : editing_box_Delimiter) {
				String actualText = webElement.getText().trim();
				System.out.println(actualText);
				String expectedTextrefre = predefinedelimiter.get(Otherdelimiter02-1).trim();
				if (!actualText.equalsIgnoreCase(expectedTextrefre)) {
					//	                System.out.println("❌ Text mismatch at index " + delimiter + ": Expected \"" + expectedTextrefre + "\", but found \"" + actualText + "\"");
					ReferenceText.fail("❌ Text mismatch at index " + Otherdelimiter02 + ": Expected \"" + expectedTextrefre + "\", but found \"" + actualText + "\"");
					ReferenceText.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceText.pass("✅ Text match at index " + Otherdelimiter02 + ": \"" + actualText + "\"");
				}
			}
		}

		executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Other_POMobj.OtherInfo());
		String OtherInfo = NReport_Other_POMobj.OtherInfo().getText();
		System.out.println("verication     ..."+OtherInfo);
		if (OtherInfo == null || OtherInfo.trim().isEmpty()|| OtherInfo.trim().equals("\u200C")) {
			NReport_Other_POMobj.OtherInfo().sendKeys("Joins and meets in the structure of ceers");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + OtherInfo);
		}
		if (!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("APA7")&&!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("AMA")&&!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("Harvard")&&!NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("Chicago")) {
			String etalinput = NReport_Other_POMobj.etalinput().getText();
			System.out.println("verication     ..." + etalinput);
			if (etalinput == null || etalinput.trim().isEmpty() || etalinput.trim().equals("\u200C")) {
				NReport_Other_POMobj.etalinput().sendKeys("2019");
				System.out.println("The input field is empty.");
			} else {
				System.out.println("The input field is filled with: " + etalinput);
			} 
		}
		String year = NReport_Other_POMobj.OtheRefYear().getText();
		System.out.println("verication     ..."+year);
		if (year == null || year.trim().isEmpty()|| year.trim().equals("\u200C")) {
			NReport_Other_POMobj.OtheRefYear().sendKeys("2019");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + year);
		}


		Thread.sleep(5000);
		for (int Othersurname = 1; Othersurname < 4; Othersurname++) {
			List<WebElement> input_surname = NReport_Other_POMobj.input_surname(Othersurname);
			for (WebElement webElement : input_surname) {
				String text = webElement.getText();
				if (text == null || text.trim().isEmpty()|| text.trim().equals("\u200C")) {
					webElement.sendKeys("Subash");
				}
			}
		}
		for (int Othergivennames = 1; Othergivennames < 4; Othergivennames++) {
			List<WebElement> input_givennames = NReport_Other_POMobj.input_givennames(Othergivennames);
			for (WebElement webElement : input_givennames) {
				String text = webElement.getText();
				if (text == null || text.trim().isEmpty()|| text.trim().equals("\u200C")) {
					webElement.sendKeys("S");
				}
			}
		}

		ExtentTest GetTextinPreview = InsertReference.createNode("Verify that the editing box and the preview section match perfectly.");	


		for (int Othersurname = 1; Othersurname < 4; Othersurname++) {
			List<WebElement> input_surname = NReport_Other_POMobj.input_surname(Othersurname);
			List<WebElement> preview_surname = NReport_Other_POMobj.preview_surname(Othersurname);
			for (WebElement webElement1 : input_surname) {
				Othertext1 = webElement1.getText();
			}
			for (WebElement webElement2 : preview_surname) {
				Othertext2 = webElement2.getText();
			}
			if (Othertext1.trim().equals("\u200C")==(Othertext2.trim().equals("\u200C"))) {
				GetTextinPreview.pass("✅ Matched the surname " + Othersurname + ": " + Othertext1);
			} else {
				GetTextinPreview.fail("❌ MISMATCH the surname " + Othersurname + ": " + Othertext1 + " != " + Othertext2);
				GetTextinPreview.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		}
		for (int Othergivennames = 1; Othergivennames < 4; Othergivennames++) {
			List<WebElement> input_givennames = NReport_Other_POMobj.input_givennames(Othergivennames);
			List<WebElement> preview_givennames = NReport_Other_POMobj.preview_givennames(Othergivennames);
			for (WebElement webElement1 : input_givennames) {
				Othertext3 = webElement1.getText();
			}
			for (WebElement webElement2 : preview_givennames) {
				Othertext4 = webElement2.getText();
			}
			if (Othertext4.trim().equals("\u200C")==Othertext2.trim().equals("\u200C")) {
				GetTextinPreview.pass("✅ Matched the surname " + Othergivennames + ": " + Othertext3);
			} else {
				GetTextinPreview.fail("❌ MISMATCH the surname " + Othergivennames + ": " + Othertext3 + " != " + Othertext4);
				GetTextinPreview.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		}

		String PreviewOtherInfo = NReport_Other_POMobj.PreviewOtherInfo().getText();
		String Previewyear = NReport_Other_POMobj.Previewyear().getText();

		List<String> previewlist = new ArrayList<>(Arrays.asList(
				PreviewOtherInfo,
				Previewyear		
				));

		String OtherInfoinput = NReport_Other_POMobj.OtherInfo().getText();
		String OtheRefYearinput = NReport_Other_POMobj.OtheRefYear().getText();


		List<String> inputlist = new ArrayList<>(Arrays.asList(
				OtherInfoinput,
				OtheRefYearinput

				));
		for (int i = 0; i < 2; i++) {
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
						NReport_Other_POMobj.delimiter()  // passed WebElement
				);
		int size1 = delimiters.size();
		List<String> previewdelimiter = new ArrayList<>(Arrays.asList(
				//				" , ",
				//				" and "
				));
		for (int i = 25; i < 26; i++) {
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
						NReport_Other_POMobj.preview_box()  // passed WebElement
				);
		int size2 = delimiters2.size();
		for (String string : delimiters2) {
			System.out.println(string+ "  --new");
		}
		List<String> previewdelimiter1 = new ArrayList<>(Arrays.asList(
				//				" . ", ". ",
				//				" . "
				));
		for (int i = 26; i < 27; i++) {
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
		sub3++;
		ash3 = sub3;
		GetTextinPreview.info("1233   -"+ash3);
		if (ash3<3) {
			executor.executeScript("arguments[0].scrollIntoView(true);", NReport_Other_POMobj.previousbutton());
			NReport_Other_POMobj.previousbutton().click();	
		}if (ash3==3) {
			Thread.sleep(2000);
			NReport_Other_POMobj.cancelpreview().click();
		}
	}

}

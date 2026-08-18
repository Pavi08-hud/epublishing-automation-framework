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

import nReport_POM.Nreport_ReferenceDOI_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.NReport_TestInputManager;
import nReport_Utility.ScreenshotUtils;

public class Nreport_ReferenceDOI_Action extends NReport_Runner{

	Nreport_ReferenceDOI_POM Nreport_ReferenceDOI_POMobj=new Nreport_ReferenceDOI_POM();
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();
	NReport_TestInputManager NReport_TestInputManagerobj=new NReport_TestInputManager();
	ExtentTest ReferenceDOI = extent.createTest("Verify that the Journal reference");

	String text2;
	String text1;
	String text3;
	String text4;
	int ash;
	int sub;


	public void ReferenceDOI() throws InterruptedException, IOException {
		ExtentTest ReferenceDOI1 = ReferenceDOI.createNode("Verify that the user can provide the DOI number for journal.");
		Thread.sleep(2000);
		try {
			driver.switchTo().frame(Nreport_ReferenceDOI_POMobj.iframebodytext());
			Thread.sleep(2000);
			executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
			Thread.sleep(2000);
			executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_ReferenceDOI_POMobj.selectpara1());
			Thread.sleep(2000);
			Nreport_ReferenceDOI_POMobj.selectpara1().click();
			act.sendKeys(Keys.HOME).build().perform();
			driver.switchTo().defaultContent();
			ReferenceDOI1.pass("✅ The user can click the paragraph.");
		} catch (InterruptedException e) {
			ReferenceDOI1.fail("❌ The user cannot click the paragraph.  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			Nreport_ReferenceDOI_POMobj.Insertreferenceicon().click();
			ReferenceDOI1.pass("✅ The user can click the Insertreferenceicon");
		} catch (Exception e) {
			ReferenceDOI1.fail("❌ The user cannot click the Insertreferenceicon  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);
		try {
			Nreport_ReferenceDOI_POMobj.inputDOI().sendKeys("1234");
			ReferenceDOI1.pass("✅ The user can send the input to DOI/PubMed.");
		} catch (Exception e) {
			ReferenceDOI1.fail("❌ The user cannot send the input to DOI/PubMed.  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}//10.1016/j.jretconser.2021.102542
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_ReferenceDOI_POMobj.nextbutton());
			Nreport_ReferenceDOI_POMobj.nextbutton().click();
			ReferenceDOI1.pass("✅ The user can click the Next button.");
		} catch (Exception e) {
			ReferenceDOI1.fail("❌ The user cannot click the Next button.  :"+e.getMessage());
			ReferenceDOI1.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		Thread.sleep(2000);

	}
	public void referencetext() throws InterruptedException {
		ExtentTest ReferenceDOI3 = ReferenceDOI.createNode("Verify that the user can provide the Reference Text for journal.");
		Thread.sleep(2000);
		try {
			Nreport_ReferenceDOI_POMobj.inputDOI().clear();
			Thread.sleep(2000);
			Nreport_ReferenceDOI_POMobj.RefText().sendKeys("Cohan S, Chen C, Baraban E, et al. MRI utility in the detection of disease activity in clinically stable patients with multiple sclerosis: a retrospective analysis of a community based cohort. BMC Neurol 2016; 16: 184.");
			ReferenceDOI3.pass("✅ Click the Reference Text and insert the Book reference format");

		} catch (Exception e) {
			ReferenceDOI3.fail("❌ The user clicks on the Reference Text but the Book reference format does not appear");

		}
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_ReferenceDOI_POMobj.nextbutton());
			Nreport_ReferenceDOI_POMobj.nextbutton().click();
			ReferenceDOI3.pass("✅ Click the Next Button");
		} catch (Exception e) {
			ReferenceDOI3.fail("❌ The Next button is not visible");
		}
	}
	public void manualtext() throws InterruptedException {
		ExtentTest ReferenceDOI4 = ReferenceDOI.createNode("Verify that the user can provide the Reference Text for journal.");
		Thread.sleep(2000);
		try {
			Nreport_ReferenceDOI_POMobj.inputDOI().clear();
			Thread.sleep(2000);
			Nreport_ReferenceDOI_POMobj.RefText().clear();
			Thread.sleep(2000);
			Select s1=new Select(Nreport_ReferenceDOI_POMobj.selectreftype());
			s1.selectByVisibleText(" Journal ");
			ReferenceDOI4.pass("✅ Click the Reference Text and insert the Book reference format");

		} catch (Exception e) {
			ReferenceDOI4.fail("❌ The user clicks on the Reference Text but the Book reference format does not appear");
		}
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_ReferenceDOI_POMobj.nextbutton());
			Nreport_ReferenceDOI_POMobj.nextbutton().click();
			ReferenceDOI4.pass("✅ Click the Next Button");
		} catch (Exception e) {
			ReferenceDOI4.fail("❌ The Next button is not visible");
		}
	}
	public void Journal() throws IOException, InterruptedException {
		ExtentTest ReferenceDOI2 = ReferenceDOI.createNode("Verify that the journal reference");
		Thread.sleep(5000);
		if (!Nreport_ReferenceDOI_POMobj.okbutton().isEmpty() && Nreport_ReferenceDOI_POMobj.okbutton().get(0).isDisplayed()) {
			Nreport_ReferenceDOI_POMobj.okbutton().get(0).click();
			System.out.println("Convert an all-lowercase string to small caps.  "+"fail");
		} else {
			System.out.println("Convert an all-lowercase string to small caps.  "+"pass");
		}
		try {
			Select selectref=new Select(Nreport_ReferenceDOI_POMobj.referencetype());
			WebElement selectedreferencetype = selectref.getFirstSelectedOption();
			String selectedText = selectedreferencetype.getText();
			System.out.println("Selected Option Text: " + selectedText);
			ReferenceDOI2.pass("✅ The journal is correctly selected in the dropdown.");
		} catch (Exception e) {
			ReferenceDOI2.fail("❌ The journal is not correctly selected in the dropdown.  :"+e.getMessage()); 
			ReferenceDOI2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

		int Anoofreferenceformateforjournal = Nreport_ReferenceDOI_POMobj.Anoofreferenceformateforjournal().size();

		List<String> AexpectedTextsref = new ArrayList<>(Arrays.asList(
				"Author Name 1  ",
				"Suffix 1 ",  
				"More Author ", 
				"Collab "
				));
		if (Anoofreferenceformateforjournal>8) {
			for (int sss = Anoofreferenceformateforjournal-3; sss >= 7; sss -= 2) {
				List<WebElement> Areferenceformateforjournal = Nreport_ReferenceDOI_POMobj.Anoofreferenceformateforjournal1(sss);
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
		int Anoofreferenceformateforjourna2 = Nreport_ReferenceDOI_POMobj.Anoofreferenceformateforjournal().size();
		Thread.sleep(3000);
		if (Anoofreferenceformateforjourna2>4 && Anoofreferenceformateforjourna2 < 8) {
			AexpectedTextsref.add(2, "Author Name 2  ");
			AexpectedTextsref.add(3, "Suffix 2 ");
		}if (Anoofreferenceformateforjourna2>8 && Anoofreferenceformateforjourna2 < 11) {
			AexpectedTextsref.add(2, "Author Name 2  ");
			AexpectedTextsref.add(3, "Suffix 2 ");
			AexpectedTextsref.add(4, "Author Name 3  ");
			AexpectedTextsref.add(5, "Suffix 3 ");
		}
		ReferenceDOI2.info("nsd"+Anoofreferenceformateforjournal);

		for (int Arefformat = 1; Arefformat < Anoofreferenceformateforjournal+1; Arefformat++) {
			List<WebElement> Areferenceformateforjournal = Nreport_ReferenceDOI_POMobj.Areferenceformateforjournal(Arefformat);
			for (WebElement webElement : Areferenceformateforjournal) {
				String AactualText = webElement.getText();
				//				System.out.println(actualText);
				String expectedTextrefre = AexpectedTextsref.get(Arefformat-1);
				if (!AactualText.trim().equalsIgnoreCase(expectedTextrefre.trim())) {
					ReferenceDOI2.fail("❌ Metadata in the author group is mismatched " + Arefformat + ": Expected \"" + expectedTextrefre + "\", but found \"" + AactualText + "\"");
					ReferenceDOI2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceDOI2.pass("✅ Metadata in the author group is matched  " + Arefformat + ": \"" + AactualText + "\"");
				}
			}
		}
		List<String> expectedTextsref = new ArrayList<>(Arrays.asList(
				//				"Etal  ",
				//				"Article Title  ", "Journal Title  ",
				//				"Year  ", "Volume  ", "Issue  " ,"First Page  " ,"Last Page  " ,"DOI  ","Comment "
				));

		//excel


		for (int i = 1; i < 2; i++) {
			XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				expectedTextsref.add(cell.toString());
			}
		}
		wbook.close();

		int noofreferenceformateforjournal = Nreport_ReferenceDOI_POMobj.noofreferenceformateforjournal().size();
		for (int refformat = 1; refformat < noofreferenceformateforjournal+1; refformat++) {
			List<WebElement> referenceformateforjournal = Nreport_ReferenceDOI_POMobj.referenceformateforjournal(refformat);
			for (WebElement webElement : referenceformateforjournal) {
				String actualText = webElement.getText().trim();
				String expectedTextrefre = expectedTextsref.get(refformat-1).trim();
				if (!actualText.equalsIgnoreCase(expectedTextrefre)) {
					ReferenceDOI2.fail("❌ Metadata is mismatched. " + refformat + ": Expected \"" + expectedTextrefre + "\", but found \"" + actualText + "\"");
					ReferenceDOI2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceDOI2.pass("✅ Metadata is matched.  " + refformat + ": \"" + actualText + "\"");
				}
			}
		}
		Thread.sleep(2000);
		//		String etaladdorremove = Nreport_ReferenceDOI_POMobj.etalicon().getAttribute("title");
		//		if (etaladdorremove.equalsIgnoreCase("Click to add.")) {
		//			Nreport_ReferenceDOI_POMobj.add_moreauthor().click();
		//		} 
		int no_of_authorname = Nreport_ReferenceDOI_POMobj.no_of_authorname().size();
		Thread.sleep(2000);
		if (no_of_authorname==1) {
			for (int i = 1; i < 3; i++) {
				Nreport_ReferenceDOI_POMobj.add_moreauthor().click();
				ReferenceDOI2.info("Add two authors");
			}
		}if (no_of_authorname==2) {
			Nreport_ReferenceDOI_POMobj.add_moreauthor().click();
			ReferenceDOI2.info("Add one authors");
		}
		ExtentTest ReferenceDOI3 = ReferenceDOI.createNode("Verify that the delimiter is correctly shown in the editing box.");
		List<String> namedelimiter = new ArrayList<>(Arrays.asList(
				//				", ",
				//				"and "
				));
		for (int i = 2; i < 3; i++) {
			XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				namedelimiter.add(cell.toString());
			}
		}
		wbook.close();
		int no_of_editing_box_Delimiter_person = Nreport_ReferenceDOI_POMobj.no_of_editing_box_Delimiter_person().size();
		for (int persondelimiter = 1; persondelimiter < no_of_editing_box_Delimiter_person+1; persondelimiter++) {
			List<WebElement> editing_box_Delimiter_person = Nreport_ReferenceDOI_POMobj.editing_box_Delimiter_person(persondelimiter);
			for (WebElement webElement : editing_box_Delimiter_person) {
				String actualText = webElement.getText().trim();
				System.out.println(actualText);
				String namedelimiter1 = namedelimiter.get(persondelimiter-1).trim();
				if (!actualText.equalsIgnoreCase(namedelimiter1)) {
					ReferenceDOI3.fail("❌ Delimiter in the author group is mismatched. " + persondelimiter + ": Expected \"" + namedelimiter + "\", but found \"" + actualText + "\"");
					ReferenceDOI3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceDOI3.pass("✅ Delimiter in the author group is matched. " + persondelimiter + ": \"" + actualText + "\"");
				}
			}
		}
		for (int addorremove= 1; addorremove < noofreferenceformateforjournal; addorremove++) {
			List<WebElement> addtagorremove = Nreport_ReferenceDOI_POMobj.addtagorremove(addorremove);
			for (WebElement addtagorremove12 : addtagorremove) {
				String titleName = addtagorremove12.getAttribute("title");
				String tagName = addtagorremove12.getAttribute("tag-name");
				if (NReport_TestInputManagerobj.JournalName.equalsIgnoreCase("Vancouver")) {
					if (titleName.equalsIgnoreCase("Click to add.")) {
						addtagorremove12.click();
						ReferenceDOI3.info(tagName+" - "+"Element is not filled");
					}
				}else {
					if (addorremove != 1 && titleName.equalsIgnoreCase("Click to add.")) {
						addtagorremove12.click();
						ReferenceDOI3.info(tagName+" - "+"Element is not filled");
					}
				}
			}
		}

		//		sd
		try {
			Nreport_ReferenceDOI_POMobj.editreference().click();
			ReferenceDOI3.pass("✅ The user can click the Edit Reference.");
		} catch (Exception e) {
			ReferenceDOI3.fail("❌ The user cannot click the Edit Reference.");
		}
		Thread.sleep(2000);
		List<String> predefinedelimiter = new ArrayList<>(Arrays.asList(
				//				".",".", " ",
				//				";", "(", "):" ,"–" ,"." ," " 
				));
		for (int i = 3; i < 4; i++) {
			XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				DataFormatter formatter = new DataFormatter();
				String value = formatter.formatCellValue(cell);
				predefinedelimiter.add(value);
			}
		}
		wbook.close();
		int noofdelimiter = Nreport_ReferenceDOI_POMobj.noofediting_box_Delimiter().size();
		for (int delimiter = 1; delimiter < noofdelimiter; delimiter++) {
			List<WebElement> editing_box_Delimiter = Nreport_ReferenceDOI_POMobj.editing_box_Delimiter(delimiter);
			for (WebElement webElement : editing_box_Delimiter) {
				String actualText = webElement.getText().trim();
				System.out.println(actualText);
				String expectedTextrefre = predefinedelimiter.get(delimiter-1).trim();
				if (!actualText.equalsIgnoreCase(expectedTextrefre)) {
					ReferenceDOI3.fail("❌ Delimiter is mismatched. " + delimiter + ": Expected \"" + expectedTextrefre + "\", but found \"" + actualText + "\"");
					ReferenceDOI3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
				} else {
					ReferenceDOI3.pass("✅ Delimiter is matched.  " + delimiter + ": \"" + actualText + "\"");
				}
			}
		}
		executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_ReferenceDOI_POMobj.input_articletitle());
		String articletitle = Nreport_ReferenceDOI_POMobj.input_articletitle().getText();
		System.out.println("verication     ..."+articletitle);
		if (articletitle == null || articletitle.trim().isEmpty()) {
			Nreport_ReferenceDOI_POMobj.input_articletitle().sendKeys("good one");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + articletitle);
		}
		String journaltitle = Nreport_ReferenceDOI_POMobj.input_journaltitle().getText();
		if (journaltitle == null || journaltitle.trim().isEmpty()) {
			Nreport_ReferenceDOI_POMobj.input_journaltitle().sendKeys("good one");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + journaltitle);
		}
		String year = Nreport_ReferenceDOI_POMobj.input_year().getText();
		if (year == null || year.trim().isEmpty()) {
			Nreport_ReferenceDOI_POMobj.input_year().sendKeys("good one");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + year);
		}
		executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_ReferenceDOI_POMobj.input_volume());
		String volume = Nreport_ReferenceDOI_POMobj.input_volume().getText();
		if (volume == null || volume.trim().isEmpty()|| volume.trim().equals("\u200C")) {
			Nreport_ReferenceDOI_POMobj.input_volume().sendKeys("good one");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + volume);
		}
		String issue = Nreport_ReferenceDOI_POMobj.input_issue().getText();
		if (issue == null || issue.trim().isEmpty()|| issue.trim().equals("\u200C")) {
			Nreport_ReferenceDOI_POMobj.input_issue().sendKeys("good one");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + issue);
		}
		String fpage = Nreport_ReferenceDOI_POMobj.input_fpage().getText();
		if (fpage == null || fpage.trim().isEmpty()|| fpage.trim().equals("\u200C")) {
			Nreport_ReferenceDOI_POMobj.input_fpage().sendKeys("good one");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + fpage);
		}
		executor.executeScript("arguments[0].scrollIntoView(true);",Nreport_ReferenceDOI_POMobj.input_lpage());
		String lpage = Nreport_ReferenceDOI_POMobj.input_lpage().getText();
		if (lpage == null || lpage.trim().isEmpty()|| lpage.trim().equals("\u200C")) {
			Nreport_ReferenceDOI_POMobj.input_lpage().sendKeys("good one");
			System.out.println("The input field is empty.");
		} else {
			System.out.println("The input field is filled with: " + lpage);
		}

		try {
			if (!Nreport_ReferenceDOI_POMobj.input_pubid().isEmpty() && Nreport_ReferenceDOI_POMobj.input_pubid().get(0).isDisplayed()) {
				String pubid = Nreport_ReferenceDOI_POMobj.input_pubid().get(0).getText();
				if (pubid == null || pubid.trim().isEmpty() || pubid.trim().equals("\u200C")) {
					Nreport_ReferenceDOI_POMobj.input_pubid().get(0).sendKeys("good one");
					System.out.println("The input field is empty.");
				} else {
					System.out.println("The input field is filled with: " + pubid);
				} 
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			if (!Nreport_ReferenceDOI_POMobj.input_doiid().isEmpty() && Nreport_ReferenceDOI_POMobj.input_doiid().get(0).isDisplayed()) {
				String pubid = Nreport_ReferenceDOI_POMobj.input_doiid().get(0).getText();
				if (pubid == null || pubid.trim().isEmpty() || pubid.trim().equals("\u200C")) {
					Nreport_ReferenceDOI_POMobj.input_doiid().get(0).sendKeys("good one");
					System.out.println("The input field is empty.");
				} else {
					System.out.println("The input field is filled with: " + pubid);
				}
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		for (int surname = 1; surname < 4; surname++) {
			List<WebElement> input_surname = Nreport_ReferenceDOI_POMobj.input_surname(surname);
			for (WebElement webElement : input_surname) {
				String text = webElement.getText();
				if (text == null || text.trim().isEmpty()|| text.trim().equals("\u200C")) {
					webElement.sendKeys("Subash");
				}
			}
		}
		for (int givennames = 1; givennames < 4; givennames++) {
			List<WebElement> input_givennames = Nreport_ReferenceDOI_POMobj.input_givennames(givennames);
			for (WebElement webElement : input_givennames) {
				String text = webElement.getText();
				if (text == null || text.trim().isEmpty()|| text.trim().equals("\u200C")) {
					webElement.sendKeys("S");
				} 
			}
		}
		ExtentTest ReferenceDOI4 = ReferenceDOI.createNode("Verify that the editing box and the preview section match perfectly.");	
		for (int surname = 1; surname < 4; surname++) {
			List<WebElement> input_surname = Nreport_ReferenceDOI_POMobj.input_surname(surname);
			List<WebElement> preview_surname = Nreport_ReferenceDOI_POMobj.preview_surname(surname);
			for (WebElement webElement1 : input_surname) {
				text1 = webElement1.getText();
			}
			for (WebElement webElement2 : preview_surname) {
				text2 = webElement2.getText();
			}
			if (text1.trim().equals("\u200C")==(text2.trim().equals("\u200C"))) {
				ReferenceDOI4.pass("✅ Matched the surname " + surname + ": " + text1);
			} else {
				ReferenceDOI4.fail("❌ MISMATCH the surname " + surname + ": " + text1 + " != " + text2);
				ReferenceDOI4.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		}
		for (int givennames = 1; givennames < 4; givennames++) {
			List<WebElement> input_givennames = Nreport_ReferenceDOI_POMobj.input_givennames(givennames);
			List<WebElement> preview_givennames = Nreport_ReferenceDOI_POMobj.preview_givennames(givennames);
			for (WebElement webElement1 : input_givennames) {
				text3 = webElement1.getText();
			}
			for (WebElement webElement2 : preview_givennames) {
				text4 = webElement2.getText();
			}
			if (text4.trim().equals("\u200C")==text2.trim().equals("\u200C")) {
				ReferenceDOI4.pass("✅ Matched the surname " + givennames + ": " + text3);
			} else {
				ReferenceDOI4.fail("❌ MISMATCH the surname " + givennames + ": " + text3 + " != " + text4);
				ReferenceDOI4.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		}

		String articletitlepreview = Nreport_ReferenceDOI_POMobj.text_articletitle().getText();
		String journaltitlepreview = Nreport_ReferenceDOI_POMobj.text_journaltitle().getText();
		String yearpreview = Nreport_ReferenceDOI_POMobj.text_year().getText();
		String volumepreview = Nreport_ReferenceDOI_POMobj.text_volume().getText();
		String issuepreview = Nreport_ReferenceDOI_POMobj.text_issue().getText();
		String fpagepreview = Nreport_ReferenceDOI_POMobj.text_fpage().getText();
		String lpagepreview = Nreport_ReferenceDOI_POMobj.text_lpage().getText();
		String pubidpreview=null;
		try {
			if (!Nreport_ReferenceDOI_POMobj.text_pubid().isEmpty() && Nreport_ReferenceDOI_POMobj.text_pubid().get(0).isDisplayed()) {
				pubidpreview = Nreport_ReferenceDOI_POMobj.text_pubid().get(0).getText();
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			if (Nreport_ReferenceDOI_POMobj.text_DIOid().get(0).isDisplayed()) {
				pubidpreview = Nreport_ReferenceDOI_POMobj.text_DIOid().get(0).getText();
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		List<String> previewlist = new ArrayList<>(Arrays.asList(
				articletitlepreview,
				journaltitlepreview, 
				yearpreview,
				volumepreview, 
				issuepreview, 
				fpagepreview, 
				lpagepreview, 
				pubidpreview
				));

		String articletitle1 = Nreport_ReferenceDOI_POMobj.input_articletitle().getText();
		String journaltitle1 = Nreport_ReferenceDOI_POMobj.input_journaltitle().getText();
		String year1 = Nreport_ReferenceDOI_POMobj.input_year().getText();
		String volume1 = Nreport_ReferenceDOI_POMobj.input_volume().getText();
		String issue1 = Nreport_ReferenceDOI_POMobj.input_issue().getText();
		String fpage1 = Nreport_ReferenceDOI_POMobj.input_fpage().getText();
		String lpage1 = Nreport_ReferenceDOI_POMobj.input_lpage().getText();
		String pubid1=null;
		try {
			if (!Nreport_ReferenceDOI_POMobj.input_pubid().isEmpty() && Nreport_ReferenceDOI_POMobj.input_pubid().get(0).isDisplayed()) {
				pubid1 = Nreport_ReferenceDOI_POMobj.input_pubid().get(0).getText();
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try {
			if (!Nreport_ReferenceDOI_POMobj.input_doiid().isEmpty() && Nreport_ReferenceDOI_POMobj.input_doiid().get(0).isDisplayed()) {
				pubid1 = Nreport_ReferenceDOI_POMobj.input_doiid().get(0).getText();
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		List<String> inputlist = new ArrayList<>(Arrays.asList(
				articletitle1,
				journaltitle1, 
				year1,
				volume1, 
				issue1, 
				fpage1, lpage1, pubid1
				));
		for (int i = 0; i < 8; i++) {
			String preview = previewlist.get(i).replaceAll("\\u200C", "");
			String input = inputlist.get(i).replaceAll("\\u200C", "");

			if (preview.equalsIgnoreCase(input)) {
				ReferenceDOI4.pass("✅ "+ input+"  --preview pass");
			} else {
				ReferenceDOI4.fail("❌ "+ preview+"----"+input+"  --preview fail");
				ReferenceDOI4.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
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
						Nreport_ReferenceDOI_POMobj.delimiter()  // passed WebElement
				);
		int count2= delimiters.size();
		List<String> previewdelimiter = new ArrayList<>(Arrays.asList(
				//				" , ",
				//				" , ", 
				//				" , "
				));
		for (int i = 4; i < 5; i++) {
			XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				DataFormatter formatter = new DataFormatter();
				String value = formatter.formatCellValue(cell);
				previewdelimiter.add(value);
			}
		}
		wbook.close();
		for (int i = 0; i < count2; i++) {
			String expectedTextrefre = delimiters.get(i).trim();
			String previewdelimiter1 = previewdelimiter.get(i).trim();
			if (!expectedTextrefre.equalsIgnoreCase(previewdelimiter1)) {
				ReferenceDOI4.fail("❌ Delimiter is mismatched. " + i + ": Expected \"" + expectedTextrefre + "\", but found \"" + previewdelimiter1 + "\"");
				ReferenceDOI4.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			} else {
				ReferenceDOI4.pass("✅ Delimiter is matched.  " + i + ": \"" + previewdelimiter1 + "\"");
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
						Nreport_ReferenceDOI_POMobj.preview_box()  // passed WebElement
				);
		int count3= delimiters2.size();
		List<String> previewdelimiter1 = new ArrayList<>(Arrays.asList(
				//				" . ", ". ",
				//				" ; ", " ( ",
				//				" ): ", " – ", " . "," . "
				));

		for (int i = 5; i < 6; i++) {
			XSSFRow row = sheetAt.getRow(i);
			for (int j = 2; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				DataFormatter formatter = new DataFormatter();
				String value = formatter.formatCellValue(cell);
				previewdelimiter1.add(value);
				System.out.println(value+"lastexcel");
			}
		}
		wbook.close();
		for (int i = 0; i < count3; i++) {
			String expectedTextrefre1 = delimiters2.get(i).trim();
			String actualText = previewdelimiter1.get(i).trim();

			if (!expectedTextrefre1.equalsIgnoreCase(actualText)) {
				ReferenceDOI4.fail("❌ Delimiter is mismatched. " + i + ": Expected " + expectedTextrefre1 + ", but found " + actualText + "\"");
				ReferenceDOI4.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			} else {
				ReferenceDOI4.pass("✅ Delimiter is matched.  " + i + ": \"" + actualText + "\"");
			}
		}
		sub++;
		ash = sub;
		ReferenceDOI4.info("1233   -"+ash);
		if (ash<3) {
			executor.executeScript("arguments[0].scrollIntoView(true);", Nreport_ReferenceDOI_POMobj.previousbutton());
			Nreport_ReferenceDOI_POMobj.previousbutton().click();
		}if (ash==3) {
			Thread.sleep(2000);
			Nreport_ReferenceDOI_POMobj.cancelpreview().click();
		}
	}

}

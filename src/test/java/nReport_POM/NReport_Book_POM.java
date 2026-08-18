package nReport_POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import nReport_Utility.NReport_Runner;

public class NReport_Book_POM extends NReport_Runner{

	public WebElement iframebodytext() {
		WebElement iframebodytext = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='tinydiv_ifr']")));
		return iframebodytext ;
	}

	public WebElement selectpara1() {
		WebElement selectpara13 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div[@class='front']/following::div[@class='p'][1]")));
		return selectpara13 ;
	}

	public WebElement InsertReferenceIcon() {
		WebElement InsertReferenceIcon = driver.findElement(By.xpath("//button[@title='Insert Reference (Ctrl+Shift+R)']"));
		return InsertReferenceIcon;
	}

	public WebElement RefText() {
		WebElement RefText = driver.findElement(By.xpath("//textarea[@id='reftext']"));
		return RefText;
	}
	public List<WebElement> okbutton() {
		List<WebElement> okbutton = driver.findElements(By.xpath("//button[text()='OK']"));
		return okbutton;
	}
	public WebElement NextButton() {
		WebElement NextButton = driver.findElement(By.xpath("//span[text()='Next']"));
		return NextButton;
	}

	public WebElement ReferenceType() {
		WebElement ReferenceType = driver.findElement(By.xpath("//select[@id='ddl-publication-type']"));
		return ReferenceType;
	}
	
	public WebElement EditedbookRefType() {

		WebElement EditedbookRefType = driver.findElement(By.xpath("//select[@id='ddl-publication-type']"));

		return EditedbookRefType;

	}
	public List<WebElement> okButtonlist() {

		List<WebElement> okButton = driver.findElements(By.xpath("//button[normalize-space()='OK']"));

		return okButton;

	}
	
	public WebElement okButton() {
		WebElement okButton = driver.findElement(By.xpath("//button[normalize-space()='OK']"));
		return okButton;
	}

	public List<WebElement> Anoofreferenceformateforjournal() {
		List<WebElement> Anoofreferenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy (By.xpath("//div[@id='Ref-Menu']/person-group/span")));
		return Anoofreferenceformateforjournal;
	}

	public List<WebElement> Anoofreferenceformateforjournal1(int ReferenceTagList) {
		List<WebElement> Anoofreferenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy (By.xpath("//div[@id='Ref-Menu']/person-group/span["+ReferenceTagList+"]")));
		return Anoofreferenceformateforjournal;
	}

	public List<WebElement> Areferenceformateforjournal(int ReferenceTagList01) {
		List<WebElement> Areferenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy (By.xpath("//div[@id='Ref-Menu']/person-group/span["+ReferenceTagList01+"]")));
		return Areferenceformateforjournal;
	}

	public List<WebElement> noofreferenceformateforjournal() {
		List<WebElement> noofreferenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy (By.xpath("//div[@id='Ref-Menu']/span")));
		return noofreferenceformateforjournal;
	}
	public List<WebElement> referenceformateforjournal(int ReferenceTagList02) {
		List<WebElement> noofreferenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy (By.xpath("//div[@id='Ref-Menu']/span["+ReferenceTagList02+"]")));
		return noofreferenceformateforjournal;
	}

	public WebElement AddIssueTags() {
		WebElement AddIssueTags = driver.findElement(By.xpath("//span[@tag-name='issue']"));
		return AddIssueTags;
	}

	public WebElement AddDOITags() {
		WebElement AddDOITags = driver.findElement(By.xpath("//span[@tag-name='ext-link']"));
		return AddDOITags;
	}

	//		 public WebElement SwitchToAdvance() {
	//		    	WebElement SwitchToAdvance = driver.findElement(By.xpath("//span[@id='ping']"));
	//				return SwitchToAdvance;
	//		   }

	public WebElement AddtextinEdition() {
		WebElement AddtextinEdition =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='Edition']")));
		return AddtextinEdition;
	}

	public WebElement BookTitle() {
		WebElement BookTitle =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='Book title']")));
		return BookTitle;
	}

	public WebElement Year() {
		WebElement Year =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='Year']")));
		return Year;
	}

	public WebElement PublisherName() {
		WebElement PublisherName =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='Publisher name']")));
		return PublisherName;
	}

	public WebElement FirstPage() {
		WebElement FirstPage =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='Year']")));
		return FirstPage;
	}

	public WebElement LastPage() {
		WebElement LastPage =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='Year']")));
		return LastPage;
	}

	public WebElement Previewyear() {
		WebElement Previewyear =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/year")));
		return Previewyear;
	}

	public WebElement PreviewBooktitle() {
		WebElement Previewyear =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/source-temp")));
		return Previewyear;
	}
	public WebElement Previewedition() {
		WebElement Previewyear =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/edition")));
		return Previewyear;
	}
	public WebElement Previewpublisherlocation() {
		WebElement Previewyear =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/publisher-loc")));
		return Previewyear;
	}

	public WebElement PreviewPublishername() {
		WebElement Previewyear =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/publisher-name")));
		return Previewyear;
	}

	public WebElement Previewfirstpage() {
		WebElement Previewyear =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/fpage")));
		return Previewyear;
	}

	public WebElement PreviewLastpage() {
		WebElement Previewyear =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/lpage")));
		return Previewyear;
	}
	public WebElement delimiter() {
		WebElement delimiter = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/person-group")));
		return delimiter;
	}
	public WebElement preview_box() {
		WebElement input_issue = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation")));
		return input_issue;
	}

	public WebElement AddtextinPublisherLocation() {
		WebElement AddtextinPublisherLocation =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='Publisher location']")));
		return AddtextinPublisherLocation;
	}
	public WebElement GetPreviewVaule() {
		WebElement GetPreviewVaule =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']")));
		return GetPreviewVaule;
	}

	public WebElement SaveButton() {
		WebElement SaveButton =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//app-update-reference-new/div/div[2]/div[4]/div[2]/button")));
		return SaveButton;
	}

	public List<WebElement> addtagorremove(int bookaddorremove) {
		List<WebElement> confirmdelete = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='Ref-Menu']/span["+bookaddorremove+"]")));
		return confirmdelete;
	}

	public WebElement add_moreauthor() {
		WebElement add_moreauthor = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='add-more-author']")));
		return add_moreauthor;
	}

	public List<WebElement> no_of_authorname() {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/string-name")));
		return editing_box_Delimiter;
	}

	public List<WebElement> no_of_editing_box_Delimiter_person() {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/x")));
		return editing_box_Delimiter;
	}

	public List<WebElement> editing_box_Delimiter_person(int Bookdelimiter) {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/x["+Bookdelimiter+"]")));
		return editing_box_Delimiter;
	}

	public WebElement SwitchToAdvance() {
		WebElement SwitchToAdvance = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@id='switch_editing']")));
		return SwitchToAdvance;
	}


	public List<WebElement> noofediting_box_Delimiter() {
		List<WebElement> noofediting_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/x")));
		return noofediting_box_Delimiter;
	}

	public List<WebElement> editing_box_Delimiter(int bookdelimiter2) {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/x["+bookdelimiter2+"]")));
		return editing_box_Delimiter;
	}

	public List<WebElement> input_surname(int Booksurname) {
		List<WebElement> input_issue = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/string-name["+Booksurname+"]/surname/span[1]")));
		return input_issue;
	}
	public List<WebElement> input_givennames(int Bookgivennames) {
		List<WebElement> confirmdelete = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/string-name["+Bookgivennames+"]/given-names/span[1]")));
		return confirmdelete;
	}
	public List<WebElement> preview_surname(int Booksurname) {
		List<WebElement> input_issue = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='preview_box']/ref/mixed-citation/person-group/string-name["+Booksurname+"]/surname")));
		return input_issue;
	}
	public List<WebElement> preview_givennames(int Bookgivennames) {
		List<WebElement> confirmdelete = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='preview_box']/ref/mixed-citation/person-group/string-name["+Bookgivennames+"]/given-names")));
		return confirmdelete;
	}
	public WebElement Insertreferenceicon() {
		WebElement Insertreferenceicon = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@role='toolbar']/button[@title='Insert Reference (Ctrl+Shift+R)']")));
		return Insertreferenceicon;
	}
	public WebElement inputDOI() {
		WebElement inputDOI = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='refdoi']")));
		return inputDOI;
	}
	public WebElement selectreftype() {
		WebElement selectreftype = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//select[@id='reftype']")));
		return selectreftype;
	}
	public WebElement previousbutton() {
		WebElement previousbutton = driver.findElement(By.xpath("//button[@id='btn_ref_prev']"));
		return previousbutton;
	}
	public WebElement cancelpreview() {
		WebElement cancelpreview = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button/span[text()='Cancel']")));
		return cancelpreview;
	}
}

package nReport_POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import nReport_Utility.NReport_Runner;

public class NReport_Editedbook_POM extends NReport_Runner{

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

	public WebElement NextButton() {

		WebElement NextButton = driver.findElement(By.xpath("//span[text()='Next']"));

		return NextButton;

	}

	public WebElement EditedbookRefType() {

		WebElement EditedbookRefType = driver.findElement(By.xpath("//select[@id='ddl-publication-type']"));

		return EditedbookRefType;

	}

	public List<WebElement> Conversionwarningmref() {

		List<WebElement> Conversionwarningmref = driver.findElements(By.xpath("//div[@id='swal2-html-container']"));

		return Conversionwarningmref;

	}

	public WebElement oKpopupbutton() {

		WebElement oKpopupbutton = driver.findElement(By.xpath("//button[text()='OK']"));

		return oKpopupbutton;

	}

	public WebElement ReferenceType() {

		WebElement ReferenceType = driver.findElement(By.xpath("//select[@id='ddl-publication-type']"));

		return ReferenceType;

	}

	public WebElement okButton() {

		WebElement okButton = driver.findElement(By.xpath("//button[normalize-space()='OK']"));

		return okButton;

	}
	public List<WebElement> okButtonlist() {

		List<WebElement> okButton = driver.findElements(By.xpath("//button[normalize-space()='OK']"));

		return okButton;

	}
	public List<WebElement> Anoofreferenceformateforjournal() {
		List<WebElement> referenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='Ref-Menu']/person-group[1]/span")));
		return referenceformateforjournal;
	}
	public List<WebElement> listAnoofreferenceformateforjournal(int boss) {
		List<WebElement> referenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='Ref-Menu']/person-group[1]/span["+boss+"]")));
		return referenceformateforjournal;
	}
	public List<WebElement> AnoofreferenceformateforEditedBook() {

		List<WebElement> AnoofreferenceformateforEditedBook = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy (By.xpath("//div[@id='Ref-Menu']/person-group[1]/span")));

		return AnoofreferenceformateforEditedBook;

	}

	public List<WebElement> AreferenceformateforEditedBook(int ReferenceTagEditedBook) {

		List<WebElement> AreferenceformateforEditedBook = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy (By.xpath("//div[@id='Ref-Menu']/person-group[1]/span["+ReferenceTagEditedBook+"]")));

		return AreferenceformateforEditedBook;

	}

	public List<WebElement> noofreferenceformateforEditedBook() {

		List<WebElement> noofreferenceformateforEditedBook = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy (By.xpath("//div[@id='Ref-Menu']/span")));

		return noofreferenceformateforEditedBook;

	}

	public List<WebElement> referenceformateforEditedBook(int ReferenceEditedBookTag01) {

		List<WebElement> referenceformateforEditedBook = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy (By.xpath("//div[@id='Ref-Menu']/span["+ReferenceEditedBookTag01+"]")));

		return referenceformateforEditedBook;

	}

	public WebElement MoreEditor() {

		WebElement MoreEditor = driver.findElement(By.xpath("//div[@id='Ref-Menu']/span[2]/following::person-group[1]/span[@class='add-more-editor']"));

		return MoreEditor;

	}


	//			 public WebElement SwitchToAdvance() {

	//			    	WebElement SwitchToAdvance = driver.findElement(By.xpath("//span[@id='ping']"));

	//					return SwitchToAdvance;

	//			   }


	//			 Editor name Surname and Given name 

	public WebElement EditornameSurname1() {

		WebElement EditornameSurname1 = driver.findElement(By.xpath("//person-group[@person-group-type='editor']/string-name[1]/surname[1]/span[1]"));

		return EditornameSurname1;

	}

	public WebElement EditornameSurname2() {
		WebElement EditornameSurname2 = driver.findElement(By.xpath("//person-group[@person-group-type='editor']/string-name[2]/surname[1]/span[1]"));
		return EditornameSurname2;

	}

	public WebElement EditornameSurname3() {
		WebElement EditornameSurname3 = driver.findElement(By.xpath("//person-group[@person-group-type='editor']/string-name[3]/surname[1]/span[1]"));
		return EditornameSurname3;
	}

	public WebElement EditornameGivenname1() {
		WebElement EditornameGivenname1 = driver.findElement(By.xpath("//person-group[@person-group-type='editor']/string-name[1]/given-names[1]/span[1]"));
		return EditornameGivenname1;
	}

	public WebElement EditornameGivenname2() {
		WebElement EditornameGivenname2 = driver.findElement(By.xpath("//person-group[@person-group-type='editor']/string-name[2]/given-names[1]/span[1]"));
		return EditornameGivenname2;

	}

	public WebElement EditornameGivenname3() {
		WebElement EditornameGivenname3 = driver.findElement(By.xpath("//person-group[@person-group-type='editor']/string-name[3]/given-names[1]/span[1]"));
		return EditornameGivenname3;
	}


	public WebElement etal() {
		WebElement etal = driver.findElement(By.xpath("//span[@data-original-title='etal']"));
		return etal;
	}

	public WebElement AddtextinEdition() {
		WebElement AddtextinEdition =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='Edition']")));
		return AddtextinEdition;
	}

	public WebElement AddtextinPublisherLocation() {
		WebElement AddtextinPublisherLocation =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='Publisher location']")));
		return AddtextinPublisherLocation;
	}

	public WebElement ChapterTitle() {
		WebElement ChapterTitle =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='editing_box']/ref/mixed-citation/chapter-title/span[1]")));
		return ChapterTitle;
		//span[@editing-type='plain']
	}

	public WebElement year() {
		WebElement ChapterTitle =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='editing_box']/ref/mixed-citation/year/span[1]")));
		return ChapterTitle;
		//span[@editing-type='plain']
	}
	
	public WebElement BookTitle() {
		WebElement BookTitle =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='Book title']")));
		return BookTitle;
		//span[@editing-type='plain']
	}


	public WebElement Volume() {
		WebElement Volume =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='Volume']")));
		return Volume;
	}

	public WebElement Publishername() {
		WebElement Publishername =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='Publisher name']")));
		return Publishername;
	}

	public WebElement Year() {
		WebElement Year =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='Year']")));
		return Year;
	}

	public WebElement FirstPage() {
		WebElement FirstPage =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='First page']")));
		return FirstPage;
	}

	public WebElement LastPage() {
		WebElement LastPage =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='editing_box']/ref/mixed-citation/lpage/span[1]")));
		return LastPage;
	}



	public WebElement GetPreviewVaule() {
		WebElement GetPreviewVaule =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']")));
		return GetPreviewVaule;
	}

	public WebElement SaveButton() {
		WebElement SaveButton =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//app-update-reference-new/div/div[2]/div[4]/div[2]/button")));
		return SaveButton;
	}

	public List<WebElement> addtagorremove(int Editedbookaddorremove) {
		List<WebElement> confirmdelete = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='Ref-Menu']/span["+Editedbookaddorremove+"]")));
		return confirmdelete;
	}

	public WebElement SwitchToAdvance() {
		WebElement SwitchToAdvance = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@id='switch_editing']")));
		return SwitchToAdvance;
	}


	public List<WebElement> noofediting_box_Delimiter() {
		List<WebElement> noofediting_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/x")));
		return noofediting_box_Delimiter;
	}

	public List<WebElement> editing_box_Delimiter(int EditiedBookdelimiter) {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/x["+EditiedBookdelimiter+"]")));
		return editing_box_Delimiter;
	}
	public List<WebElement> no_of_authorname() {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group[1]/string-name")));
		return editing_box_Delimiter;
	}
	public List<WebElement> no_of_editorname() {
		List<WebElement> no_of_editorname = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='Ref-Menu']/person-group[2]/span")));
		return no_of_editorname;
	}
	public WebElement add_moreauthor() {
		WebElement add_moreauthor = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='add-more-author']")));
		return add_moreauthor;
	}
	public WebElement add_moreeditor() {
		WebElement add_moreeditor = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='Ref-Menu']/person-group[2]/span[@class='add-more-editor']")));
		return add_moreeditor;
	}

	public WebElement PreviewChapterTitle() {
		WebElement Previewyear =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/chapter-title")));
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

	public WebElement Previewetal() {
		WebElement Previewetal =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/person-group/etal")));
		return Previewetal;
	}

	public WebElement Previewvolume() {
		WebElement Previewyear =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/volume")));
		return Previewyear;
	}

	public WebElement Previewpublisherlocation() {
		WebElement Previewyear =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/publisher-loc")));
		return Previewyear;
	}

	public WebElement Previewpublishername() {
		WebElement Previewyear =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/publisher-name")));
		return Previewyear;
	}

	public WebElement Previewyear() {
		WebElement Previewyear =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/year")));
		return Previewyear;
	}

	public WebElement Previewfirstpage() {
		WebElement Previewyear =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/fpage")));
		return Previewyear;
	}

	public WebElement Previewlpage() {
		WebElement Previewyear =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/lpage")));
		return Previewyear;
	}


	public List<WebElement> no_of_editing_box_Delimiter_person() {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group[1]/x")));
		return editing_box_Delimiter;
	}

	public List<WebElement> editing_box_Delimiter_person(int EditedBookdelimiter) {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group[1]/x["+EditedBookdelimiter+"]")));
		return editing_box_Delimiter;
	}

	public List<WebElement> input_surname(int EditedBooksurname) {
		List<WebElement> input_issue = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/string-name["+EditedBooksurname+"]/surname/span[1]")));
		return input_issue;
	}
	public List<WebElement> input_givennames(int EditedBookgivennames) {
		List<WebElement> confirmdelete = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/string-name["+EditedBookgivennames+"]/given-names/span[1]")));
		return confirmdelete;
	}
	public List<WebElement> preview_surname(int EditedBooksurname) {
		List<WebElement> input_issue = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='preview_box']/ref/mixed-citation/person-group/string-name["+EditedBooksurname+"]/surname")));
		return input_issue;
	}
	public List<WebElement> preview_givennames(int EditedBookgivennames) {
		List<WebElement> confirmdelete = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='preview_box']/ref/mixed-citation/person-group/string-name["+EditedBookgivennames+"]/given-names")));
		return confirmdelete;
	}

	public List<WebElement> Editorinput_surname(int Editorsurname) {
		List<WebElement> input_issue = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group[2]/string-name["+Editorsurname+"]/surname/span[1]")));
		return input_issue;
	}
	public List<WebElement> Editorinput_givennames(int Editorgivennames) {
		List<WebElement> confirmdelete = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group[2]/string-name["+Editorgivennames+"]/given-names/span[1]")));
		return confirmdelete;
	}
	public List<WebElement> Editorpreview_surname(int Editorsurname) {
		List<WebElement> input_issue = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='preview_box']/ref/mixed-citation/person-group[2]/string-name["+Editorsurname+"]/surname")));
		return input_issue;
	}
	public List<WebElement> Editorpreview_givennames(int Editorgivennames) {
		List<WebElement> confirmdelete = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='preview_box']/ref/mixed-citation/person-group[2]/string-name["+Editorgivennames+"]/given-names")));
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
	public WebElement delimiter() {
		WebElement delimiter = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/person-group[1]")));
		return delimiter;
	}
	public WebElement preview_box() {
		WebElement input_issue = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation")));
		return input_issue;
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





//dfsafsaas


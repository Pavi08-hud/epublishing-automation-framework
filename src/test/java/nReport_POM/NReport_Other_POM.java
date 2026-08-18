package nReport_POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import nReport_Utility.NReport_Runner;

public class NReport_Other_POM extends NReport_Runner{


	public WebElement iframebodytext() {
		WebElement iframebodytext = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='tinydiv_ifr']")));
		return iframebodytext ;
	}
	public WebElement selectpara1() {
		WebElement selectpara13 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div[@class='front']/following::div[@class='p'][2]")));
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
	public WebElement OtherkRefType() {
		WebElement OtherkRefType = driver.findElement(By.xpath("//select[@id='ddl-publication-type']/option[7]"));
		return OtherkRefType;
	}
	public List<WebElement> Anoofreferenceformateforjournal1(int ReferenceTagList) {
		List<WebElement> Anoofreferenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy (By.xpath("//div[@id='Ref-Menu']/person-group/span["+ReferenceTagList+"]")));
		return Anoofreferenceformateforjournal;
	}
//	public WebElement ReferenceType() {
//		WebElement ReferenceType = driver.findElement(By.xpath("//select[@id='ddl-publication-type']"));
//		return ReferenceType;
//	}
	public WebElement Conversionwarningmref() {
		WebElement Conversionwarningmref = driver.findElement(By.xpath("//div[@id='swal2-html-container']"));
		return Conversionwarningmref;
	}
	public WebElement oKpopupbutton() {
		WebElement oKpopupbutton = driver.findElement(By.xpath("//button[text()='OK']"));
		return oKpopupbutton;
	}
	public WebElement TagRemoveOkButton() {
		WebElement TagRemoveOkButton =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[text()='OK']")));
		return TagRemoveOkButton;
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
		List<WebElement> Anoofreferenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy (By.xpath("//div[@id='Ref-Menu']/person-group[1]/span")));
		return Anoofreferenceformateforjournal;
	}

	public List<WebElement> Areferenceformateforjournal(int ReferenceTypeTagList04) {
		List<WebElement> Areferenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy (By.xpath("//div[@id='Ref-Menu']/person-group[1]/span["+ReferenceTypeTagList04+"]")));
		return Areferenceformateforjournal;
	}
	public List<WebElement> noofreferenceformateforjournal() {
		List<WebElement> noofreferenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy (By.xpath("//div[@id='Ref-Menu']/span")));
		return noofreferenceformateforjournal;
	}
	public List<WebElement> referenceformateforjournal(int ReferenceTagList04) {
		List<WebElement> noofreferenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy (By.xpath("//div[@id='Ref-Menu']/span["+ReferenceTagList04+"]")));
		return noofreferenceformateforjournal;
	}
	public WebElement MoreEditor() {
		WebElement MoreEditor = driver.findElement(By.xpath("//div[@id='Ref-Menu']/span[2]/following::person-group[1]/span[@class='add-more-editor']"));
		return MoreEditor;
	}

	public WebElement etal() {
		WebElement etal = driver.findElement(By.xpath("//span[@data-original-title='etal']"));
		return etal;
	}

	public WebElement Yearlocate() {
		WebElement Yearlocate =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='Year']")));
		return Yearlocate;
	}
	public WebElement OtherInfo() {
		WebElement OtherInfo =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='Comment']")));
		return OtherInfo;
	}
	public WebElement OtheRefYear() {
		WebElement OtheRefYear =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@data-original-title='Year']")));
		return OtheRefYear;
	}
	public WebElement GetPreviewVaule() {
		WebElement GetPreviewVaule =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']")));
		return GetPreviewVaule;
	}
	public WebElement SaveButton() {
		WebElement SaveButton =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//app-update-reference-new/div/div[2]/div[4]/div[2]/button")));
		return SaveButton;
	}
	public List<WebElement> addtagorremove(int Otheraddareremove) {
		List<WebElement> confirmdelete = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='Ref-Menu']/span["+Otheraddareremove+"]")));
		return confirmdelete;
	}
	public WebElement SwitchToAdvance() {
		WebElement SwitchToAdvance = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@id='switch_editing']")));
		return SwitchToAdvance;
	}

	public List<WebElement> no_of_authorname() {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='Ref-Menu']/person-group/span")));
		return editing_box_Delimiter;
	}
	public WebElement add_moreauthor() {
		WebElement add_moreauthor = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='add-more-author']")));
		return add_moreauthor;
	}
	public List<WebElement> no_of_editing_box_Delimiter_person() {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/x")));
		return editing_box_Delimiter;
	}
	public List<WebElement> editing_box_Delimiter_person(int Otherdelimiter) {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/x["+Otherdelimiter+"]")));
		return editing_box_Delimiter;
	}
	public List<WebElement> noofediting_box_Delimiter() {
		List<WebElement> noofediting_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/x")));
		return noofediting_box_Delimiter;
	}
	public List<WebElement> editing_box_Delimiter(int Otherdelimiter02) {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/x["+Otherdelimiter02+"]")));
		return editing_box_Delimiter;
	}
	public List<WebElement> input_surname(int Othersurname) {
		List<WebElement> input_issue = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/string-name["+Othersurname+"]/surname/span[1]")));
		return input_issue;
	}
	public List<WebElement> input_givennames(int Othergivennames) {
		List<WebElement> confirmdelete = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/string-name["+Othergivennames+"]/given-names/span[1]")));
		return confirmdelete;
	}
	public List<WebElement> preview_surname(int Othersurname) {
		List<WebElement> input_issue = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='preview_box']/ref/mixed-citation/person-group/string-name["+Othersurname+"]/surname")));
		return input_issue;
	}
	public List<WebElement> preview_givennames(int Othergivennames) {
		List<WebElement> confirmdelete = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='preview_box']/ref/mixed-citation/person-group/string-name["+Othergivennames+"]/given-names")));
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
	public WebElement Previewyear() {
		WebElement Previewyear =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/year")));
		return Previewyear;
	}
	public WebElement PreviewOtherInfo() {
		WebElement PreviewOtherInfo =  wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/comment")));
		return PreviewOtherInfo;
	}
	public WebElement delimiter() {
		WebElement delimiter = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/person-group")));
		return delimiter;
	}
	public WebElement preview_box() {
		WebElement input_issue = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation")));
		return input_issue;
	}
	public WebElement etalinput() {
		WebElement etalinput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/etal")));
		return etalinput;
	}
	public WebElement cancelpreview() {
		WebElement cancelpreview = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button/span[text()='Cancel']")));
		return cancelpreview;
	}
}

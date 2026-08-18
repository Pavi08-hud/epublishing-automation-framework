package nReport_POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import nReport_Utility.NReport_Runner;

public class Nreport_ReferenceDOI_POM extends NReport_Runner{

	public WebElement iframebodytext() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='tinydiv_ifr']")));
		return startproofing ;
	}
	public List<WebElement> no_of_para() {
		List<WebElement> startproofing = driver.findElements(By.xpath("//body[@id='tinymce']/article/div/following::div[@class='p']"));
		return startproofing ;
	}
	public WebElement selectpara1() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div/following::div[@class='p' and not(*)][1]")));
		return startproofing;
	}
	public WebElement inputDOI() {
		WebElement inputDOI = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='refdoi']")));
		return inputDOI;
	}
	public WebElement inputtext() {
		WebElement inputtext = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//textarea[@id='reftext']")));
		return inputtext;
	}
	public WebElement selecttype() {
		WebElement selecttype = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//select[@id='reftype']")));
		return selecttype;
	}
	public WebElement nextbutton() {
		WebElement nextbutton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Next']")));
		return nextbutton;
	}
	public WebElement Cancelbutton() {
		WebElement Cancelbutton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Cancel']")));
		return Cancelbutton;
	}
	public WebElement Insertreferenceicon() {
		WebElement Insertreferenceicon = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@role='toolbar']/button[@title='Insert Reference (Ctrl+Shift+R)']")));
		return Insertreferenceicon;
	}
	public WebElement referencetype() {
		WebElement referencetype = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//select[@id='ddl-publication-type']")));
		return referencetype;
	}
	public WebElement refereneposition() {
		WebElement refereneposition = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='refPosition']")));
		return refereneposition;
	}
	public List<WebElement> Areferenceformateforjournal(int Arefformat) {
		List<WebElement> referenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='Ref-Menu']/person-group/span["+Arefformat+"]")));
		return referenceformateforjournal;
	}
	public List<WebElement> Anoofreferenceformateforjournal() {
		List<WebElement> referenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='Ref-Menu']/person-group/span")));
		return referenceformateforjournal;
	}
	public List<WebElement> Anoofreferenceformateforjournal1(int sss) {
		List<WebElement> referenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='Ref-Menu']/person-group/span["+sss+"]")));
		return referenceformateforjournal;
	}
	public List<WebElement> referenceformateforjournal(int refformat) {
		List<WebElement> referenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='Ref-Menu']/span["+refformat+"]")));
		return referenceformateforjournal;
	}
	public List<WebElement> noofreferenceformateforjournal() {
		List<WebElement> referenceformateforjournal = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='Ref-Menu']/span")));
		return referenceformateforjournal;
	}
	public WebElement editreference() {
		WebElement editreference = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@id='switch_editing']")));
		return editreference;
	}
	public WebElement articletitle() {
		WebElement articletitle = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/article-title")));
		return articletitle;
	}
	public List<WebElement> editing_box_Delimiter(int delimiter) {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/x["+delimiter+"]")));
		return editing_box_Delimiter;
	}
	public List<WebElement> editing_box_Delimiter2(int delimiter2) {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/x["+delimiter2+"]")));
		return editing_box_Delimiter;
	}
	public List<WebElement> no_of_editing_box_Delimiter_person() {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/x")));
		return editing_box_Delimiter;
	}
	public List<WebElement> editing_box_Delimiter_person(int persondelimiter) {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/x["+persondelimiter+"]")));
		return editing_box_Delimiter;
	}
	public List<WebElement> no_of_authorname() {
		List<WebElement> editing_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/string-name")));
		return editing_box_Delimiter;
	}
	public List<WebElement> noofediting_box_Delimiter() {
		List<WebElement> noofediting_box_Delimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/x")));
		return noofediting_box_Delimiter;
	}
	public List<WebElement> addtagorremove(int addorremove) {
		List<WebElement> confirmdelete = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='Ref-Menu']/span["+addorremove+"]")));
		return confirmdelete;
	}
	public WebElement etalicon() {
		WebElement etalicon = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@tag-name='etal']")));
		return etalicon;
	}
	public WebElement add_moreauthor() {
		WebElement add_moreauthor = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[@class='add-more-author']")));
		return add_moreauthor;
	}
	public WebElement input_articletitle() {
		WebElement input_articletitle = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='editing_box']/ref/mixed-citation/article-title/span[1]")));
		return input_articletitle;
	}
	public WebElement input_journaltitle() {
		WebElement input_journaltitle = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='editing_box']/ref/mixed-citation/source-temp/span[1]")));
		return input_journaltitle;
	}
	public WebElement input_year() {
		WebElement input_year = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='editing_box']/ref/mixed-citation/year/span[1]")));
		return input_year;
	}
	public WebElement input_volume() {
		WebElement input_volume = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='editing_box']/ref/mixed-citation/volume/span[1]")));
		return input_volume;
	}
	public WebElement input_issue() {
		WebElement input_issue = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='editing_box']/ref/mixed-citation/issue/span[1]")));
		return input_issue;
	}
	public WebElement input_fpage() {
		WebElement input_volume = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='editing_box']/ref/mixed-citation/fpage/span[1]")));
		return input_volume;
	}
	public WebElement input_lpage() {
		WebElement input_issue = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='editing_box']/ref/mixed-citation/lpage/span[1]")));
		return input_issue;
	}
	public List<WebElement> input_pubid() {
		List<WebElement> input_volume = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/ext-link/span")));
		return input_volume;
	}
	public List<WebElement> input_doiid() {
		List<WebElement> input_volume = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/pub-id/span[1]")));
		return input_volume;
	}
//	public WebElement input_DOIid() {
//		WebElement input_volume = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='editing_box']/ref/mixed-citation/pub-id/span[1]")));
//		return input_volume;
//	}
	public WebElement text_articletitle() {
		WebElement input_articletitle = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/article-title")));
		return input_articletitle;
	}
	public WebElement text_journaltitle() {
		WebElement input_journaltitle = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/source-temp")));
		return input_journaltitle;
	}
	public WebElement text_year() {
		WebElement input_year = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/year")));
		return input_year;
	}
	public WebElement text_volume() {
		WebElement input_volume = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/volume")));
		return input_volume;
	}
	public WebElement text_issue() {
		WebElement input_issue = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/issue")));
		return input_issue;
	}
	public WebElement text_fpage() {
		WebElement input_volume = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/fpage")));
		return input_volume;
	}
	public WebElement text_lpage() {
		WebElement input_issue = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/lpage")));
		return input_issue;
	}
	public List<WebElement> text_pubid() {
		List<WebElement> input_volume = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='preview_box']/ref/mixed-citation/ext-link")));
		return input_volume;
	}
	public List<WebElement> text_DIOid() {
		List<WebElement> input_volume = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='preview_box']/ref/mixed-citation/pub-id")));
		return input_volume;
	}
	public List<WebElement> input_surname(int surname) {
		List<WebElement> input_issue = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/string-name["+surname+"]/surname/span[1]")));
		return input_issue;
	}
	public List<WebElement> input_givennames(int givennames) {
		List<WebElement> confirmdelete = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/string-name["+givennames+"]/given-names/span[1]")));
		return confirmdelete;
	}
	public List<WebElement> preview_surname(int surname) {
		List<WebElement> input_issue = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='preview_box']/ref/mixed-citation/person-group/string-name["+surname+"]/surname")));
		return input_issue;
	}
	public List<WebElement> preview_givennames(int givennames) {
		List<WebElement> confirmdelete = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@id='preview_box']/ref/mixed-citation/person-group/string-name["+givennames+"]/given-names")));
		return confirmdelete;
	}
	public List<WebElement> persongroupdelimiterinput() {
		List<WebElement> persongroupdelimiter = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='editing_box']/ref/mixed-citation/person-group/x")));
		return persongroupdelimiter;
	}
	public List<WebElement> persongroupdelimiterpreview() {
		List<WebElement> persongroupdelimiterpreview = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("")));
		return persongroupdelimiterpreview;
	}
	public WebElement delimiter() {
		WebElement delimiter = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation/person-group")));
		return delimiter;
	}
	public WebElement preview_box() {
		WebElement input_issue = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='preview_box']/ref/mixed-citation")));
		return input_issue;
	}
	public WebElement selectreftype() {
		WebElement selectreftype = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//select[@id='reftype']")));
		return selectreftype;
	}
	public WebElement irsmete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return confirmdelete;
	}
	public WebElement RefText() {
		WebElement RefText = driver.findElement(By.xpath("//textarea[@id='reftext']"));
		return RefText;
	}
	public WebElement previousbutton() {
		WebElement previousbutton = driver.findElement(By.xpath("//button[@id='btn_ref_prev']"));
		return previousbutton;
	}
	public List<WebElement> okbutton() {
		List<WebElement> okbutton = driver.findElements(By.xpath("//button[text()='OK']"));
		return okbutton;
	}
	public WebElement cancelpreview() {
		WebElement cancelpreview = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button/span[text()='Cancel']")));
		return cancelpreview;
	}
}

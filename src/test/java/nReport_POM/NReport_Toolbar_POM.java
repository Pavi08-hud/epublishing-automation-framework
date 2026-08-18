package nReport_POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import io.cucumber.java.en.Given;
import nReport_Utility.NReport_Runner;

public class NReport_Toolbar_POM extends NReport_Runner{
	//CLEAN VIEW
	public WebElement ToolbarCleanView() {
		WebElement toolbarcleanview = driver.findElement(By.xpath("//button[@title='Preview (Ctrl+Shift+P)']"));
		return toolbarcleanview;
	}
	public WebElement CloseCleanview() {
		WebElement closecleanview = driver.findElement(By.xpath("//div[@class='tox-icon']//*[name()='svg']"));
		return closecleanview;
	}
	//  Bodymatter paragraph
	public WebElement Paragraph() {
		WebElement Paragraph = driver.findElement(By.xpath("//body[@id='tinymce']/article/div/following::div[@class='p' and contains(., 'a')][1]"));
		return Paragraph;
	}   
	public WebElement iframebodytext() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='tinydiv_ifr']")));
		return startproofing ;
	}

	//	    SPECIAL CHARACTER (sc)
	public WebElement Specialcharacter() {
		WebElement specialcharacter = driver.findElement(By.xpath("//button[@title='Special Character (Ctrl+Shift+D)']"));
		return specialcharacter;
	}


	//	    Selecting all the tab list from the special character
	public WebElement Alltablist() {
		WebElement alltablist = driver.findElement(By.xpath("//div[@role='tablist']/div[1]"));
		return alltablist;
	}

	public WebElement Currency() {
		WebElement currency = driver.findElement(By.xpath("//div[@role='tablist']/div[2]"));
		return currency;
	}
	public WebElement Text() {
		WebElement text = driver.findElement(By.xpath("//div[@role='tablist']/div[3]"));
		return text;
	}

	public WebElement Quotations() {
		WebElement quotation = driver.findElement(By.xpath("//div[@role='tablist']/div[4]"));
		return quotation;
	}

	public WebElement Mathematical() {
		WebElement mathematical = driver.findElement(By.xpath("//div[@role='tablist']/div[5]"));
		return mathematical;
	}

	public WebElement ExtendedLatin() {
		WebElement extendedLatin = driver.findElement(By.xpath("//div[@role='tablist']/div[6]"));
		return extendedLatin;
	}

	public WebElement Symbols() {
		WebElement symbols = driver.findElement(By.xpath("//div[@role='tablist']/div[7]"));
		return symbols;
	}

	public WebElement Arrows() {
		WebElement arrows = driver.findElement(By.xpath("//div[@role='tablist']/div[8]"));
		return arrows;
	}


	//	    Selecting the Search box in special character
	public WebElement ClickSearchbuttonSC() {
		WebElement ClickSearchbuttonSC = driver.findElement(By.xpath("//div[@class='tox-form__group']/input[@class='tox-textfield']"));
		return ClickSearchbuttonSC;
	}

	public WebElement Dollorsymboll() {
		WebElement dollorsymboll = driver.findElement(By.xpath("//div[@role='tabpanel']/div/div[2]/div/div/div[@title='dollar sign']"));
		return dollorsymboll;
	}

	//	    Find and Replace
	public WebElement ToolbarFindandreplace() {
		WebElement toolbarfindandreplace = driver.findElement(By.xpath("//button[@title='Find and Replace (Ctrl+F)']"));
		return toolbarfindandreplace;
	}

	//	    Find Button
	public WebElement Findoption() {
		WebElement findoption = driver.findElement(By.xpath("//input[@placeholder='Find']"));
		return findoption;
	}
	public WebElement FindButton() {
		WebElement findbutton = driver.findElement(By.xpath("//button[@title='Find']"));
		return findbutton;
	}
	public WebElement NextButton() {
		WebElement nextbutton = driver.findElement(By.xpath("//button[@title='Next']"));
		return nextbutton;
	}

	public WebElement PreviousButton() {
		WebElement preiousbutton = driver.findElement(By.xpath("//button[@title='Previous']"));
		return preiousbutton;
	}

	//	    Replace With Button
	public WebElement ReplaceWithOption() {
		WebElement replacewithoption = driver.findElement(By.xpath("//input[@placeholder='Replace with']"));
		return replacewithoption;
	}

	public WebElement ReplaceOption() {
		WebElement replaceoption = driver.findElement(By.xpath("//button[@title='Replace']"));
		return replaceoption;
	}
	//	    Replace all

	public WebElement ReplaceAll() {
		WebElement replaceall = driver.findElement(By.xpath("//button[@title='Replace all']"));
		return replaceall;
	}
	public WebElement Undo() {
		WebElement closebutton = driver.findElement(By.xpath("//button[@title='Undo (Ctrl+Z)']"));
		return closebutton;
	}
	
	public WebElement CloseButton() {
		WebElement closebutton = driver.findElement(By.xpath("//button[@title='Close']"));
		return closebutton;
	}


	//validate reference

	public List<WebElement> eachreferencecitation() {
		List<WebElement> eachreferencecitation = driver.findElements(By.xpath("//app-references/div/div[2]/div/div["+Referencevalidate+"]/div[2]/div/a["+ReferenceCitationsvalidate+"]"));
		return eachreferencecitation;
	}

	public WebElement ReferenceIcon() {
		WebElement Referenceicon = driver.findElement(By.xpath("//div[@class='flex flex-col w-full']/a[@id='referenceintro']"));
		return Referenceicon;			
	}
	public List<WebElement> no_of_referencepanel() {
		List<WebElement> no_of_referencepanel = driver.findElements(By.xpath("//app-references/div/div[2]/div/div"));
		return no_of_referencepanel;
	}
	public WebElement warningmsg() {
		WebElement warningmsg = driver.findElement(By.xpath("//div[@id='swal2-html-container']"));
		return warningmsg;			
	}
	public WebElement selectpara13() {
		WebElement selectpara13 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div//div[@class='p'][2]")));
		return selectpara13 ;
	}                                                      
	public WebElement ValidateReferenceicon() {
		WebElement ValidateReferenceicon = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@role='toolbar']/button[@title='Validate Reference (Alt+Shift+J)']")));
		return ValidateReferenceicon ;
	}
	public List<WebElement> no_of_referencebody() {
		List<WebElement> no_of_referencebody = driver.findElements(By.xpath("//a[@data-ref-type='bibr']"));
		return no_of_referencebody;
	}
	public WebElement ReferenceCitation() {
		WebElement ReferenceCitation = driver.findElement(By.xpath("//div[contains(text(),'Add Reference Citation')]"));
		return ReferenceCitation;

	}
	public WebElement SelectReferencedropdown() {
		WebElement SelectReferencedropdown = driver.findElement(By.xpath("//mat-form-field[1]"));
		return SelectReferencedropdown;
	}

	public WebElement optionselectReference() {
		WebElement optionselectReference = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//mat-option[1]")));
		return optionselectReference ;
	}
	public WebElement ReferenceUpdateCitation() {
		WebElement ReferenceUpdateCitation = driver.findElement(By.xpath("//span[text()='Update']"));
		return ReferenceUpdateCitation;
	}
	public List<WebElement> okbutton() {
		List<WebElement> okbutton = driver.findElements(By.xpath("//button[text()='OK']"));
		return okbutton;//button[text()='OK']
	}
	public WebElement Addmultiplecitation() {
		WebElement Addmultiplecitation = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@id='txtMultiple-input']")));
		return Addmultiplecitation ;
	}
	public List<WebElement> Addmultiplecitation1() {
		List<WebElement> Addmultiplecitation = driver.findElements(By.xpath("//input[@id='txtMultiple-input']"));
		return Addmultiplecitation ;
	}
	public WebElement selectref() {
		WebElement selectref = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(" //app-reference-dialog/div/div/div[@class='ng-star-inserted']/mat-form-field[1]")));
		return selectref ;
	}
	public WebElement listofreferenceoption(int multiplecitation) {
		WebElement listofreferenceoption = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='multipleSelectRef-panel']/mat-option["+multiplecitation+"]")));
		return listofreferenceoption ;
	}
	public WebElement listofnamedreferenceoption(int multiplenamedcitation) {
		WebElement listofnamedreferenceoption = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@role='listbox']/mat-option["+multiplenamedcitation+"]")));
		return listofnamedreferenceoption ;
	}
	//spell check

//	public WebElement selectpara13() {
//		WebElement selectpara13 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div[@class='front']/following::div[@class='p' and contains(., 'a')][3]")));
//		return selectpara13 ;
//	}

//	public WebElement iframebodytext() {
//		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='tinydiv_ifr']")));
//		return startproofing ;
//	}

	public List<WebElement> NoOfParagraph() {
		List<WebElement> noofparagraph = driver.findElements(By.xpath("//body[@id='tinymce']/article//following::div[@class='p']"));
		return noofparagraph;
	}
	public List<WebElement> cancellist() {
		List<WebElement> cancellist = driver.findElements(By.xpath("//span[text()='Cancel']"));
		return cancellist;
	}
	public WebElement SelectSpellcheckIcon() {
		WebElement SelectSpellcheckIcon = driver.findElement(By.xpath("//div[@role='toolbar']/button[@title='Spell Check (Alt+Shift+S)']"));
		return SelectSpellcheckIcon;
	}

	public WebElement EnableSpellcheck() {
		WebElement EnableSpellcheck = driver.findElement(By.xpath("//div[@title='Enable SpellCheck']"));
		return EnableSpellcheck;
	}

	public WebElement SpellcheckCommentWarning() {
		WebElement SpellcheckCommentWarning = driver.findElement(By.xpath("//div[@id='swal2-html-container']/p"));
		return SpellcheckCommentWarning;

	}

	public WebElement LanguageUS() {
		WebElement LanguageUS = driver.findElement(By.xpath("//input[@value='en_US']"));
		return LanguageUS;
	}

	public WebElement LanguageGB() {
		WebElement LanguageGB = driver.findElement(By.xpath("//input[@value='en_GB']"));
		return LanguageGB;
	}

	public WebElement OKbutton() {
		WebElement OKbutton = driver.findElement(By.xpath("//button[@style='display: inline-block;']"));
		return OKbutton;
	}

	public WebElement No_oF_Selection() {
		WebElement No_oF_Selection = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='txtspellCheck']/div[2]")));
		return No_oF_Selection;
	}

	public WebElement ClickSuggestionButton() {
		WebElement ClickSuggestionButton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//app-spell-check/div/div[2]/div/div[1]/div[2]/div/div/div/button")));
		return ClickSuggestionButton;
	}

	public WebElement SelectSuggestionOptions() {
		WebElement SelectSuggestionOptions = driver.findElement(By.xpath("//div[@class='mt-2']/ul/li[1]"));
		return SelectSuggestionOptions;
	}

}

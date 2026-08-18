package nReport_POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import nReport_Utility.NReport_Runner;

public class NReport_FigTable_POM extends NReport_Runner{
	public WebElement figurereplacementicon() {
		WebElement figurereplacementicon = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@id, 'fig1-')]/div/span[@class='hover fig-replace-icon']")));
		return figurereplacementicon ;
	}
	public WebElement choosefile() {
		WebElement choosefile = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//label[@id='dropzone-label']")));
		return choosefile ;
	}
	public WebElement Update() {
		WebElement Update = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Update']")));
		return Update ;
	}
	public WebElement okbutton() {
		WebElement okbutton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[text()='OK']")));
		return okbutton ;
	}
	public WebElement tabledata() {
		WebElement tabledata = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@id, 'table1-')]/alternatives/table/tbody/tr[1]/td[1]")));
		return tabledata ;
	}
	public WebElement iframebodytext() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='tinydiv_ifr']")));
		return startproofing ;
	}
	public WebElement TableFootNote() {
		WebElement TableFootNote = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Table FootNote ']")));
		return TableFootNote ;
	}
	public WebElement selectlabletype() {
		WebElement selectlabletype = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//select[@id='tblfootnote_labeltype']")));
		return selectlabletype ;
		//Alpha //No label
	}
	public WebElement textareatablefootnote() {
		WebElement textareatablefootnote = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//textarea[@id='tblfootnote_text']")));
		return textareatablefootnote ;
	}
	public WebElement addtablefootnote() {
		WebElement addtablefootnote = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Add']")));
		return addtablefootnote ;
	}
	public WebElement tabledata2() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[starts-with(@id, 'table1-')]/alternatives/table/tbody/tr[2]/td[1]")));
		return startproofing ;
	}
	public WebElement stproofing() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return startproofing ;
	}	public WebElement staproofing() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return startproofing ;
	}
	public WebElement startprofing() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return startproofing ;
	}
	public WebElement startoofing() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return startproofing ;
	}
	public WebElement startofing() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return startproofing ;
	}
}

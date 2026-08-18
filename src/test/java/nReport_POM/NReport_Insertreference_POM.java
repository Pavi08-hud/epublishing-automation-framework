package nReport_POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import nReport_Utility.NReport_Runner;

public class NReport_Insertreference_POM extends NReport_Runner{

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
	public WebElement cofirqmdelete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return confirmdelete;
	}
	public WebElement irmdeqlete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return confirmdelete;
	}
	public WebElement cofirwdelete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return confirmdelete;
	}
	public WebElement irmdeete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return confirmdelete;
	}
	public WebElement cofirdelete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return confirmdelete;
	}
	public WebElement irete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return confirmdelete;
	}
	public WebElement coelete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return confirmdelete;
	}
	public WebElement delete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return confirmdelete;
	}
	public WebElement crmdelete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return confirmdelete;
	}
	public WebElement irmdete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return confirmdelete;
	}
	public WebElement cofelete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return confirmdelete;
	}
	public WebElement irmlete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return confirmdelete;
	}
	public WebElement h() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return confirmdelete;
	}
	public WebElement irmete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return confirmdelete;
	}
}

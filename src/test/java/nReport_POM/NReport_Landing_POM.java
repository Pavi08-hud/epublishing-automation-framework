package nReport_POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import nReport_Utility.NReport_Runner;

public class NReport_Landing_POM extends NReport_Runner{

	public List<WebElement> no_of_button(){
		List<WebElement> no_of_button = driver.findElements(By.xpath("//button[text()=' START PROOFING ']"));
		return no_of_button ;
	}
	
	public List<WebElement> helpvideo(){
		
		List<WebElement> no_of_button = driver.findElements(By.xpath("//h3[text()='Help Video Links']/parent::section/div/div/div/ul/li/a/span[2]"));
		return no_of_button ;
	}
	public WebElement helpvideotext(){
		
		WebElement helpvideotext = driver.findElement(By.xpath("//h3[text()='Help Video Links']/parent::section/div/div/div/ul/li["+helpvideocon+"]/a/span[2]"));
		return helpvideotext ;
	}
	public WebElement startproofing() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='w-full flex justify-center']/button")));
		return startproofing ;
	}
	public WebElement cancelbutton() {
		WebElement cancelbutton = driver.findElement(By.xpath("//*[@class='introjs-tooltipbuttons']/a[2]"));
		return cancelbutton ;
	}
	public List<WebElement> okbutton() {
		List<WebElement> okbutton = driver.findElements(By.xpath("//button[text()='OK']"));
		return okbutton;//button[text()='OK']
	}
	public WebElement cancel_button() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@role='dialog']/div[1]/a")));
		return startproofing ;
	}

	public WebElement closearticleinfo() {
		WebElement closearticleinfo = driver.findElement(By.xpath("//a[@title='Close']"));
		return closearticleinfo ;
	}
	public List<WebElement> Closefind() {
		List<WebElement> okbutton = driver.findElements(By.xpath("//button[@title='Close']"));
		return okbutton;
	}
	public List<WebElement> Closecomment() {
		List<WebElement> okbutton = driver.findElements(By.xpath("//a[@type='button']"));
		return okbutton;
	}
	public List<WebElement> Closeinsert() {
		List<WebElement> okbutton = driver.findElements(By.xpath("//span[text()='Close']"));
		return okbutton;
	}
	public List<WebElement> cleanviewclose() {
		List<WebElement> cleanviewclose = driver.findElements(By.xpath("//button[@title='Close' and text()='Close']"));
		return cleanviewclose;
	}
	public List<WebElement> no_of_linksinstartproofing(){
		List<WebElement> no_of_linksinstartproofing = driver.findElements(By.xpath("//app-root/app-home/app-home-header/following::a"));
		return no_of_linksinstartproofing ;
	}
	public List<WebElement> linksinstartproofing(){
		List<WebElement> linksinstartproofing = driver.findElements(By.xpath("//app-root/app-home/app-home-header/following::a["+SPlinks+"]"));
		return linksinstartproofing ;
	}
	public List<WebElement> cancelpreview(){
		List<WebElement> linksinstartproofing = driver.findElements(By.xpath("//button/span[text()='Cancel']"));
		return linksinstartproofing ;
	}
	public WebElement cancelpreview1() {
		WebElement cancelpreview = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button/span[text()='Cancel']")));
		return cancelpreview;
	}
}

package nReport_POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import nReport_Utility.NReport_Runner;

public class NReport_AQ_POM extends NReport_Runner{

	public WebElement AQicon() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='flex flex-col w-full']/a[@id='authorqueryintro']")));
		return startproofing ;
	}
	public WebElement allAQ() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='txtAuthorquries']/div[2]/div[2]/div/input")));
		return startproofing ;
	}
	public List<WebElement> noofAQ() {
		List<WebElement> startproofing = driver.findElements(By.xpath("//div[@id='txtAuthorquries']//following::input"));
		return startproofing ;
	}
	public List<WebElement> closesidepanel() {
		List<WebElement> closesidepanel = driver.findElements(By.xpath("//app-sidebar/div/div/div/a[1]"));
		return closesidepanel ;
	}
	public List<WebElement> resolveofAQ() {
		List<WebElement> startproofing = driver.findElements(By.xpath("//div[@id='txtAuthorquries']/div["+t+"]/div[2]/div/input"));
		return startproofing ;
	}
	public WebElement closepanel() {
		WebElement closepanel = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//app-sidebar/div/div/div[1]/a[1]")));
		return closepanel ;
	}
	public List<WebElement> AQcomment() {
		List<WebElement> closepanel = driver.findElements(By.xpath("//div[@id='txtAuthorquries']/div["+t+"]/div[2]/div[2]/button[1]"));
		return closepanel ;//div[@id='txtAuthorquries']/div[1]/div[2]/div[2]/button[1]
	}
	public List<WebElement> AQattachment() {
		List<WebElement> closepanel = driver.findElements(By.xpath("//div[@id='txtAuthorquries']/div["+t+"]/div[2]/div[2]/button[2]"));
		return closepanel ;//div[@id='txtAuthorquries']/div["+t+"]/div[1]/div/a[2]
	}
	public WebElement AQcommentbox() {
		WebElement AQcommentbox = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//textarea[@id='message']")));
		return AQcommentbox ;
	}
	public WebElement AQcommentboxsubmit() {
		WebElement AQcommentboxsubmit = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[@type='submit']")));
		return AQcommentboxsubmit ;
	}
	public WebElement choosefile() {
		WebElement choosefile = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='displayUpload']/a/div/label")));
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

}

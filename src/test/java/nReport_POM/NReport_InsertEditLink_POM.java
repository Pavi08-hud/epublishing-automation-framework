package nReport_POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import nReport_Utility.NReport_Runner;

public class NReport_InsertEditLink_POM extends NReport_Runner{

	public WebElement iframebodytext() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='tinydiv_ifr']")));
		return startproofing ;
	}
	public List<WebElement> no_of_para() {
		List<WebElement> startproofing = driver.findElements(By.xpath("//body[@id='tinymce']/article//following::div[@class='p']"));
		return startproofing ;
	}
	public WebElement selectpara1() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div/following::div[@class='p']/span[text()='We collected 10 eggs from each of 663 DSPR population A RILs, raised them in standard Drosophila media bottles, and placed adult progeny in a population cage. The population was provisioned weekly with fresh media in bottles and maintained for 64 weeks before egg collection for the first replicate of the zinc selection X-QTL assay (see below). Assuming the population experienced one generation every 2 weeks, we estimate that the 12 X-QTL replicates were executed 31 to 36 generations following base population founding. This is many more than the 4 generations of interbreeding that simulations indicate are necessary to limit false positives due to long-range linkage disequilibrium']")));
		return startproofing ;
	}
	public WebElement Insert_Edit_Link() {
		WebElement Insert_Edit_Link = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@role='toolbar']/button[@title='Insert/Edit Link (Ctrl+Shift+K)']")));
		return Insert_Edit_Link ;
	}
	public List<WebElement> okbutton() {
		List<WebElement> okbutton = driver.findElements(By.xpath("//button[text()='OK']"));
		return okbutton;
	}
	public WebElement insertURL() {
		WebElement element = driver.findElement(By.xpath("//textarea[@id='txtURL']"));
		return element ;
	}
	public WebElement insertURLtext() {
		WebElement insertURLtext = driver.findElement(By.xpath("//input[@id='txtLink']"));
		return insertURLtext ;
	}
	public WebElement insertURLClose() {
		WebElement insertURLClose = driver.findElement(By.xpath("//span[text()='Close']"));
		return insertURLClose ;
	}
	public WebElement insertURLCheckURL() {
		WebElement element = driver.findElement(By.xpath("//span[text()='Check URL']"));
		return element ;
	}
	public WebElement Insertbutton() {
		WebElement Insertbutton = driver.findElement(By.xpath("//span[text()='Insert']"));
		return Insertbutton ;
	}
	public WebElement messagetype() {
		WebElement messagetype = driver.findElement(By.xpath("//div[@aria-labelledby='swal2-title']/h2"));
		return messagetype ;
	}
	public WebElement messageforaction() {
		WebElement element = driver.findElement(By.xpath("//div[@aria-labelledby='swal2-title']/div[@id='swal2-html-container']"));
		return element ;
	}
	public WebElement CloseMenu() {
		WebElement CloseMenu = driver.findElement(By.xpath("//div[@mattooltip='Close Menu']"));
		return CloseMenu ;
	}
	public WebElement e() {
		WebElement element = driver.findElement(By.xpath(""));
		return element ;
	}
	public WebElement m() {
		WebElement element = driver.findElement(By.xpath(""));
		return element ;
	}
}

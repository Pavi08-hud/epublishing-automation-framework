package nReport_POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import nReport_Utility.NReport_Runner;

public class NReport_Edithistory_POM extends NReport_Runner{

	public WebElement Edithistoryicon() {
		WebElement Edithistoryicon = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='flex flex-col w-full']/a[@id='edithistoryintro']")));
		return Edithistoryicon ;
	}
	public WebElement actionfeature() {
		WebElement actionfeature = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='txtEdithistory']/div/div[last()]/a/div/div[2]/div[1]")));
		return actionfeature ;//div[@id='txtEdithistory']/div/div[2]/a/div/div[2]/div[1]
		                      //div[@id='txtEdithistory']/div/div[1]/a/div/div[2]/div[1]
	}
	public List<WebElement> selectpara1() {
		List<WebElement> no_of_Figurebody = driver.findElements(By.xpath("//body[@id='tinymce']/article/div[@class='body']//div[@class='p'][1]"));
		return no_of_Figurebody;
	}
	public List<WebElement> selectpara5() {
		List<WebElement> no_of_Figurebody = driver.findElements(By.xpath("//body[@id='tinymce']/article/div[@class='body']/p[1]"));
		return no_of_Figurebody;
	}
	public List<WebElement> selectpara_ul() {
		List<WebElement> no_of_Figurebody = driver.findElements(By.xpath("//body[@id='tinymce']/article/div[@class='body']//div[@class='p' and (count(.//a)=1 or count(.//a)=2)]"));
		return no_of_Figurebody;
	}
	public WebElement editedtext() {
		WebElement editedtext = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='txtEdithistory']/div/div[last()]/a/div/div[2]/div[2]")));
		return editedtext ;
	}
	public WebElement timesort() {
		WebElement timesort = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='txtEdithistory']/div/div[1]/div/div[2]")));
		return timesort ;
	}
	public WebElement stageowner() {
		WebElement stageowner = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='txtEdithistory']/div/div[last()]/a/div/div[1]/div[1]")));
		return stageowner ;
	}
	public WebElement timestamp() {
		WebElement timestamp = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='txtEdithistory']/div/div[last()]/a/div/div[1]/div[2]")));
		return timestamp ;
	}
	public WebElement Rejectchange() {
		WebElement Rejectchange = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='txtEdithistory']/div/div[last()]/a/div/div[1]/div[2]/*[@matTooltip='Reject Change']")));
		return Rejectchange ;
	}
	public List<WebElement> actionfeaturelist() {
		List<WebElement> actionfeaturelist = driver.findElements(By.xpath("//div[@id='txtEdithistory']/div/div[last()]/a/div/div[2]/div[1]"));
		return actionfeaturelist ;
	}
	public List<WebElement> editedtextlist() {
		List<WebElement> editedtextlist = driver.findElements(By.xpath("//div[@id='txtEdithistory']/div/div[last()]/a/div/div[2]/div[2]"));
		return editedtextlist ;
	}
	public List<WebElement> stageownerlist() {
		List<WebElement> stageownerlist = driver.findElements(By.xpath("//div[@id='txtEdithistory']/div/div[last()]/a/div/div[1]/div[1]"));
		return stageownerlist ;
	}
	public List<WebElement> timestamplist() {
		List<WebElement> timestamplist = driver.findElements(By.xpath("//div[@id='txtEdithistory']/div/div[last()]/a/div/div[1]/div[2]"));
		return timestamplist ;
	}
	public WebElement iframebodytext() {
		WebElement startproofing = driver.findElement(By.xpath("//iframe[@id='tinydiv_ifr']"));
		return startproofing ;
	}
	public List<WebElement> no_of_para() {
		List<WebElement> startproofing = driver.findElements(By.xpath("//body[@id='tinymce']/article//following::div[@class='p']"));
		return startproofing ;
	}
//	public List<WebElement> selectpara1() {
//		List<WebElement> selectpara1 = driver.findElements(By.xpath("//body[@id='tinymce']/article/div[@class='body']//div[@class='p' and not(.//a)][1]"));
//		                                                                                                      //body[@id='tinymce']/article/div[@class='body']//div[@class='p' and not(.//a)][1]
//		return selectpara1 ;
//	}
//	public WebElement selectpara1() {
//		WebElement selectpara1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div/following::div[@class='p' and not(*)][1]")));
//		return selectpara1 ;
//	}
//	public List<WebElement> selectpara_ul() {
//		List<WebElement> selectpara1 = driver.findElements(By.xpath("//body[@id='tinymce']/article/div[@class='body']//div[@class='p' and (count(.//a)=1 or count(.//a)=2)]"));
//		return selectpara1 ;
//	}
	public List<WebElement> selectpara_ul2() {
		List<WebElement> selectpara1 = driver.findElements(By.xpath("//body[@id='tinymce']/article/div[@class='body']//div[@class='p'][4]"));
		return selectpara1 ;
	}
	public WebElement sepanel() {
		WebElement closepanel = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return closepanel ;
	}
	public WebElement clel() {
		WebElement closepanel = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return closepanel ;
	}
	public WebElement CloseMenu() {
		WebElement CloseMenu = driver.findElement(By.xpath("//div[@mattooltip='Close Menu']"));
		return CloseMenu ;
	}
}

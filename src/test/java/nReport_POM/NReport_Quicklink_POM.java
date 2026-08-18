package nReport_POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import nReport_Utility.NReport_Runner;

public class NReport_Quicklink_POM extends NReport_Runner{

	public WebElement QuickLink() {
		WebElement quicklink = driver.findElement(By.xpath("//div[@class='flex flex-col w-full']/a[5]"));
		return quicklink;
	}

	public WebElement InsideQuickLinkLevel1() {
		WebElement insidequicklinklevel1 = driver.findElement(By.xpath("/html/body/app-root/app-layouts/div/app-sidebar/div/app-submenu/app-quick-links/div/div[2]/div/div[1]/div/a/span[2]"));
		return insidequicklinklevel1;
	}

	public WebElement InsideQuickLinkLevel2() {
		WebElement insidequicklinklevel2 = driver.findElement(By.xpath("/html/body/app-root/app-layouts/div/app-sidebar/div/app-submenu/app-quick-links/div/div[2]/div/div[2]/div/a/span[2]"));
		return insidequicklinklevel2;
	}

	public WebElement InsideQuickLinkLevel3() {
		WebElement insidequicklinklevel3 = driver.findElement(By.xpath("/html/body/app-root/app-layouts/div/app-sidebar/div/app-submenu/app-quick-links/div/div[2]/div/div[3]/div/a/span[2]"));
		return insidequicklinklevel3;
	}

	public WebElement InsideQuickLinkLevel4() {
		WebElement insidequicklinklevel4 = driver.findElement(By.xpath("/html/body/app-root/app-layouts/div/app-sidebar/div/app-submenu/app-quick-links/div/div[2]/div/div[4]/div/a/span[2]"));
		return insidequicklinklevel4;
	}

	public WebElement InsideQuickLinkLevel5() {
		WebElement insidequicklinklevel5 = driver.findElement(By.xpath("/html/body/app-root/app-layouts/div/app-sidebar/div/app-submenu/app-quick-links/div/div[2]/div/div[5]/div/a/span[2]"));
		return insidequicklinklevel5;
	}

	public WebElement InsideQuickLinkLevel6() {
		WebElement insidequicklinklevel6 = driver.findElement(By.xpath("/html/body/app-root/app-layouts/div/app-sidebar/div/app-submenu/app-quick-links/div/div[2]/div/div[6]/div/a/span[2]"));
		return insidequicklinklevel6;
	}
	//		Random Paragraph
	public List<WebElement> OneNoOfParagraph() {
		List<WebElement> onenoofparagraph = driver.findElements(By.xpath("//body[@id='tinymce']/article//following::div[@class='p']"));
		return onenoofparagraph;
	}
	public List<WebElement> noofheading() {
		List<WebElement> listofheading = driver.findElements(By.xpath("//app-quick-links/div/div[2]/div/div"));
		return listofheading;
	}
	public List<WebElement> listofheadingclick() {
		List<WebElement> listofheading = driver.findElements(By.xpath("//app-quick-links/div/div[2]/div/div["+heading+"]"));
		return listofheading;
	}
	public List<WebElement> listofsubheading() {
		List<WebElement> onenoofparagraph = driver.findElements(By.xpath("//app-quick-links/div/div[2]/div/div["+quicklink+"]/div/ul/li["+subheading+"]"));
		return onenoofparagraph;
	}
	public List<WebElement> noofsubheading() {
		List<WebElement> listofheading = driver.findElements(By.xpath("//app-quick-links/div/div[2]/div/div/div/ul/li"));
		return listofheading;
	}

	//		 public WebElement NumberOfPara1() {
	//				WebElement numberofpara1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article//following::div[@class='p']["+randomInt6+"]")));
	//				return numberofpara1;
	//			}
}

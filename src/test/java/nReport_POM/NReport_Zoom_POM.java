package nReport_POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import nReport_Utility.NReport_Runner;

public class NReport_Zoom_POM extends NReport_Runner{

	public WebElement zoomtext() {
		WebElement zoomtext = driver.findElement(By.xpath("//app-header/div/div[2]/div[1]/a"));
		return zoomtext ;
	}
	public WebElement zoomout() {
		WebElement zoomout = driver.findElement(By.xpath("//div[@role='toolbar']/button[@title='Zoom-Out (Ctrl+Shift+Y)']"));
		return zoomout ;
	}
	public WebElement ZoomNeutral() {
		WebElement ZoomNeutral = driver.findElement(By.xpath("//div[@role='toolbar']/button[@title='Zoom-Neutral (Ctrl+0)']"));
		return ZoomNeutral ;
	}
	public WebElement zoomin() {
		WebElement zoomin = driver.findElement(By.xpath("//div[@role='toolbar']/button[@title='Zoom-In (Ctrl+Shift+Z)']"));
		return zoomin ;
	}
	public WebElement closearticlinfo() {
		WebElement closearticleinfo = driver.findElement(By.xpath(""));
		return closearticleinfo ;
	}
	public WebElement closeleinfo() {
		WebElement closearticleinfo = driver.findElement(By.xpath(""));
		return closearticleinfo ;
	}
	public WebElement closarticlinfo() {
		WebElement closearticleinfo = driver.findElement(By.xpath(""));
		return closearticleinfo ;
	}
	public WebElement closearicleinfo() {
		WebElement closearticleinfo = driver.findElement(By.xpath(""));
		return closearticleinfo ;
	}
}

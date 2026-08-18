package nReport_POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import nReport_Utility.NReport_Runner;

public class NReport_Figure_POM extends NReport_Runner{

	public List<WebElement> no_of_Figure() {
		List<WebElement> no_of_Equation = driver.findElements(By.xpath("//body[@id='tinymce']/article//div[@class='fig']"));
		return no_of_Equation ;
	}
	public List<WebElement> figurelist() {
		List<WebElement> no_of_Equation = driver.findElements(By.xpath("//body[@id='tinymce']/article/div/following::div[@class='fig']"));
		return no_of_Equation ;
	}
	public List<WebElement> no_of_Figureinpanel() {
		List<WebElement> no_of_Equationinpanel = driver.findElements(By.xpath("//app-figures/div/div[2]/div/div"));
		return no_of_Equationinpanel ;
	}
	public List<WebElement> listFigureinpanel() {
		List<WebElement> listEquationinpanel = driver.findElements(By.xpath("//app-figures/div/div[2]/div/div["+figureinpanellist+"]"));
		return listEquationinpanel ;
	}
	public List<WebElement> no_of_figurecitationinpanel() {
		List<WebElement> no_of_Equation = driver.findElements(By.xpath("//app-figures/div/div[2]/div/div/div[2]/div[2]/a"));
		//
		return no_of_Equation ;
	}
	public List<WebElement> no_of_figurecitationinbody() {
		List<WebElement> no_of_Equation = driver.findElements(By.xpath("//a[@data-ref-type='fig']"));
		return no_of_Equation ;
	}
	public List<WebElement> withsectionfigurecitation() {
		List<WebElement> withsectionfigurecitation = driver.findElements(By.xpath("//body[@id='tinymce']/article/div[@class='body']/div["+secfirstfigurecitationsection+"]/div["+secfirstfigurecitationsec+"]/div[@class='p']["+secfigurecitationpara+"]/a[@data-ref-type='fig']["+secfirstfigurecitationpara+"]"));
		return withsectionfigurecitation ;
	}
	public List<WebElement> tochoosefirstfigurecitation() {
		List<WebElement> tochoosefirstfigurecitation = driver.findElements(By.xpath("//body[@id='tinymce']/article/div[@class='body']/div["+firstfigurecitationsection+"]/div[@class='p']["+figurecitationpara+"]/a[@data-ref-type='fig']["+firstfigurecitationpara+"]"));
		return tochoosefirstfigurecitation;
		//body[@id='tinymce']/article/div[@class='body']/div[1]/div[@class='p'][4]/span/a[@data-ref-type='fig']
	}
	public List<WebElement> eachfigurecitation() {
		List<WebElement> no_of_Equation = driver.findElements(By.xpath("//app-figures/div/div[2]/div/div["+figure+"]/div[2]/div[2]/a["+figurecitations+"]"));
		return no_of_Equation ;
	}
	public WebElement selectpara13() {
		WebElement selectpara13 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div/following::div[@class='p']/span[text()='We collected 10 eggs from each of 663 DSPR population A RILs, raised them in standard Drosophila media bottles, and placed adult progeny in a population cage. The population was provisioned weekly with fresh media in bottles and maintained for 64 weeks before egg collection for the first replicate of the zinc selection X-QTL assay (see below). Assuming the population experienced one generation every 2 weeks, we estimate that the 12 X-QTL replicates were executed 31 to 36 generations following base population founding. This is many more than the 4 generations of interbreeding that simulations indicate are necessary to limit false positives due to long-range linkage disequilibrium']")));
		return selectpara13 ;
	}
	public WebElement iframebodytext() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='tinydiv_ifr']")));
		return startproofing ;
	}
	public WebElement Figure1() {
		WebElement Figure1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div/following::div[@class='fig'][5]")));
		return Figure1 ;
	}
	public WebElement figureicon() {
		WebElement equationicon = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='flex flex-col w-full']/a[@id='figureintro']")));
		return equationicon ;
	}
	public List<WebElement> no_of_para() {
		List<WebElement> startproofing = driver.findElements(By.xpath("//body[@id='tinymce']/article/div[@class='front']/following::div[@class='p']"));
		return startproofing ;
	}
	public List<WebElement> Figur1() {
		List<WebElement> no_of_Equation = driver.findElements(By.xpath(""));
		return no_of_Equation ;
	}
	public WebElement figurecitationicon() {
		WebElement figurecitationicon = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Add Figure Citation ']")));
		return figurecitationicon ;
	}
	public WebElement selectfiguredrodown() {
		WebElement selectfiguredrodown = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='ng-star-inserted']/mat-form-field[1]")));
		return selectfiguredrodown ;
	}
	public WebElement optionselectfigure() {
		WebElement optionselectfigure = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//mat-option[1]")));
		return optionselectfigure ;
	}
	public WebElement updatefigure() {
		WebElement updatefigure = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Update']")));
		return updatefigure ;
	}
	public WebElement sectionpresent() {
		WebElement sectionpresent = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div[@class='body']/div/div/div[@class='p']/a[@data-ref-type='fig']")));
		return sectionpresent ;
	}
	public WebElement figurecitation1() {
		WebElement figurecitation1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@data-ref-type='fig' and @data-username='AUTHOR'][1]")));
		return figurecitation1 ;
	}
	public WebElement DeleteCitation() {
		WebElement DeleteCitation = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Delete Citation']")));
		return DeleteCitation ;
	}
	public WebElement confirmdelete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[text()='OK']")));
		return confirmdelete ;
	}

}

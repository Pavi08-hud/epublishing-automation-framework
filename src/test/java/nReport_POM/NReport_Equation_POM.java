package nReport_POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import nReport_Utility.NReport_Runner;

public class NReport_Equation_POM extends NReport_Runner{

	public List<WebElement> no_of_Equation() {
		List<WebElement> no_of_Equation = driver.findElements(By.xpath("//body[@id='tinymce']/article//div[@class='MathJax_Display']"));
		return no_of_Equation ;
	}
	public List<WebElement> Equationlist() {
		List<WebElement> no_of_Equation = driver.findElements(By.xpath("//body[@id='tinymce']/article/div/following::div[@class='MathJax_Display']["+Equationinpanellist+"]"));
		return no_of_Equation ;
	}
	public List<WebElement> no_of_Equationinpanel() {
		List<WebElement> no_of_Equationinpanel = driver.findElements(By.xpath("//app-equatuions/div/div[2]/div/div"));
		return no_of_Equationinpanel ;
	}
	public List<WebElement> listEquationinpanel() {
		List<WebElement> listEquationinpanel = driver.findElements(By.xpath("//app-equatuions/div/div[2]/div/div["+Equationinpanellist+"]"));
		return listEquationinpanel ;
	}
	public List<WebElement> no_of_citationinpanel() {
		List<WebElement> no_of_Equation = driver.findElements(By.xpath("//app-equatuions/div/div[2]/div/div/div/div[2]/div/a"));
		return no_of_Equation ;
	}
	public List<WebElement> no_of_citationinbody() {
		List<WebElement> no_of_Equation = driver.findElements(By.xpath("//a[@data-ref-type='disp-formula']"));
		return no_of_Equation ;
	}
	public List<WebElement> eachcitation() {
		List<WebElement> no_of_Equation = driver.findElements(By.xpath("//app-equatuions/div/div[2]/div/div["+equations+"]/div[1]/div/div/a["+citations+"]"));
		return no_of_Equation ;
	}
	public List<WebElement> alleditbutton() {
		List<WebElement> alleditbutton = driver.findElements(By.xpath("//app-equatuions/div/div[2]/div/div["+editbuttonint+"]/div/div[1]/div/button"));
		return alleditbutton ;
	}

	public List<WebElement> ifhon() {
		List<WebElement> no_of_Equation = driver.findElements(By.xpath(""));
		return no_of_Equation ;
	}
	public List<WebElement> gfion() {
		List<WebElement> no_of_Equation = driver.findElements(By.xpath(""));
		return no_of_Equation ;
	}
	
	public WebElement iframebodytext() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='tinydiv_ifr']")));
		return startproofing ;
	}
	public WebElement equationicon() {
		WebElement equationicon = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='flex flex-col w-full']/a[@id='equationsintro']")));
		return equationicon ;
	}
	public WebElement figureicon() {
		WebElement equationicon = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='flex flex-col w-full']/a[@id='figureintro']")));
		return equationicon ;
	}
	public WebElement altbutton() {
		WebElement editbutton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//app-equatuions/div/div[2]/div/div/div/div[1]/div[2]/button")));
		return editbutton ;
	}
	public WebElement equation1() {
		WebElement equation1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@data-ref-type='disp-formula' and @data-username='AUTHOR'][1]")));
		return equation1 ;
	}
	public WebElement Editbutton() {
		WebElement Editbutton = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//app-equatuions/div/div[2]/div/div[1]/div[1]/div/div/button")));
		return Editbutton ;
	}
	public WebElement equationupdate() {
		WebElement equationupdate = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Update']")));
		return equationupdate ;
	}
	public WebElement equationcancel() {
		WebElement equationupdate = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Cancel']")));
		return equationupdate ;
	}
	public WebElement selectpara13() {
		WebElement selectpara13 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div/following::div[@class='p']/span[text()='We collected 10 eggs from each of 663 DSPR population A RILs, raised them in standard Drosophila media bottles, and placed adult progeny in a population cage. The population was provisioned weekly with fresh media in bottles and maintained for 64 weeks before egg collection for the first replicate of the zinc selection X-QTL assay (see below). Assuming the population experienced one generation every 2 weeks, we estimate that the 12 X-QTL replicates were executed 31 to 36 generations following base population founding. This is many more than the 4 generations of interbreeding that simulations indicate are necessary to limit false positives due to long-range linkage disequilibrium']")));
		return selectpara13 ;
	}
	public WebElement selectpara14() {
		WebElement selectpara13 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div[@class='front']/following::div[@class='p']["+addeqci2+"]")));
		return selectpara13 ;
	}
	public List<WebElement> no_of_para() {
		List<WebElement> startproofing = driver.findElements(By.xpath("//body[@id='tinymce']/article/div[@class='front']/following::div[@class='p']"));
		return startproofing ;
	}
	public List<WebElement> okbutton() {
		List<WebElement> okbutton = driver.findElements(By.xpath("//button[text()='OK']"));
		return okbutton;
	}
	public WebElement AddEquationCitation() {
		WebElement AddEquationCitation = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='Add Equation Citation ']")));
		return AddEquationCitation ;
	}
	public WebElement Selectequation() {
		WebElement Selectequation = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//app-equation-dialog/div/div/div[3]/mat-form-field[1]")));
		return Selectequation ;
	}
	public WebElement equationcitationtext() {
		WebElement equationcitationtext = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//app-equation-dialog/div/div/div[3]/mat-form-field[2]")));
		return equationcitationtext ;
	}
	public WebElement Selectequationoption() {
		WebElement Selectequationoption = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//mat-option[1]")));
		return Selectequationoption ;
	}
	public WebElement DeleteCitation() {
		WebElement DeleteCitation = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Delete Citation']")));
		return DeleteCitation ;
	}
	public WebElement confirmdelete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[text()='OK']")));
		return confirmdelete ;
	}
	public WebElement ceflecl() {
		WebElement closefepanel = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return closefepanel ;
	}
	public WebElement ceflel() {
		WebElement closepanel = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("")));
		return closepanel ;
	}
}

package nReport_POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import nReport_Utility.NReport_Runner;

public class Nreport_Table_POM extends NReport_Runner{

	public WebElement iframebodytext() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='tinydiv_ifr']")));
		return startproofing ;
	}



	public List<WebElement> no_of_tablebody() {
		List<WebElement> no_of_tablebody = driver.findElements(By.xpath("//body[@id='tinymce']/article//div[@class='table-wrap']"));
		return no_of_tablebody;
	}
	public WebElement Tableleftpanel() {
		WebElement tableleftpanel = driver.findElement(By.xpath("//div[@class='flex flex-col w-full']/a[@id='tableintro']"));
		return tableleftpanel;
	}
	public List<WebElement> MulitpleTableSelection() {
		List<WebElement> multipletableselection = driver.findElements(By.xpath("//app-table-list/div/div[2]/div/div"));
		return multipletableselection;
		//			Tableleftpanel
	}

	public List<WebElement> TableList01() {
		List<WebElement> tablelist01 = driver.findElements(By.xpath("//app-table-list/div/div[2]/div/div["+MutipleTableList+"]"));
		return tablelist01;
	}


	public List<WebElement> no_of_tablepanel() {
		List<WebElement> no_of_tablebody = driver.findElements(By.xpath("//app-table-list/div/div[2]/div/div"));
		return no_of_tablebody;
	}
	public List<WebElement> no_of_tablecitationinbody() {
		List<WebElement> no_of_tablecitationinbody = driver.findElements(By.xpath("//a[@data-ref-type='table']"));
		return no_of_tablecitationinbody;
	}
	public List<WebElement> no_of_tablecitationinpanel() {
		List<WebElement> no_of_tablecitationinpanel = driver.findElements(By.xpath("//app-table-list/div/div[2]/div/div/div[2]/div/a"));
		return no_of_tablecitationinpanel;
	}

	public List<WebElement> eachTablecitation() {
		List<WebElement> eachTablecitation = driver.findElements(By.xpath("//app-table-list/div/div[2]/div/div["+table+"]/div[2]/div/a["+tablecitations+"]"));
		return eachTablecitation;
	}

	public WebElement selectpara13() {
		WebElement selectpara13 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div/following::div[@class='p']/span[text()='We collected 10 eggs from each of 663 DSPR population A RILs, raised them in standard Drosophila media bottles, and placed adult progeny in a population cage. The population was provisioned weekly with fresh media in bottles and maintained for 64 weeks before egg collection for the first replicate of the zinc selection X-QTL assay (see below). Assuming the population experienced one generation every 2 weeks, we estimate that the 12 X-QTL replicates were executed 31 to 36 generations following base population founding. This is many more than the 4 generations of interbreeding that simulations indicate are necessary to limit false positives due to long-range linkage disequilibrium']")));
		return selectpara13 ;
	}

	public WebElement TableCitation() {
		WebElement tablecitation = driver.findElement(By.xpath("//div[text()='Add Table Citation ']"));
		return tablecitation;
		//div[@title='Add Table Citation ']
	}

	public WebElement SelectTabledropdown() {
		WebElement selecttabledropdown = driver.findElement(By.xpath("//div[@class='ng-star-inserted']/mat-form-field[1]"));
		return selecttabledropdown;
	}

	public WebElement CitationText() {
		WebElement citationtext = driver.findElement(By.xpath("//*[@id=\"mat-input-0\"]"));
		return citationtext;
	}
	public WebElement TableUpdateCitation() {
		WebElement tableupdatecitation = driver.findElement(By.xpath("//span[normalize-space()='Update']"));
		return tableupdatecitation;
	}

	public WebElement Tablecitation1() {
		WebElement Tablecitation1 = driver.findElement(By.xpath("//a[@data-ref-type='table' and @data-username='AUTHOR'][1]"));
		return Tablecitation1;
	}

	public WebElement DeleteCitation() {
		WebElement DeleteCitation = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Delete Citation']")));
		return DeleteCitation ;
	}
	public WebElement confirmdelete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[text()='OK']")));
		return confirmdelete ;
	}
	//		/html/body/div[7]/div/div[6]/button[1]

	public WebElement optionselectTable() {
		WebElement optionselectTable = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//mat-option[1]")));
		return optionselectTable ;
	}

}

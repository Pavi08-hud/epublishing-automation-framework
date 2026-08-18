package nReport_POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import nReport_Utility.NReport_Runner;

public class Nreport_Reference_POM extends NReport_Runner{


	public WebElement iframebodytext() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='tinydiv_ifr']")));
		return startproofing ;
	}

	public List<WebElement> no_of_referencebody() {
		List<WebElement> no_of_referencebody = driver.findElements(By.xpath("//back/ref-list/ref"));
		return no_of_referencebody;
	}

	public WebElement ReferenceIcon() {
		WebElement Referenceicon = driver.findElement(By.xpath("//div[@class='flex flex-col w-full']/a[9]"));
		return Referenceicon;


	}
	public List<WebElement> NO_Of_ReferenceList1() {
		List<WebElement> noofreferenceList1 = driver.findElements(By.xpath("//app-references/div/div[2]/div/div"));
		return noofreferenceList1;
	}

	public List<WebElement> ReferenceList2() {
		List<WebElement> ReferenceList2 = driver.findElements(By.xpath("//app-references/div/div[2]/div/div["+Referencevalue+"]/div[1]/div"));
		return ReferenceList2;//app-references/div/div[2]/div/div
	}

	public List<WebElement> no_of_referencepanel() {
		List<WebElement> no_of_referencepanel = driver.findElements(By.xpath("//app-references/div/div[2]/div/div"));
		return no_of_referencepanel;
	}
	public List<WebElement> no_of_referencecitationinbody() {
		List<WebElement> no_of_referencecitationinbody = driver.findElements(By.xpath("//a[@data-ref-type='bibr']"));
		return no_of_referencecitationinbody;
	}
	public List<WebElement> no_of_referencecitationinpanel() {
		List<WebElement> no_of_referencecitationinpanel = driver.findElements(By.xpath("//app-references/div/div[2]/div/div/div[2]/div/a"));
		return no_of_referencecitationinpanel;
	}
	public List<WebElement> eachreferencecitation() {
		List<WebElement> eachreferencecitation = driver.findElements(By.xpath("//app-references/div/div[2]/div/div["+Reference+"]/div[2]/div/a["+ReferenceCitations+"]"));
		return eachreferencecitation;
	}

	public WebElement selectpara13() {
		WebElement selectpara13 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div/following::div[@class='p']/span[text()='We collected 10 eggs from each of 663 DSPR population A RILs, raised them in standard Drosophila media bottles, and placed adult progeny in a population cage. The population was provisioned weekly with fresh media in bottles and maintained for 64 weeks before egg collection for the first replicate of the zinc selection X-QTL assay (see below). Assuming the population experienced one generation every 2 weeks, we estimate that the 12 X-QTL replicates were executed 31 to 36 generations following base population founding. This is many more than the 4 generations of interbreeding that simulations indicate are necessary to limit false positives due to long-range linkage disequilibrium']")));
		return selectpara13 ;
	}


	public WebElement ReferenceCitation() {
		WebElement ReferenceCitation = driver.findElement(By.xpath("//div[contains(text(),'Add Reference Citation')]"));
		return ReferenceCitation;

	}
	public WebElement SelectReferencedropdown() {
		WebElement SelectReferencedropdown = driver.findElement(By.xpath("//mat-form-field[1]"));
		return SelectReferencedropdown;
	}

	public WebElement optionselectReference() {
		WebElement optionselectReference = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//mat-option[1]")));
		return optionselectReference ;
	}

	public WebElement ReferenceUpdateCitation() {
		WebElement ReferenceUpdateCitation = driver.findElement(By.xpath("//span[text()='Update']"));
		return ReferenceUpdateCitation;
	}

	public WebElement Referencecitation1() {
		WebElement Referencecitation1 = driver.findElement(By.xpath("//a[@data-ref-type='bibr' and @data-username='AUTHOR'][1]"));
		return Referencecitation1;
	}
	public WebElement Unlink() {
		WebElement Unlink = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Delete Citation']")));
		return Unlink ;
	}
	public WebElement confirmdelete() {
		WebElement confirmdelete = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("/html/body/div[7]/div/div[6]/button[1]")));
		return confirmdelete ;
	}
	public WebElement DeleteExistingReference() {
		WebElement DeleteExistingReference = driver.findElement(By.xpath("//back/ref-list/ref[1]/span[@class='refactionevt']/span[@title='Delete']"));
		return DeleteExistingReference ;
	}
	public WebElement okbutton() {
		WebElement okbutton = driver.findElement(By.xpath("//button[text()='OK']"));
		return okbutton ;
	}

	public WebElement confirmmessageDelete() {
		WebElement ReferenceDelete = driver.findElement(By.xpath("//button[text()=' Yes, delete it! ']"));
		return ReferenceDelete ;
		//button[text()=' Yes, delete it! ']
	}

}

package nReport_POM;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import nReport_Utility.NReport_Runner;
public class NReport_Footnote_POM extends NReport_Runner{
		
		public WebElement iframebodytext() {
			WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='tinydiv_ifr']")));
			return startproofing ;
		}

		public List<WebElement> no_of_Footnotebody() {
	    	List<WebElement> no_of_Footnotebody = driver.findElements(By.xpath("//p[text()='Notes']/parent::div/div"));
			return no_of_Footnotebody;
	   }

		public WebElement Footnoteleftpanel() {
	    	WebElement Footnoteleftpanel = driver.findElement(By.xpath("//div[@class='flex flex-col w-full']/a[10]"));
			return Footnoteleftpanel;
	   }
		
		public List<WebElement> no_of_Footnotepanel() {
	    	List<WebElement> Footnoteleftpanel = driver.findElements(By.xpath("//app-foot-note-scroll/div/div[2]/div/div"));
			return Footnoteleftpanel;
	   }
		 public List<WebElement> FootnoteList01(int FootnoteList) {
			 List<WebElement> FootnoteList01 = driver.findElements(By.xpath("//app-foot-note-scroll/div/div[2]/div/div["+FootnoteList+"]"));
				return FootnoteList01;
		}
		  public List<WebElement> no_of_Footnotecitationinbody() {
		    	List<WebElement> no_of_Footnotecitationinbody = driver.findElements(By.xpath("//a[@data-ref-type='fn']"));
				return no_of_Footnotecitationinbody;
		   }
		 
		  public List<WebElement> no_of_Footnotecitationinpanel() {
		    	List<WebElement> no_of_Footnotecitationinpanel = driver.findElements(By.xpath("//app-foot-note-scroll/div/div[2]/div/div/div[2]/div/a"));
				return no_of_Footnotecitationinpanel;
		   }
		  public List<WebElement> eachFootnotecitation(int Footnote , int Footnotecitations) {
		    	List<WebElement> eachFootnotecitation = driver.findElements(By.xpath("//app-foot-note-scroll/div/div[2]/div/div["+Footnote+"]/div[2]/div/a["+Footnotecitations+"]"));
				return eachFootnotecitation;
		   }
		  public WebElement selectpara13() {
				WebElement selectpara13 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div/following::div[@class='p']/span[text()='We collected 10 eggs from each of 663 DSPR population A RILs, raised them in standard Drosophila media bottles, and placed adult progeny in a population cage. The population was provisioned weekly with fresh media in bottles and maintained for 64 weeks before egg collection for the first replicate of the zinc selection X-QTL assay (see below). Assuming the population experienced one generation every 2 weeks, we estimate that the 12 X-QTL replicates were executed 31 to 36 generations following base population founding. This is many more than the 4 generations of interbreeding that simulations indicate are necessary to limit false positives due to long-range linkage disequilibrium']")));
				return selectpara13 ;
			}
		  
		  public WebElement FootnoteCitation() {
				WebElement FootnoteCitation = driver.findElement(By.xpath("//div[contains(text(),'FootNote')]"));
				return FootnoteCitation;
			}
			public WebElement FootNoteText() {
				WebElement FootNoteText = driver.findElement(By.xpath("//textarea[@id='footnote_text']"));
				return FootNoteText;
		}
			public WebElement FootnoteAddOption() {
				WebElement FootnoteAddOption = driver.findElement(By.xpath("//button[@type='submit']"));
				return FootnoteAddOption;
		}
			 public WebElement Footnotecitation1() {
				 WebElement Footnotecitation1 = driver.findElement(By.xpath("//body[@id='tinymce']/article/div[@class='body']/div[1]/div[@class='p']/following::a[@data-ref-type='fn'][1]"));
					return Footnotecitation1;
		}
			 public WebElement DeleteIcon() {
				 WebElement DeleteIcon = driver.findElement(By.xpath("//p[text()='Notes']/parent::div/div[1]/span[@title='Delete']"));
					return DeleteIcon;
		}
			 public WebElement confirmdelete() {
				 WebElement confirmdelete = driver.findElement(By.xpath("//button[text()='Yes, delete it!']"));
					return confirmdelete;
		}

}

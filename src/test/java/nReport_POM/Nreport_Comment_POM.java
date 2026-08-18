package nReport_POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import nReport_Utility.NReport_Runner;

public class Nreport_Comment_POM extends NReport_Runner{

	public WebElement selectpara5() {
		WebElement paragraph5 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div/following::div[@class='p']/span[text()='We collected 10 eggs from each of 663 DSPR population A RILs, raised them in standard Drosophila media bottles, and placed adult progeny in a population cage. The population was provisioned weekly with fresh media in bottles and maintained for 64 weeks before egg collection for the first replicate of the zinc selection X-QTL assay (see below). Assuming the population experienced one generation every 2 weeks, we estimate that the 12 X-QTL replicates were executed 31 to 36 generations following base population founding. This is many more than the 4 generations of interbreeding that simulations indicate are necessary to limit false positives due to long-range linkage disequilibrium']")));
		return paragraph5 ;
		//body[@id='tinymce']/article//following::div[@class='p']["+randomInt5+"]  randomInt5
	}
	public WebElement iframebodytext() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='tinydiv_ifr']")));
		return startproofing ;
	}
	public WebElement sns() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='tinydiv_ifr']")));
		return startproofing ;
	}
// Comments
  
  public WebElement ToolbarComments() {
	  	    WebElement toolbarcomments = driver.findElement(By.xpath("//button[@title='Add Comment (Alt+Shift+C)']"));
			return toolbarcomments;
	  }
//  Formatting header
  
  public WebElement FormatHeader() {
	    WebElement formatheader = driver.findElement(By.xpath("//span[contains(text(),'Format')]"));
		return formatheader;
}
  
  public WebElement GreekHeader() {
	    WebElement greekheader = driver.findElement(By.xpath("//span[contains(text(),'Greek')]"));
		return greekheader;
}
  public WebElement LetterHeader() {
	    WebElement letterheader = driver.findElement(By.xpath("//span[contains(text(),'Letter')]"));
		return letterheader;
}
  public WebElement ArrowHeader() {
	    WebElement arrowheader = driver.findElement(By.xpath("//span[contains(text(),'Arrow')]"));
		return arrowheader;
}
  public WebElement MathematicsHeader() {
	    WebElement mathematicsheader = driver.findElement(By.xpath("//span[contains(text(),'Mathematics')]"));
		return mathematicsheader;
}
  public WebElement GeometricHeader() {
	    WebElement geometricHeader = driver.findElement(By.xpath("//span[contains(text(),'Geometric')]"));
		return geometricHeader;
}
  public WebElement CurrencyHeader() {
	    WebElement currencyheader = driver.findElement(By.xpath("//span[contains(text(),'Currency')]"));
		return currencyheader;
}
  public WebElement OthersHeader() {
	    WebElement othersheader = driver.findElement(By.xpath("//span[contains(text(),'Others')]"));
		return othersheader;
}
  
  
  
  public WebElement InsideComment() {
	    WebElement insidecomment = driver.findElement(By.xpath("//span[@id='message']"));
	    return insidecomment;
	 }
  
//	Inside comment box formating xpath
  
     public WebElement CommentBold() {
    	 WebElement commentbold = driver.findElement(By.xpath("//img[@id='bold']"));
	    return commentbold;
    }
     
     public WebElement CommentItalic() {
    	 WebElement commentItalic = driver.findElement(By.xpath("//img[@id='italic']"));
	    return commentItalic;
    }
     
  
     public WebElement CommentUnderline() {
    	 WebElement commentunderline = driver.findElement(By.xpath("//img[@id='underline']"));
  	    return commentunderline;
  	    }
     
     public WebElement CommentSubscript() {
    	 WebElement commentsubscript = driver.findElement(By.xpath("//img[@id='subscript']"));
  	    return commentsubscript;
  	    }
     
     public WebElement Commentsuperscript() {
    	 WebElement commentsuperscript = driver.findElement(By.xpath("//img[@id='superscript']"));
  	    return commentsuperscript;
  	    }
     
     public WebElement CommentSubmit() {
    	 WebElement commentsubmit = driver.findElement(By.xpath(" //div[@class='flex justify-between items-center']//span[contains(text(),'Submit')]"));
   	    return commentsubmit;
	}
 
     
     public WebElement EmptyCommentWarning() {
     	WebElement emptycommentwarning = driver.findElement(By.xpath("//div[@id='swal2-html-container']"));
     	  return emptycommentwarning;
	
      }
      
      public WebElement WarningButtonOk() {
     	 WebElement warningbuttonok = driver.findElement(By.xpath("//button[normalize-space()='OK']"));
     	 return warningbuttonok;
	}
      
      public WebElement CommentCancel() {
     	 WebElement commentcancel = driver.findElement(By.xpath("//div[@class='flex justify-between items-center']//span[contains(text(),'Cancel')]"));
     	 return commentcancel;
	}
}

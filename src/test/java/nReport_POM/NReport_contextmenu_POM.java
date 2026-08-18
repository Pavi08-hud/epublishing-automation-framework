package nReport_POM;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import nReport_Utility.NReport_Runner;



public class NReport_contextmenu_POM extends NReport_Runner{

	public WebElement iframebodytext() {
		WebElement startproofing = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[@id='tinydiv_ifr']")));
		return startproofing ;
	}

	public List<WebElement> no_of_Figure() {
		List<WebElement> no_of_Figure = driver.findElements(By.xpath("//body[@id='tinymce']/article//div[@class='fig']"));
		return no_of_Figure ;
	}
	public WebElement Figureleftpanel() {
		WebElement Figureleftpanel = driver.findElement(By.xpath("//div[@class='flex flex-col w-full']/a[@id='figureintro']"));
		return Figureleftpanel;
	}
	public WebElement link() {
		WebElement link = driver.findElement(By.xpath("//div[text()='Link']"));
		return link;
	}
	public List<WebElement> no_of_Figurepanel() {
		List<WebElement> Footnoteleftpanel = driver.findElements(By.xpath("//app-figures/div/div[2]/div/div"));
		return Footnoteleftpanel;
	}

	public List<WebElement> no_of_Figurecitationinbody() {
		List<WebElement> no_of_Figurecitationinbody = driver.findElements(By.xpath("//a[@data-ref-type='fig']"));
		return no_of_Figurecitationinbody;
	}

	public List<WebElement> no_of_Figurecitationincontextmenu() {
		List<WebElement> no_of_Figurecitationinbody = driver.findElements(By.xpath("//div[@class='cdk-overlay-pane']/div/mat-option"));
		return no_of_Figurecitationinbody;
	}

	public List<WebElement> no_of_Figurecitationinpanel() {
		List<WebElement> no_of_Figurecitationinpanel = driver.findElements(By.xpath("//app-figures/div/div[2]/div/div/div[2]/div/a"));
		return no_of_Figurecitationinpanel;
	}

	public WebElement selectpara13() {
		WebElement selectpara13 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div/following::div[@class='p']/span[text()='We collected 10 eggs from each of 663 DSPR population A RILs, raised them in standard Drosophila media bottles, and placed adult progeny in a population cage. The population was provisioned weekly with fresh media in bottles and maintained for 64 weeks before egg collection for the first replicate of the zinc selection X-QTL assay (see below). Assuming the population experienced one generation every 2 weeks, we estimate that the 12 X-QTL replicates were executed 31 to 36 generations following base population founding. This is many more than the 4 generations of interbreeding that simulations indicate are necessary to limit false positives due to long-range linkage disequilibrium']")));
		return selectpara13 ;
	}
	public List<WebElement> selectpara1() {
		List<WebElement> no_of_Figurebody = driver.findElements(By.xpath("//body[@id='tinymce']/article/div[@class='body']//div[@class='p' and not(.//a) and not(ancestor::table)][1]"));
		return no_of_Figurebody;
	}
	public List<WebElement> selectpara5() {
		List<WebElement> no_of_Figurebody = driver.findElements(By.xpath("//body[@id='tinymce']/article/div[@class='body']/p[1]"));
		return no_of_Figurebody;
	}
	public List<WebElement> selectpara_ul() {
		List<WebElement> no_of_Figurebody = driver.findElements(By.xpath("//body[@id='tinymce']/article/div[@class='body']//div[@class='p' and (count(.//a)=1 or count(.//a)=2) and not(ancestor::table)]"));
		return no_of_Figurebody;
	}
	
	public WebElement selectpara2() {
		WebElement selectpara1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div[@class='front']/following::div[@class='p'][7]")));
		return selectpara1 ;
	}

	public WebElement FigureCitation() {
		WebElement FootnoteCitation = driver.findElement(By.xpath("//div[contains(text(),'Add Figure Citation ')]"));
		return FootnoteCitation;
	}
	public WebElement AddParagraph() {
		WebElement FootnoteCitation = driver.findElement(By.xpath("//div[contains(text(),'Add Paragraph')]"));
		return FootnoteCitation;
	}
	public WebElement AddPara() {
		WebElement FootnoteCitation = driver.findElement(By.xpath("//button[@type='submit']"));
		return FootnoteCitation;
	}
	public WebElement selectinserttype() {
		WebElement selectinserttype = driver.findElement(By.xpath("//select[@id='Insert_type']"));
		return selectinserttype;
	}
	public WebElement textareainsert() {
		WebElement selectinserttype = driver.findElement(By.xpath("//textarea[@id='txt_paragraph']"));
		return selectinserttype;
	}
	public WebElement DeleteIcon() {
		WebElement DeleteIcon = driver.findElement(By.xpath("//p[text()='Notes']/parent::div/div[1]/span[@title='Delete']"));
		return DeleteIcon;
	}
	public WebElement confirmdelete() {
		WebElement confirmdelete = driver.findElement(By.xpath("//button[text()='OK']"));
		return confirmdelete;
	}

	public WebElement SelectFiguredropdown() {
		WebElement SelectFiguredropdown = driver.findElement(By.xpath("//div[@class='ng-star-inserted']/mat-form-field[1]"));
		return SelectFiguredropdown;
	}	

	public WebElement optionselectFigure1() {
		WebElement optionselectFigure1 = driver.findElement(By.xpath("//div[@class='cdk-overlay-connected-position-bounding-box']/div/div/mat-option[2]"));
		return optionselectFigure1;
	}	

	public WebElement optionselectFigure() {
		WebElement optionselectFigure = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//mat-option[1]")));
		return optionselectFigure ;
	}
	public WebElement FigureUpdateCitation() {
		WebElement FigureUpdateCitation = driver.findElement(By.xpath("//span[normalize-space()='Update']"));
		return FigureUpdateCitation;
	}

	public WebElement Figurecitation1() {
		WebElement Figurecitation1 = driver.findElement(By.xpath("//body[@id='tinymce']/article/div[@class='body']/div[1]/div[@class='p']/following::a[@data-ref-type='fig'][2]"));
		return Figurecitation1;
	}

	public WebElement RangeCitation() {
		WebElement RangeCitation = driver.findElement(By.xpath("//div[@id='figClick']/mat-radio-group/mat-radio-button[2]/div/div"));
		return RangeCitation;

	}

	public WebElement StartFigureRangrcitation() {
		WebElement StartFigureRangrcitation = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='ng-star-inserted']/mat-form-field[1]")));
		return StartFigureRangrcitation ;

	}

	public WebElement EndFigureRangrcitation() {
		WebElement EndFigureRangrcitation = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='ng-star-inserted']/mat-form-field[2]")));
		return EndFigureRangrcitation ;

	}

	public WebElement DeleteCitation() {
		WebElement DeleteCitation = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Delete Citation']")));
		return DeleteCitation ;
	}

	public List<WebElement> no_of_Figurebody() {
		List<WebElement> no_of_Figurebody = driver.findElements(By.xpath("//body[@id='tinymce']/article//div[@class='fig']"));
		return no_of_Figurebody;
	}

	public List<WebElement> FigureList01(int MutipleFigureList) {
		List<WebElement> FigureList01 = driver.findElements(By.xpath("//app-figures/div/div[2]/div/div["+MutipleFigureList+"]"));
		return FigureList01;
	}

	public List<WebElement> eachFigurecitation(int Figure,int Figurecitations) {
		List<WebElement> eachFigurecitation = driver.findElements(By.xpath("//app-figures/div/div[2]/div/div["+Figure+"]/div[2]/div/a["+Figurecitations+"]"));
		return eachFigurecitation;
	}
	//			 public WebElement CitationText() {
	//				 WebElement CitationText = driver.findElement(By.xpath("//div[@class='ng-star-inserted']/mat-form-field[2]/div[1]/div/div/div"));
	//					return CitationText;
	//		}
	//			 public WebElement RangeCitationText() {
	//				 WebElement RangeCitationText = driver.findElement(By.xpath("//app-figure-dialog/div/div/div[3]/mat-form-field[3]/div[1]/div[2]/div/div"));
	//					return RangeCitationText;
	//			}
	//			 public WebElement WarningPopup() {
	//				 WebElement WarningPopup = driver.findElement(By.xpath("//div[@id='swal2-html-container']"));
	//					return WarningPopup;
	//		}

//	public WebElement WarningPopupOK() {
//		WebElement WarningPopupOK = driver.findElement(By.xpath("//button[text()='OK']"));
//		return WarningPopupOK;
//	}

	//table citation

	public WebElement Tableleftpanel() {
		WebElement Tableleftpanel = driver.findElement(By.xpath("//div[@class='flex flex-col w-full']/a[@id='tableintro']"));
		return Tableleftpanel;
	}

	public List<WebElement> no_of_tablepanel() {
		List<WebElement> no_of_tablepanel = driver.findElements(By.xpath("//app-table-list/div/div[2]/div/div"));
		return no_of_tablepanel;
	}

	public List<WebElement> no_of_tablecitationinbody() {
		List<WebElement> no_of_tablecitationinbody = driver.findElements(By.xpath("//a[@data-ref-type='table']"));
		return no_of_tablecitationinbody;
	}

	public List<WebElement> no_of_Tablecitationincontextmenu() {
		List<WebElement> no_of_Tablecitationincontextmenu = driver.findElements(By.xpath("//div[@class='cdk-overlay-pane']/div/mat-option"));
		return no_of_Tablecitationincontextmenu;
	}

	public List<WebElement> no_of_tablecitationinpanel() {
		List<WebElement> no_of_tablecitationinpanel = driver.findElements(By.xpath("//app-table-list/div/div[2]/div/div/div[2]/div/a"));
		return no_of_tablecitationinpanel;
	}

	//	public WebElement selectpara13() {
	//		WebElement selectpara13 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div[@class='front']/following::div[@class='p'][5]")));
	//		return selectpara13 ;
	//	}

//	public WebElement selectpara1() {
//		WebElement selectpara1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div[@class='front']/following::div[@class='p'][7]")));
//		return selectpara1 ;
//	}

//	public WebElement selectpara2() {
//		WebElement selectpara1 = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//body[@id='tinymce']/article/div[@class='front']/following::div[@class='p'][8]")));
//		return selectpara1 ;
//	}
	public List<WebElement> FigureCitationlist() {
		List<WebElement> FigureCitationlist = driver.findElements(By.xpath("//div[contains(text(),'Add Figure Citation ')]"));
		return FigureCitationlist;
	}
	public List<WebElement> TableCitationlist() {
		List<WebElement> no_of_tablecitationinpanel = driver.findElements(By.xpath("//div[contains(text(),'Add Table Citation ')]"));
		return no_of_tablecitationinpanel;
	}
	public WebElement TableCitation() {
		WebElement FootnoteCitation = driver.findElement(By.xpath("//div[contains(text(),'Add Table Citation ')]"));
		return FootnoteCitation;
	}
	public List<WebElement> no_of_tableoption() {
		List<WebElement> no_of_tablecitationinpanel = driver.findElements(By.xpath("//div[@role='listbox']/mat-option"));
		return no_of_tablecitationinpanel;
	}
	public List<WebElement> no_of_figureoption() {
		List<WebElement> no_of_figureoption = driver.findElements(By.xpath("//div[@role='listbox']/mat-option"));
		return no_of_figureoption;
	}
	public WebElement modaltitle() {
		WebElement modaltitle = driver.findElement(By.xpath("//app-table-dialog/div/div/div[1]/h2"));
		return modaltitle;
	}
	public WebElement modaltitlefigure() {
		WebElement modaltitle = driver.findElement(By.xpath("//app-figure-dialog/div/div/div[1]/h2"));
		return modaltitle;
	}
	public WebElement closeicon() {
		WebElement closeicon = driver.findElement(By.xpath("//app-table-dialog/div/div/div[1]/a"));
		return closeicon;
	}
	public WebElement closeiconfigure() {
		WebElement closeicon = driver.findElement(By.xpath("//app-figure-dialog/div/div/div[1]/a"));
		return closeicon;
	}
//	public WebElement DeleteIcon() {
//		WebElement DeleteIcon = driver.findElement(By.xpath("//p[text()='Notes']/parent::div/div[1]/span[@title='Delete']"));
//		return DeleteIcon;
//	}
	//	public WebElement confirmdelete() {
	//		WebElement confirmdelete = driver.findElement(By.xpath("//button[text()='OK']"));
	//		return confirmdelete;
	//	}

	public WebElement SelectTabledropdown() {
		WebElement SelectFiguredropdown = driver.findElement(By.xpath("//div[@class='ng-star-inserted']/mat-form-field[1]"));
		return SelectFiguredropdown;
	}	

	public WebElement optionselectTable2() {
		WebElement optionselectTable2 = driver.findElement(By.xpath("//div[@class='cdk-overlay-connected-position-bounding-box']/div/div/mat-option[2]"));
		return optionselectTable2;
	}	

	public WebElement optionselectTable() {
		WebElement optionselectTable = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//mat-option[1]")));
		return optionselectTable ;
	}
	public WebElement TableUpdateCitation() {
		WebElement FigureUpdateCitation = driver.findElement(By.xpath("//span[normalize-space()='Update']"));
		return FigureUpdateCitation;
	}
	public WebElement TableCancelCitation() {
		WebElement FigureUpdateCitation = driver.findElement(By.xpath("//span[normalize-space()='Cancel']"));
		return FigureUpdateCitation;
	}
	public WebElement Tablecitation1() {
		WebElement Tablecitation1 = driver.findElement(By.xpath("//body[@id='tinymce']/article/div[@class='body']/div[1]/div[@class='p']/following::a[@data-ref-type='table'][1]"));
		return Tablecitation1;
	}

//	public WebElement RangeCitation() {
//		WebElement RangeCitation = driver.findElement(By.xpath("//div[@id='tabClick']/mat-radio-group/mat-radio-button[2]/div/div"));
//		return RangeCitation;
//
//	}

	public WebElement StartTableRangrcitation() {
		WebElement StartTableRangrcitation = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='ng-star-inserted']/mat-form-field[1]")));
		return StartTableRangrcitation ;

	}

	public WebElement EndTableRangrcitation() {
		WebElement EndTableRangrcitation = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='ng-star-inserted']/mat-form-field[2]")));
		return EndTableRangrcitation ;

	}

	//	public WebElement DeleteCitation() {
	//		WebElement DeleteCitation = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[text()='Delete Citation']")));
	//		return DeleteCitation ;
	//	}

	public List<WebElement> no_of_tablebody() {
		List<WebElement> no_of_tablebody = driver.findElements(By.xpath("//body[@id='tinymce']/article//div[@class='table-wrap']"));
		return no_of_tablebody;
	}

	public List<WebElement> Tablelist(int MutipleTablecitationList) {
		List<WebElement> FigureList01 = driver.findElements(By.xpath("//app-table-list/div/div[2]/div/div["+MutipleTablecitationList+"]"));
		return FigureList01;
	}

	public List<WebElement> eachTablecitation(int Contexttable, int contexttablecitations) {
		List<WebElement> eachTablecitation = driver.findElements(By.xpath("//app-table-list/div/div[2]/div/div["+Contexttable+"]/div[2]/div/a["+contexttablecitations+"]"));
		return eachTablecitation;
	}
	public WebElement CitationText() {
		WebElement CitationText = driver.findElement(By.xpath("//div[@class='ng-star-inserted']/mat-form-field[2]/div[1]/div/div/div"));
		return CitationText;
	}
	public WebElement RangeCitationText() {
		WebElement RangeCitationText = driver.findElement(By.xpath("//mat-form-field[3]/div[1]/div[2]/div/div"));
		return RangeCitationText;
	}
	public WebElement RangeCitationradiobutton() {
		WebElement RangeCitationradiobutton = driver.findElement(By.xpath("//mat-radio-group/mat-radio-button[@value='range']/div/div/input"));
		return RangeCitationradiobutton;
	}
	public WebElement WarningPopup() {
		WebElement WarningPopup = driver.findElement(By.xpath("//div[@id='swal2-html-container']"));
		return WarningPopup;
	}

	public WebElement WarningPopupOK() {
		WebElement WarningPopupOK = driver.findElement(By.xpath("//button[text()='OK']"));
		return WarningPopupOK;
	}

}

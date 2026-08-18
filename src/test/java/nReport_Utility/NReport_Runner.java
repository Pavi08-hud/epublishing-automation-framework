package nReport_Utility;

import java.awt.AWTException;
import java.awt.Robot;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.asserts.SoftAssert;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

@CucumberOptions( plugin = {"pretty", "html:target/cucumber-reports.html", "json:target/cucumber.json"},
features = {"src/test/java/nReport_Feature"},
tags="@newss",
//@overallreference @commonpoints @author
dryRun=!true,
glue = {"nReport_Stepdefinition","hooksreport"})
public class NReport_Runner extends AbstractTestNGCucumberTests{
	
	protected static WebDriver driver;
	protected static Properties pro;
	protected static WebDriverWait wait;
	protected static Actions act;
	protected static JavascriptExecutor executor;
	protected static SoftAssert soft;
	protected static Robot robot;
	protected static Random random;
	protected static ExtentReports extent;
	protected static ExtentTest tessst;
	protected static int t;
	protected static int helpvideocon;
	protected static int equations;
	protected static int citations;
	protected static int figure;
	protected static int figurecitations;
	protected static int insertURLpara1;
	protected static int Equationinpanellist;
	protected static int figureinpanellist;
	protected static int editbuttonint;
	protected static int addeqci;
	protected static int addeqci2;
	protected static int firstfigurecitationsection;
	protected static int figurecitationpara;
	protected static int firstfigurecitationpara;
	protected static int secfirstfigurecitationsection;
	protected static int secfirstfigurecitationsec;
	protected static int secfigurecitationpara;
	protected static int secfirstfigurecitationpara;
	protected static Scanner scanner;
	protected static int heading;
	protected static int quicklink;
	protected static int subheading;
	protected static int tablecitations;
	protected static int table;
	protected static int Reference;
	protected static int ReferenceCitations;
	protected static int Referencevalue;
	protected static int Referencevalidate;
	protected static int ReferenceCitationsvalidate;
	protected static int MutipleTableList;
	protected static int refformat;
	protected static int Arefformat;
	protected static int delimiter;
	protected static int SPlinks;
	protected static int multiplecitation;
	protected static int persondelimiter;
	protected static int previewsurname;
	protected static int previewgivennames;
	protected static int delimiter2;
	protected static XSSFSheet sheetAt;
	protected static XSSFWorkbook wbook;
	
	@BeforeSuite 
	public void launchbrowser() throws AWTException { 
		NReport_TestInputManager.collectInput();
		try {
			NReport_TestInputManager.excellocation();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		pro=new Properties();
		try {
			pro.load(new FileInputStream("./nReport.properties"));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		String browser = pro.getProperty("browsername");
		
		if (browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver=new ChromeDriver();
		} else 	
			if (browser.equalsIgnoreCase("firefox")) {
				WebDriverManager.firefoxdriver().setup();
				driver=new FirefoxDriver();
			} else 
				if (browser.equalsIgnoreCase("edge")) { 
					WebDriverManager.edgedriver().setup();
					driver=new EdgeDriver();
				}
		driver.manage().window().maximize();
		String url = pro.getProperty("u1");
		driver.get(url);
		wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		executor = (JavascriptExecutor) driver;
		act=new Actions(driver);
		soft=new SoftAssert();
		robot=new Robot();
		random = new Random();
		extent = ExtentReportManager.getInstance();
		
//		XSSFRow row = sheetAt.getRow(1);
//		XSSFCell cell = row.getCell(1);
//		String stringCellValue = cell.getStringCellValue();
	}

	@AfterSuite
	public void browserclose(){
		extent.flush();
	}
}

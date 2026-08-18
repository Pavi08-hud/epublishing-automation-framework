package nReport_Utility;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
public class NReport_TestInputManager extends NReport_Runner{

	    public static String StageName;
	    public static String JournalName;
	    public static String environmentUrl;

	    public static void collectInput() {
	        scanner = new Scanner(System.in);
	        
	        System.out.print("Enter Stage Name: ");
	        StageName = scanner.nextLine();

//	        System.out.print("Vancouver, APA7, APA6, AMA, Chicago, Harvard  :");
//	        JournalName = scanner.nextLine();
	        
//	        System.out.print("Enter environment URL: ");
//	        environmentUrl = scanner.nextLine();

	    }
	    public static void excellocation() throws IOException {
//			String filelocation="./test-data/ReferenceData.xlsx";
//			wbook= new XSSFWorkbook(filelocation);
//			sheetAt = wbook.getSheet(JournalName);
//			System.out.println(JournalName+"----userinput");
//			String filelocation="./test-data/ReferenceData.xlsx";
//			wbook= new XSSFWorkbook(filelocation);
//			sheetAt = wbook.getSheetAt(0);
		}
	}


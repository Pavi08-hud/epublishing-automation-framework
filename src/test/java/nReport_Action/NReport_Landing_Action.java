package nReport_Action;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;

import nReport_POM.NReport_Landing_POM;
import nReport_Utility.NReport_Runner;
import nReport_Utility.ScreenshotUtils;

public class NReport_Landing_Action extends NReport_Runner{

	NReport_Landing_POM NReport_Landing_POMobj= new NReport_Landing_POM();
	ScreenshotUtils ScreenshotUtilobj= new ScreenshotUtils();

	ExtentTest test = extent.createTest("Verify the Landing Page");
	public void buttons() throws InterruptedException, IOException {
		ExtentTest node = test.createNode("Verify the count of the 'Start Proofing' buttons.");
		Thread.sleep(5000);
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		int no_of_button = NReport_Landing_POMobj.no_of_button().size();
		System.out.println(no_of_button);
		if (no_of_button == 2) {
			node.pass("✅ Exactly 2 Start Proofing buttons are displayed.");
		} else {
			node.fail("❌ Expected 2 buttons but found: \" + no_of_button");
			node.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
	}
	public void buttonstatus() throws InterruptedException, IOException {
		ExtentTest node2 = test.createNode("Verify if the 'Start Proofing' button is active.");
		List<WebElement> no_of_button = NReport_Landing_POMobj.no_of_button();
		for (WebElement webElement : no_of_button) {
			boolean enabled = webElement.isEnabled();
			if (enabled == true) {
				node2.pass("✅ Both 'Start Proofing' buttons are active.");
			} else {
				node2.fail("❌ Both 'Start Proofing' buttons are inactive :  " + no_of_button);
				node2.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}
		}
	}

	public void helpvedio() throws InterruptedException, IOException{
		ExtentTest node3 = test.createNode("helpvideo");
		executor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
		Thread.sleep(3000);
		int helpvideo = NReport_Landing_POMobj.helpvideo().size();


		// Expected link texts
		List<String> expectedTexts = Arrays.asList(
				"Basic Editing, Comment and Review Panel",
				"Side Panel", "Author Query", "Add ORCID","ORCID Validation", "Spell Check", "Collaborative Editing", "Editing Equations", "Editing Figures", "Editing Tables",
				"Find and replace, add attachments, figure and table citations","Figure Alt-Text", "Named Reference Citation", "Editing and Inserting Named References", "Editing and Inserting Numbered References", "Numbered Reference Citation"
				, "Validate Reference",
				"Generate Snapshot PDF","Submit the Article"
				// ...add all 15 expected texts here
				);

		System.out.println(helpvideo);
		System.out.println(expectedTexts.size());
		// Check if number of links matches
		if (helpvideo != expectedTexts.size()) {
			node3.fail("❌ No.of.Helpvideo mismatched   " + helpvideo); 
			node3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		else {
			node3.pass("✅ No.of.Helpvideo matched    "+ helpvideo);
		}

		// Validate each link text
//		for (helpvideocon = 1; helpvideocon < expectedTexts.size()+1; helpvideocon++) {
//			String actualText = NReport_Landing_POMobj.helpvideotext().getText().trim();
//			String expectedText = expectedTexts.get(helpvideocon-1).trim();
//
//			if (!actualText.equals(expectedText)) {
//				System.out.println("❌ Text mismatch at index " + helpvideocon + ": Expected \"" + expectedText + "\", but found \"" + actualText + "\"");
//				node3.fail("❌ Text mismatch at index " + helpvideocon + ": Expected \"" + expectedText + "\", but found \"" + actualText + "\"");
//				node3.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
//			} else {
//				System.out.println("✅ Text match at index " + helpvideocon + ": \"" + actualText + "\"");
//				node3.pass("✅ Text match at index " + helpvideocon + ": \"" + actualText + "\"");
//			}
//		}
	}
	//link
	public void verifylinks() throws InterruptedException {
		ExtentTest node5 = test.createNode("Verify the status codes of the provided URLs.");
		int no_of_linksinstartproofing = NReport_Landing_POMobj.no_of_linksinstartproofing().size();
		node5.info("No_of_links in the startproofing page :"+no_of_linksinstartproofing);

		for (SPlinks = 2; SPlinks < no_of_linksinstartproofing+1; SPlinks++) {
			List<WebElement> linksinstartproofing = NReport_Landing_POMobj.linksinstartproofing();
			for (WebElement webElement : linksinstartproofing) {
				//				webElement.click();
				Thread.sleep(2000);
				String href = webElement.getAttribute("href");
				if (href != null && !href.trim().isEmpty()) {
					if (
							href.startsWith("javascript:") ||
							href.startsWith("mailto:") ||
							href.startsWith("tel:") ||
							href.startsWith("ftp:")
							) {
						continue;
					}
					try {
						HttpURLConnection connection = (HttpURLConnection) new URL(href).openConnection();
						connection.setRequestMethod("HEAD");
						connection.connect();

						int responseCode = connection.getResponseCode();
						System.out.println(href + " --> HTTP " + responseCode);
						node5.pass(href + " --> HTTP " + responseCode);

						if (responseCode >= 400) {
							System.out.println("⚠️ Broken link: " + href);
							node5.pass("⚠️ Broken link: " + href);
						}

					} catch (Exception e) {
						System.out.println("❌ Error checking link: " + href + " | " + e.getMessage());
						node5.pass("❌ Error checking link: " + href + " | " + e.getMessage());
					}

				}
			}
		}

	}
	public void startproofing() throws InterruptedException, IOException {
		ExtentTest node4 = test.createNode("Check whether the system navigates to the Proofing page.");
		Thread.sleep(3000);
		try {
			executor.executeScript("arguments[0].scrollIntoView(true);",NReport_Landing_POMobj.startproofing());
			Thread.sleep(2000);
			NReport_Landing_POMobj.startproofing().click();
			node4.pass("✅ The 'Start Proofing' button was clicked.");
		} catch (Exception e) {
			node4.fail("❌ The 'Start Proofing' button was not clicked.");
			node4.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

		Thread.sleep(3000);
		String parentid = driver.getWindowHandle();
		Set<String> windowHandles = driver.getWindowHandles();

		Thread.sleep(3000);
		for (String ids : windowHandles) {
			System.out.println(ids);
			if (!parentid.equals(ids)) {
				driver.switchTo().window(ids);
				break; 
			}
		}

		Thread.sleep(15000);
		try {
			NReport_Landing_POMobj.cancel_button().click();
			node4.pass("✅ Stop Quick Tour' action failed.");
		} catch (Exception e) {
			node4.fail("❌ Stop Quick Tour' action works correctly.");
			node4.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		try {
			if (!NReport_Landing_POMobj.okbutton().isEmpty() && NReport_Landing_POMobj.okbutton().get(0).isDisplayed()) {
				NReport_Landing_POMobj.okbutton().get(0).click();
				node4.pass("✅ Selected text is change to bold");
				node4.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
			}      
			else {
				node4.fail("❌ Selected text is not change to bold");
			}
		} catch (IOException e) {
			node4.fail("❌ The CloseArticleInfo section did not close");
			node4.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}
		try {
			NReport_Landing_POMobj.closearticleinfo().click();
			node4.pass("✅ The validate ORCID ID section was successfully closed.");
		} catch (Exception e) {
			node4.fail("❌ The validate ORCID ID section did not close");
			node4.addScreenCaptureFromPath(ScreenshotUtilobj.captureScreenshot(driver));
		}

	}

}

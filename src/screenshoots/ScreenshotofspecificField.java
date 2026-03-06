package screenshoots;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotofspecificField {

	public static void main(String[] args) throws IOException {
	
			ChromeDriver driver=new ChromeDriver();
			driver.get("https://login.salesforce.com/");
			driver.manage().window().maximize();
			
			// Example -1
			WebElement Salesforcetable=driver.findElement(By.id("content"));
			
			File Tablecontent=Salesforcetable.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(Tablecontent,new File(".\\Screenshotes\\salesforceTable.png"));
			
			
			// Example -2
           WebElement SalesforceEmailbutton=driver.findElement(By.id("gidr-email-log-in-button"));
			
			File button=SalesforceEmailbutton.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(button,new File(".\\Screenshotes\\salesforcemailbutton.png"));
			

	}

}

package screenshoots;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotofsingleElement {

	public static void main(String[] args) throws IOException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();
		
		WebElement SalesforceLogo=driver.findElement(By.id("logo"));
		
		File Logo=SalesforceLogo.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(Logo, new File(".//Screenshotes//salesforcelogo.png"));
		
		
		
		
		
		
		
		

	}

}

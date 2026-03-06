package alert;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertExamples {

	public static void main(String[] args) throws InterruptedException {


		{
			System.setProperty("webdriver.chrome.driver","C:\\Users\\intel\\Desktop\\Automationclass\\AutomationTesting\\Browserfolder\\chromedriver.exe");

			ChromeDriver driver=new ChromeDriver();
			driver.get("https://omayo.blogspot.com/");
			driver.manage().timeouts().implicitlyWait(100, TimeUnit.SECONDS);
			driver.manage().window().maximize();
			
			// Simple Alert Example only accepts ok 
			//WebElement alertbox=driver.findElement(By.id("alert1"));
			//alertbox.click();
			
			//Thread.sleep(5000);
			//driver.switchTo().alert().accept();
			
			
			// Conformation Alert Example only accepts ok and cancel
			
			//WebElement alertbox1=driver.findElement(By.id("confirm"));
			//alertbox1.click();
			//Thread.sleep(2000);
		    //driver.switchTo().alert().dismiss();
			
	       //promt alert send text inside alert textbox
		    
		    WebElement promtalert=driver.findElement(By.id("prompt"));
		    Alert Alerttext8=driver.switchTo().alert();
		    
		 // Send text inside the prompt box
		    Alerttext8.sendKeys("the");
			Thread.sleep(2000);
		 // Click on OK 
			Alerttext8.accept();
		    
		    
		    
		
			
			
			

		}

	
	}
}

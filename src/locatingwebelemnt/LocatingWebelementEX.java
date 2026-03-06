package locatingwebelemnt;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatingWebelementEX {

	public static void main(String[] args) {
	
		System.setProperty("webdriver.chrome.driver","C:\\Users\\intel\\Desktop\\Automationclass\\AutomationTesting\\Browserfolder\\chromedriver.exe");

		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().timeouts().implicitlyWait(100, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		// Method 1- To Locating Webelement
		
		driver.findElement(By.id("username")).sendKeys("AutomationTesting");
		
		
		// Method 2- To Locating Webelement
		
		/*
		 * WebElement password= driver.findElement(By.id("password"));
		 * password.sendKeys("Testing@12345678");
		 */
		// Method 3- To Locating Webelement
		
		String pass="Abc@1";
		By passvalue=By.id("password");
		WebElement passlocating=driver.findElement(passvalue);
		passlocating.sendKeys(pass);
		
		// isSelected Method()
		 WebElement checkbox= driver.findElement(By.id("rememberUn"));
		 boolean checkbox1=checkbox.isSelected();
		 System.out.println(checkbox1);
		 
		 // if not than select
		 checkbox.click();
		 boolean checkbox2=checkbox.isSelected();
		 System.out.println(checkbox2);
		 
		


	}

}

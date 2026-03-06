package visibilityofelement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Visibility {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\intel\\Desktop\\Automationclass\\AutomationTesting\\Browserfolder\\chromedriver.exe");

		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();
		
		// isDisplayed()-username
		
		WebElement user=driver.findElement(By.id("username"));
		boolean user3=user.isDisplayed();
		System.out.println(user3);
		user.sendKeys("edtyu12345");
		
		/*
		 * // isDisplayed()-username with logo get text()
		 * 
		 * WebElement logo=driver.findElement(By.id("gidr-email-log-in-button")); String
		 * text=logo.getText(); String att=logo.getAttribute("class");
		 * System.out.println(att); System.out.println(text);
		 */
				
		// isEnabled()-password		
		
		  WebElement pass=driver.findElement(By.id("password")); 
		  boolean pass3=pass.isEnabled(); 
		  System.out.println(pass3);
		  pass.sendKeys("edtyu12345@123");
		 
				
		//isSelected - when it is not select its return false
		  WebElement check=driver.findElement(By.id("rememberUn")); 
		  boolean box=check.isSelected();
		  System.out.println(box);
		 Thread.sleep(1000);
		 
		//isSelected - when it is select its return true
		 check.click();
		 boolean select=check.isSelected();
		 System.out.println(select);
		 
		 
		 
		 
		 
		 
		 
		 
		 
		
		
		
		
		
		
		
		
		
		
	}

}

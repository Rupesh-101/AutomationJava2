package cssselector;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelector {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\intel\\Desktop\\Automationclass\\AutomationTesting\\Browserfolder\\chromedriver.exe");

		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().timeouts().implicitlyWait(100, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		
		// Tag#id
		
		//driver.findElement(By.cssSelector("input#username")).sendKeys("value");
		
		// Tag.class
		
		//driver.findElement(By.cssSelector("input.input")).sendKeys("value1");
		
		// Tag[attribute='value']
		
		//driver.findElement(By.cssSelector("input[id='username']")).sendKeys("value2");
		
		// Tag.class[attribute='value']
		
		driver.findElement(By.cssSelector("input.input[id='username']")).sendKeys("value4");
		
		
		
		

	}

}

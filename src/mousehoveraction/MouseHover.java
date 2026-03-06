package mousehoveraction;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\intel\\Desktop\\Automationclass\\AutomationTesting\\Browserfolder\\chromedriver.exe");

		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.spicejet.com/");
		driver.manage().timeouts().implicitlyWait(100, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		// Mousehover action on element
		WebElement Mouse=driver.findElement(By.xpath("//*[@id=\"main-container\"]/div/div[1]/div[2]/div[1]/div/div[2]/div[3]/div/div[1]/div[1]"));
		
		Actions action=new Actions(driver);
		action.moveToElement(Mouse).build().perform();
		
		
		WebElement hover=driver.findElement(By.xpath("//*[@id=\"main-container\"]/div/div[1]/div[2]/div[1]/div/div[2]/div[1]/div/div[1]/div[1]"));
		Actions action1=new Actions(driver);
		action1.moveToElement(hover).build().perform();
		
		
		// perfrom click action
		
		WebElement click1=driver.findElement(By.xpath("/html/body"));
		click1.click();
	  
	  
	  
	  
	  
	  
	  


	}

}

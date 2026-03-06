package keyboardhandling;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keyboardhandling {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		
		
		WebElement username=driver.findElement(By.id("userName"));
		username.sendKeys("Team player");
		Thread.sleep(2000);
		
		WebElement email=driver.findElement(By.id("userEmail"));
		email.sendKeys("Team43player@gmail.com");
		Thread.sleep(2000);
		
		WebElement currentaddress=driver.findElement(By.id("currentAddress"));
		currentaddress.sendKeys("Shri Ram Nager Akola pin 444001 maharastra");
		Thread.sleep(2000);
		
		// now select the current address and paste into permanent address
		//Method 1
		Actions action=new Actions(driver);
		//action.keyDown(Keys.CONTROL);
		//action.sendKeys("a");
		//action.keyUp(Keys.CONTROL);
		//action.perform();
		
		Thread.sleep(3000);
		//or use Method 2 which is single line
		// this is select all method indicate as 'a'
		action.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
		Thread.sleep(2000);
		//  this is copy method indicate as 'c'
		
		action.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
		
		
		
		
		// so whatever copy as above need to paste into pernanent address to perfrom tab syntax
		
		action.sendKeys(Keys.TAB);
		action.perform();
		
		//  this is paste method indicate as 'v'
		action.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
		
		
		
		
		
	}

}

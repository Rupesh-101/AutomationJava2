package keyboardhandling;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardpressExample {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/key_presses?");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		  Actions action=new Actions(driver);
		  
			action.sendKeys(Keys.ENTER);
			/*
									 * Thread.sleep(2000); action.sendKeys(Keys.BACK_SPACE); Thread.sleep(2000);
									 * action.sendKeys(Keys.ADD); Thread.sleep(2000); action.sendKeys(Keys.CANCEL);
									 * Thread.sleep(2000); action.sendKeys(Keys.CLEAR); Thread.sleep(2000);
									 * action.sendKeys(Keys.DIVIDE); Thread.sleep(2000); action.sendKeys(Keys.END);
									 * Thread.sleep(2000);
									 */
		 
	}

}

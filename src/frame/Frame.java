package frame;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Frame {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\intel\\Desktop\\Automationclass\\AutomationTesting\\Browserfolder\\chromedriver.exe");

		ChromeDriver driver=new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().timeouts().implicitlyWait(100, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		// Switch to Frame
		WebElement Table=driver.findElement(By.className("demo-frame"));
		driver.switchTo().frame(Table);
		
		//Retrive the text of element inside the frame
		
		WebElement drag=driver.findElement(By.id("draggable"));
		System.out.println(drag.getText());
		
		
		WebElement drop=driver.findElement(By.id("droppable"));
		System.out.println(drop.getText());
		
		Actions action=new Actions(driver);
		
		Thread.sleep(6000);
		
		action.dragAndDrop(drag, drop).build().perform();
		
		// Switch out of frame to perfrom click action on Resizable 
		driver.switchTo().defaultContent();
		
		//perfrom click operation on outside frame element but it is not possible
		
		WebElement Resizable=driver.findElement(By.linkText("Resizable"));
		Resizable.click();
		
		
		
		
		

	}

}

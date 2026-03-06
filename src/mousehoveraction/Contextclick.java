package mousehoveraction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Contextclick {

	public static void main(String[] args) throws InterruptedException {
		 ChromeDriver driver=new ChromeDriver();
			
			driver.get("https://swisnl.github.io//jQuery-contextMenu/demo.html");
			driver.manage().window().maximize();
			
			// right click on element
			
			WebElement rightclick=driver.findElement(By.xpath("//span[text()='right click me']"));
			
			Actions action=new Actions(driver);
			action.moveToElement(rightclick).contextClick().build().perform();
			
			
			// perfrom click action under right click element
			
			WebElement Edit=driver.findElement(By.xpath("//span[text()='Edit']"));
			Edit.click();
			
			Thread.sleep(6000);
			
			driver.switchTo().alert().accept();
			
			
			
			
			

	}

}

package Scrolldown;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VisibilityofElementScrolldown {

	public static void main(String[] args) throws InterruptedException {
ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/");
		driver.manage().window().maximize();
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		WebElement FloatingMenu=driver.findElement(By.linkText("Floating Menu"));
		Thread.sleep(2000);
		js.executeScript("arguments[0].scrollIntoView();", FloatingMenu);
	}

}

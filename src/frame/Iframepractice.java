package frame;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframepractice {


		public static void main(String[] args) throws InterruptedException {
			System.setProperty("webdriver.chrome.driver","C:\\Users\\intel\\Desktop\\Automationclass\\AutomationTesting\\Browserfolder\\chromedriver.exe");

			ChromeDriver driver=new ChromeDriver();
			driver.get("https://omayo.blogspot.com/");
			driver.manage().timeouts().implicitlyWait(100, TimeUnit.SECONDS);
			driver.manage().window().maximize();
			
			// switch to iframe
			
			WebElement iframe1=driver.findElement(By.id("iframe1"));
			
			driver.switchTo().frame(iframe1);
			
			// click on element inside the frame
			/*
			 * Thread.sleep(2000); driver.findElement(By.xpath(
			 * "//*[@id=\"HTML4\"]/div[1]/table/tbody/tr/td[1]/a/img")).click();
			 * 
			 * driver.switchTo().frame(iframe1); driver.switchTo().defaultContent(); //
			 * click on outside frame element
			 * 
			 * WebElement Alert5=driver.findElement(By.id("alert2")); Alert5.click();
			 * //Thread.sleep(2000); // i want to switch on iframe again
			 * 
			 * //driver.switchTo().frame(iframe1);
			 */
			
			WebElement Link=driver.findElement(By.linkText("What is Selenium?"));
			System.out.println(Link.getText());
			
			Thread.sleep(3000);
			
			//driver.switchTo().defaultContent(); 
			driver.findElement(By.id("alert2")).click();
	}

}

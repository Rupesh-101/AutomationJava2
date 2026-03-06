package radiobutton;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobuttonpratice {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\intel\\Desktop\\Automationclass\\AutomationTesting\\Browserfolder\\chromedriver.exe");

		ChromeDriver driver=new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms10.htm");
		
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(400, TimeUnit.SECONDS);
		
		WebElement radio=driver.findElement(By.xpath("//input[@value='Beer']"));
		Thread.sleep(6000);
		
		
		String Attvalue=radio.getAttribute("value");
		System.out.println(Attvalue);
		radio.click();
		
		
		
		
	}

}

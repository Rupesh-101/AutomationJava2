package testNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class OrhmMain extends OrhmBaseTest {
	
	
	@Test
	public void Orhmlogin() throws InterruptedException
	{
	//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		Thread.sleep(2000);
	WebElement user=driver.findElement(By.name("username"));
    user.sendKeys("Admin");
    
	Thread.sleep(2000);
    WebElement pass=driver.findElement(By.name("password"));
    pass.sendKeys("admin123");
    
	Thread.sleep(2000);
    WebElement login=driver.findElement(By.xpath("//button[@type='submit']"));
    login.click();
    	
		
		
		
	}
	
	
	 
	

}

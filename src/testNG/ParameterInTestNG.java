package testNG;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;



public class ParameterInTestNG {
	
	@Test
	@Parameters({"username","password"})
	public void loginTest(String user,String pass)
	{
		
		System.out.println("Username :"+user);
		System.out.println("Password :"+pass);
		
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	driver.manage().window().maximize();
	
	driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
				
				
				
	WebElement user1=driver.findElement(By.name("username"));
    user1.sendKeys(user);
    
	
    WebElement pass1=driver.findElement(By.name("password"));
    pass1.sendKeys(pass);
    
	
    WebElement login1=driver.findElement(By.xpath("//button[@type='submit']"));
    login1.click();
		
		
		
		
	}
	
	
	
	
	
	

}

package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class SalesForceMain extends SalesForceBase {
	
	
	
	
	@Test
	public void salesforcelogin()
	{
		WebElement user=driver.findElement(By.id("username"));
	    user.sendKeys("sales");
	    
		
	    WebElement pass=driver.findElement(By.id("password"));
	    pass.sendKeys("sales1234556");
	    
		
	    WebElement login=driver.findElement(By.id("Login"));
	    login.click();
	    	
	}

}

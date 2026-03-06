package waitsinselenium;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Explicitwait {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/time/viewEmployeeTimesheet");
	    driver.manage().window().maximize();
		
		
		 // Method 1
	  
	    WebDriverWait Wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	    
	    WebElement Username=Wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
	    Username.sendKeys("Admin1234");
	   
	    
	    
	 
      // Method -2
	  // By Username=By.name("username");
	  //  WebDriverWait Wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	//	Wait.until(ExpectedConditions.visibilityOfElementLocated(Username));
		//   WebElement usernamelocated=driver.findElement(Username);
		//usernamelocated.sendKeys("Admin");
	
		
		
		
		
		
		
		
		

	}

}

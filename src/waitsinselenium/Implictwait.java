package waitsinselenium;

import java.util.concurrent.TimeUnit;

import org.bouncycastle.oer.its.ieee1609dot2.basetypes.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Implictwait {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/time/viewEmployeeTimesheet");
	    driver.manage().window().maximize();
	
	    
        driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
	    
	    WebElement user=driver.findElement(By.name("username"));
	    user.sendKeys("Admin");
	    
	    
	    WebElement pass=driver.findElement(By.name("password"));
	    pass.sendKeys("admin123");
	    
	    
	    
	    WebElement login=driver.findElement(By.xpath("//button[@type='submit']"));
	    login.click();
	    
	    
	    WebElement arrowdown=driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span/i"));
	    arrowdown.click();
	    
	    WebElement logout=driver.findElement(By.linkText("Logout"));
	    logout.click();
	    
	}
	
	
	

}

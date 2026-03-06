package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class OrhmBaseTest {
	
	public static WebDriver driver;
	
	String applicationurl="https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	
	 
	@BeforeMethod
	public void Openbrowser()
	{
		
		driver=new ChromeDriver();
		
		driver.get(applicationurl);
		
		driver.manage().window().maximize();
		
		
	}
	@AfterMethod
	public void Closebrowser()
	{
		//driver.close();
		
	}
	
	
	

}

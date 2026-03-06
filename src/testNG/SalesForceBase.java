package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class SalesForceBase {

public static WebDriver driver;
	
	String applicationur2="https://login.salesforce.com/";
	
	
	@BeforeMethod
	public void Openbrowser()
	{
		
		driver=new ChromeDriver();
		
		driver.get(applicationur2);
		
		driver.manage().window().maximize();
		
		
	}
	@AfterMethod
	public void Closebrowser()
	{
		//driver.close();
		
	}
	
	
	
	
	
	
	
}

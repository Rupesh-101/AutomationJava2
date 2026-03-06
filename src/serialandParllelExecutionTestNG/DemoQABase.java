package serialandParllelExecutionTestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DemoQABase {

	public static WebDriver driver;

	String DemoQAURL="https://demoqa.com/text-box";

	@Test
	@BeforeMethod
	public void OPenApplication()
	{
		driver=new ChromeDriver();
		driver.get(DemoQAURL);
		driver.manage().window().maximize();

	}
	@AfterMethod
	public void CloseApplication()
	{
		//driver.close();
	}


}

	
	
	
	
	


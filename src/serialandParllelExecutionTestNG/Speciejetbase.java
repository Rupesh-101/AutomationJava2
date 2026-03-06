package serialandParllelExecutionTestNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Speciejetbase {

	public static WebDriver driver;

	String SpecijetURL="https://www.spicejet.com/";

    @Test
	@BeforeMethod
	public void OPenApplication()
	{
		driver=new ChromeDriver();
		driver.get(SpecijetURL);
		driver.manage().window().maximize();

	}
	@AfterMethod
	public void CloseApplication()
	{
		//driver.close();
	}


}

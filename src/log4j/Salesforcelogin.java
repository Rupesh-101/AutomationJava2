package log4j;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.chrome.ChromeDriver;

public class Salesforcelogin {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
	    driver.manage().window().maximize();
		
  // instead of system.println we use logs4j which used to store data permanately in three different format
	    
	    EnrollnmentLoges.info("Main Java");
	    
	    
	    
	    
	}

}

package dropdown;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Singleselectiondropdown {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\intel\\Desktop\\Automationclass\\AutomationTesting\\Browserfolder\\chromedriver.exe");

		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		driver.manage().timeouts().implicitlyWait(100, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		
		
		// Single dropdown
		
		// 
		WebElement dropdown=driver.findElement(By.id("course"));
        Select option=new Select(dropdown);
        List<WebElement>Optionfield=option.getOptions();
        
        System.out.println(Optionfield.size());
        
        // Print all value from dropdown
        
        for(int i=0;i<Optionfield.size();i++)
        {
        	System.out.println(Optionfield.get(i).getAttribute("value"));
        }
		
		// All Value using Inhance for loop
        
        System.out.println("Enhace for loop");
        for(WebElement Optionvalue:Optionfield)
        {
        	System.out.println(Optionvalue.getText());
        }
        
       // Select Byindex()
        
      option.selectByIndex(1);
      Thread.sleep(6000);
      option.selectByValue("net");
      Thread.sleep(6000);
      option.selectByVisibleText("Python");
      option.selectByIndex(4);
      
      // getfirstselectoption select last select option
      
      WebElement Firstselectoption=option.getFirstSelectedOption();
      System.out.println("First Select option"+Firstselectoption.getText());
      
      //or 
      //String first=Firstselectoption.getText();
      //System.out.println(first);
      
      
      // getAllfirstselectoption select last select option
      
      List<WebElement>AllOption=option.getAllSelectedOptions();
      
      for(WebElement Alloptions:AllOption)
      {
    	  System.out.println("All select option"+Alloptions.getText());
      }
      
      
	}
	
	
	
	
	
	
	

}

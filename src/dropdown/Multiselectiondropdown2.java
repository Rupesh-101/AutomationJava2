package dropdown;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Multiselectiondropdown2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\intel\\Desktop\\Automationclass\\AutomationTesting\\Browserfolder\\chromedriver.exe");

		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		driver.manage().timeouts().implicitlyWait(100, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		
		
		// Multidropdown dropdown
		
		WebElement idedown=driver.findElement(By.id("ide"));
        Select ideoption=new Select(idedown);
        List<WebElement>Optionfield=ideoption.getOptions();
        
        System.out.println(Optionfield.size());
        
        for(WebElement ideoptiones:Optionfield)
        {
        	System.out.println(ideoptiones.getText());
        }
        
        // selectbymethod()
        ideoption.selectByIndex(0);
        ideoption.selectByValue("ij");
        ideoption.selectByVisibleText("NetBeans");
        //ideoption.selectByVisibleText("Visual Studio");
        
        // get first selectoption
        WebElement Firstselectoption=ideoption.getFirstSelectedOption();
        System.out.println("First select option"+Firstselectoption.getText());
        
        
     // getAllfirstselectoption 
        
        List<WebElement>AllOption=ideoption.getAllSelectedOptions();
        
        for(WebElement Alloptions:AllOption)
        {
      	  System.out.println("all selected option"+Alloptions.getText());
      	  
      	  
      	  // deselctbymethod()
      	ideoption.deselectByIndex(0);
      	ideoption.deselectByVisibleText("NetBeans");
      	ideoption.deselectByValue("ij");
      	  
        }
        
	}
}
        
     
        
        
        
        
        
        
        
        
        
        
        
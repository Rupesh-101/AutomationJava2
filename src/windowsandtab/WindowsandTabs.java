package windowsandtab;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowsandTabs {

	public static void main(String[] args) throws InterruptedException {
	

		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.gmail.com/");
		driver.manage().window().maximize();
		
		//read parent id
		String Parentid=driver.getWindowHandle();
		System.out.println("Parant id of window");
		System.out.println(Parentid);
		Thread.sleep(5000);
		
		// read child id- Example 1
		WebElement Childid1=driver.findElement(By.xpath("/html/body/div[2]/div[1]/div[2]/c-wiz/footer/ul/li[1]/a"));
		Childid1.click();
		
		// read and put into console- Example 1 
		
		  Set<String> child1=driver.getWindowHandles();
		  System.out.println("Parant id and single child id of window");
		  System.out.println(child1);
		 
				
				  Thread.sleep(5000); 
					
				  WebElement  Childid2=driver.findElement(By.linkText("Community"));
				  Childid2.click(); 
				  // read and put into console- Example 2
					
					  Set<String> child2=driver.getWindowHandles();
					  System.out.println("Parant id and two child id of window");
					  System.out.println(child2);
					  
					  
					  // to retrive the child inside child window id
					  
					  for (String window : child2) {
						    if (!window.equals(Parentid)) {
						        driver.switchTo().window(window);
						        System.out.println("Child inside child Window ID: " + window);
						    }
						}

					  
					  
					  
					  
					 
	}
}

// validate the condition

/*
 * if(child.contains(Parentid)) { System.out.println("True"); } else {
 * System.out.println("false"); }
 * 
 * }
 * 
 * }
 */

package windowsandtab;

import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tabsandwindows {

	public static void main(String[] args) throws InterruptedException {
        ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.gmail.com/");
		driver.manage().window().maximize();
       
		Thread.sleep(1000);
		// Switch to multiple tab inside window
		
		driver.switchTo().newWindow(WindowType.TAB);
		Thread.sleep(1000);
		// open url in new opened tab
		driver.get("https://www.opencart.com/");
		
		// print tittle of new open tab
		System.out.println(driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.TAB);
		Thread.sleep(1000);
		driver.get("https://login.salesforce.com/");
		System.out.println(driver.getTitle());
		
		// Switch to multiple Window 
		driver.switchTo().newWindow(WindowType.WINDOW);
		Thread.sleep(1000);
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		System.out.println(driver.getTitle());
		
		driver.switchTo().newWindow(WindowType.WINDOW);
		Thread.sleep(1000);
		driver.get("https://www.youtube.com/");
		System.out.println(driver.getTitle());
		
		
		
		
		
		
		
		
		
		
		
	}

}

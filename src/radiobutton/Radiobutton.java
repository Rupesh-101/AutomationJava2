package radiobutton;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Radiobutton {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\intel\\Desktop\\Automationclass\\AutomationTesting\\Browserfolder\\chromedriver.exe");

		ChromeDriver driver=new ChromeDriver();
		driver.get("https://echoecho.com/htmlforms10.htm");
		driver.manage().timeouts().implicitlyWait(100, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		// group of radio button select one by one 
		WebElement Table=driver.findElement(By.xpath("/html/body/div[2]/table[9]/tbody/tr/td[4]/table/tbody/tr/td/div/span/form/table[3]/tbody/tr/td/table/tbody/tr/td"));
		List<WebElement> group2=driver.findElements(By.name("group2"));
		int gropsize=group2.size();
		System.out.println(gropsize);
		
		for(int i=0;i<group2.size();i++)
		{
			group2.get(i).click();
			
			Thread.sleep(4000);
			for(int j=0;j<group2.size();j++)
			{
				
			String Return= group2.get(j).getAttribute("value")+" "+ group2.get(j).getAttribute("checked");
			System.out.println(Return);
			}
		}
		
		

	}

}

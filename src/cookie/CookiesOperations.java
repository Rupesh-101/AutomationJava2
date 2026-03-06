package cookie;

import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.chrome.ChromeDriver;

public class CookiesOperations {

	public static void main(String[] args) {

		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		driver.manage().window().maximize();
		

		// get size of all cookies on page
		
		Set<Cookie> Cookies=driver.manage().getCookies();
		int cookiesize=Cookies.size();
		System.out.println(cookiesize);
		
		// to print all cookie with their name and value
		
		for(Cookie value:Cookies)
		{
			System.out.println(value.getName()+"  "+value.getValue());
		}
		
	// to retrive specific cookie information like Expries date,path etc and other based on name	
		
		System.out.println(driver.manage().getCookieNamed("lotame_domain_check"));
		
		System.out.println(" %%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%    ");
		// add the cookie into application and get size and name of cookie
		
		Cookie Y1=new Cookie("Latest","sah88ksk9kbbkbaskb8yasi");
		driver.manage().addCookie(Y1);

		
		 Cookies=driver.manage().getCookies(); 
		 cookiesize=Cookies.size();
		  System.out.println(cookiesize);
		  
		 for(Cookie value:Cookies) {
		 System.out.println(value.getName()+"  "+value.getValue()); }
		 
	    
	    // delect all cookie after delect i want to get the size
		 driver.manage().deleteAllCookies();
		 Cookies=driver.manage().getCookies(); 
		 cookiesize=Cookies.size();
		  System.out.println(cookiesize);
		 
		 
		 
		 
		 
		 
		
	}

}

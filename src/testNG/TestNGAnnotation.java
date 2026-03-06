package testNG;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGAnnotation {
	
	@Test
	public void test()
	{
		System.out.println("This is Test Case");
	}
	@BeforeMethod
	public void beforeMethod()
	{
		System.out.println("This Will Execute before Every Method");
	}
	@AfterMethod
	public void afterMethod()
	{
		System.out.println("This Will Execute After Every Method");
	}
	@BeforeClass
	public void beforeclass()
	{
		System.out.println("This Will Execute before Every class");
	}
	@AfterClass
	public void afterclass()
	{
		System.out.println("This Will Execute After Every class");
	}
	
	
	@BeforeSuite
	public void beforesuite()
	{
		System.out.println("This Will Execute before suite");
	}
	@AfterSuite
	public void aftersuite()
	{
		System.out.println("This Will Execute After suite");
	}
	@BeforeTest
	public void beforetest()
	{
		System.out.println("This Will Execute before Every test");
	}
    @AfterTest
	public void aftertest()
	{
    	System.out.println("This Will Execute After Every test");
	}
	





}

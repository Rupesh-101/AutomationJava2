package testNG;

import org.testng.annotations.Test;

public class GroupingTest {
	
	
	@Test(groups="Sanity")
	public void Test1()
	{
		System.out.println("Sanity Test Case Run");
	}
     
	@Test(groups="Regression")
	public void Test2()
	{
		System.out.println("Regression Test Case Run");
	}
	
	
	 
	
}

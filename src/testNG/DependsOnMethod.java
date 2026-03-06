package testNG;

import static org.testng.Assert.fail;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethod {
	
	@Test
	public void test1()
	{
		System.out.println("test 1 executed sucessfull");
		Assert.fail("Login Failed");
	}
	@Test(dependsOnMethods="test1")
	public void test2()
	{
		System.out.println("test 2 executed sucessfull");
	}
	@Test(dependsOnMethods="test2")
	public void test3()
	{
		System.out.println("test 3 executed sucessfull");
	}

}

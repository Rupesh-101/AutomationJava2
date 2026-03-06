package testNG;

import org.testng.annotations.Test;

import net.bytebuddy.build.Plugin.Factory.UsingReflection.Priority;

public class TestNGAlphabatical {
	
	
	@Test
	public void delect()
	{
		
		System.out.println("Delect History");
		
	}
	
	@Test(priority=3)
	public void add()
	{
		System.out.println("Add History");
	}

	@Test
	public void Edit()
	{
		System.out.println("Edit History");
	}

	@Test(priority=2)
	public void select()
	{
		System.out.println("Select History");
	}

	@Test
	public void create()
	{
		System.out.println("Create History");
	}

	@Test(priority=1)
	public void unselect()
	{
		System.out.println("Unselect History");
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}

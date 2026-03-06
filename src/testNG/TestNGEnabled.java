package testNG;

import org.testng.annotations.Test;

public class TestNGEnabled {

	@Test(enabled=false)
	public void delect()
	{
		
		System.out.println("Delect History");
		
	}
	
	@Test
	public void add()
	{
		System.out.println("Add History");
	}

	@Test(enabled=false)
	public void Edit()
	{
		System.out.println("Edit History");
	}

	@Test(enabled=false)
	public void select()
	{
		System.out.println("Select History");
	}

	@Test
	public void create()
	{
		System.out.println("Create History");
	}

	@Test(enabled=true)
	public void unselect()
	{
		System.out.println("Unselect History");
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

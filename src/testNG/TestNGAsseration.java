package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNGAsseration {
	
	
	int expected=10;
	int actual=8 ;
	
	@Test
	public void Asserationtest()
	{
	
		//Assert.assertEquals(expected, actual);
		
		//Assert.assertNotEquals(expected, actual);
		
		
		//Assert.assertTrue(expected>2,"true");
		
		//Assert.assertFalse(actual<2,"false");
		
		//Assert.assertNull(actual, "Object is not null");
		
		Assert.assertNotNull(expected, "Object is not null");
		
	}
	
	
	
	
	
	
	

}

package testNG;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAsseration {
	
	
	@Test
	public void testSoftAssert()
	{
		SoftAssert Soft=new SoftAssert();
		
		System.out.println("Soft Assert 1 Sucessfull");
		Soft.assertEquals("A", "B","Soft assertequal");
		Soft.assertNotEquals("A", "A","Soft assert not equal");
		System.out.println("Soft Assert 4 Failed not equal");
		System.out.println("Soft Assert 2 Failed");
		Soft.assertTrue(false, "Soft assert fails");
		System.out.println("Soft Assert 3 False");
		
		Soft.assertAll();
		
		
		
		
		
		
	}	

} 

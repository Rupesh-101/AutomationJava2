package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAsseration {
	
	
	
	
	// assert.equal,assert.notequal,assert.true,assert.fails,assert.null,assert.notnull  all are hard asseration
	@Test
	public void testHardAssert()
	{
		System.out.println("Hard Asseration Test Sucessfull");
		Assert.assertEquals("A", "A");
		System.out.println("Hard Asseration Test UnSucessfull");
		
	}
 
}

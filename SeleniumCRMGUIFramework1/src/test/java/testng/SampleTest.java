package testng;

import org.testng.annotations.Test;

public class SampleTest {
	@Test(priority = 3)
	public void createContactTest()
	{
		System.out.println("Execute createContactTest");
	}
	
	
	@Test(priority = 1)
	public void createContactWithMobileTest()
	{
		System.out.println("Execute createContactWithMobileTest");
		
		
	}
	@Test(priority = 2)
	public void createContactWithPhoneNoTest()
	{
		System.out.println("Execute createContactWithPhoneNoTest");
		
		
	}
	
}

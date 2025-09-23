package testng;

import org.testng.annotations.Test;

public class InvocationCount {
	@Test(invocationCount = 10)
	public void createOrderTest()
	{
		System.out.println("Execute createOrderTest");
		
	}
	
	@Test(enabled = false)
	public void billingOfOrderTest()
	{
		System.out.println("Execute billingOfOrderTest");
	}

}

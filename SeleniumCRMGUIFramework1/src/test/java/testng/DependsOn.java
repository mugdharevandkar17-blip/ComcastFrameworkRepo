package testng;

import org.testng.annotations.Test;

public class DependsOn {
	@Test
	public void createOrderTest()
	{
		System.out.println("Execute createOrderTest");
		String srt=null;
		System.out.println(srt.equals("123"));
		
	}
	
	@Test(dependsOnMethods = "createOrderTest")
	public void billingOfOrderTest()
	{
		System.out.println("Execute billingOfOrderTest");
	}
}

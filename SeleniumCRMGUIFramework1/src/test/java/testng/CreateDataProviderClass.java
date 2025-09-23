package testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateDataProviderClass {
	@Test(dataProvider = "getData")
	public void Dptest(String firstname,String lastname) {
		System.out.println("FirstName : "+firstname+" ,LastName : "+lastname);	
	}

	@DataProvider
	public Object[][] getData(){
		 Object[][] objArr=new Object[3][2];
		 objArr[0][0]="Mugdha";
		 objArr[0][1]="KR";
		 
		 objArr[1][0]="Sachin";
		 objArr[1][1]="HM";
		 
		 objArr[2][0]="Reena";
		 objArr[2][1]="WW";
		 
		 return objArr;
		

}
	}

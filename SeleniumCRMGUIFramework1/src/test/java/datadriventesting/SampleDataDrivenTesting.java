package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class SampleDataDrivenTesting {

	public static void main(String[] args) throws IOException {
		// step1 : get  the java reprsentation of the pysical file 
		FileInputStream file=new FileInputStream("D:\\User\\Desktop\\commondata.properties");
		
		// step2 : using properties class , load  all the keys 
		Properties obj=new Properties(); 
		obj.load(file);
		
		//step3 : get the  value based on key
		System.out.println(obj.getProperty("browser"));
		System.out.println(obj.getProperty("url"));
		
	
}
}
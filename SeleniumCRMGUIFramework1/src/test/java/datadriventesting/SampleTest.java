package datadriventesting;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class SampleTest {

	public static void main(String[] args) throws Exception {
		
		//Step1: load and register the db driver
		Driver driverref = new Driver();
		DriverManager.registerDriver(driverref);
		
		//Step2: load and register the db driver
		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm","root@%","root");
		
		//create sql statement
		 Statement stat= conn.createStatement();
		 
		 //execute select query and get result
		 ResultSet result = stat.executeQuery("select * from project");
		 //ResultSet res = stat.executeQuery("desc project");
		 while(result.next())
		 {
			 //System.out.println(res.getString(1));
			//System.out.println(result.getString(6));
			 System.out.println(result.getString(1)+"\t"+result.getString(2)+"\t"+result.getString(3)+"\t"+result.getString(4)+"\t"+result.getString(5)+"\t"+result.getString(6));
		 }
		 //close the connection
		 conn.close();
		  
		

}}


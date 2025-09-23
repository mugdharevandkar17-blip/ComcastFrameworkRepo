package datadriventesting;

import java.sql.Connection;
import java.sql.DriverManager;

import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class InsertDataInsideDatabase {

	public static void main(String[] args) throws SQLException {
		Driver driverref = new Driver();
		DriverManager.registerDriver(driverref);
		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm","root@%","root");
		Statement stat= conn.createStatement();
		int res = stat.executeUpdate("insert into project values('NH_PROJ_095','Architect','26/08/2025','Swiggy_777','Ongoing','1');");
		System.out.println(res);
		
		conn.close();
	}
	
}

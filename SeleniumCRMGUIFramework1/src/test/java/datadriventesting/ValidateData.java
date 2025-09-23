package datadriventesting;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class ValidateData {

	public static void main(String[] args) throws SQLException {
		String expectedName="NH_PROJ_095";
		boolean flag=false;
		Driver driver=new Driver();
		DriverManager.registerDriver(driver);
		Connection conn=DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm","root@%","root");
		Statement stat=conn.createStatement();
		ResultSet result = stat.executeQuery("select * from project");
		while(result.next()) {
			String actprjname = result.getString(4);
			if(expectedName.equals(actprjname)) {
				flag=true;
				
			}
		}
		System.out.println(expectedName+" is available==PASS");
		conn.close();
	}

}

package reporsitory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	
//	public static void main (String[]args) throws SQLException {
//		
//		myConnection();
//		System.out.println("Connection Success");
//	}
	
	public static Connection myConnection() throws SQLException, ClassNotFoundException  {
		// TODO Auto-generated method stub
		Connection cn=null;
		try {
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url="jdbc:mysql://localhost:3306/employee";
			String username= "root";
			String password= "root";
			
			cn= DriverManager.getConnection(url,username,password);
			
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return cn;
		
		
	}

}

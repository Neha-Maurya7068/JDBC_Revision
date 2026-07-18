package jdbc_connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class MyConnection {
	
	public static void main(String[] args) {
		try {
			
//			MYSQL DRIVER LOADED AND REGISTERED
//		Class.forName("com.mysql.cj.jdbc.Driver");
		
		String url = "jdbc:mysql://localhost:3306/jdbc_02pm";
		String username = "root";
		String password = "Neha8052@#$";
		
//		Factory Design pattern
//		JDBC API		
		 Connection con = DriverManager.getConnection(url,username,password);
		 System.out.println(con);
		 
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}

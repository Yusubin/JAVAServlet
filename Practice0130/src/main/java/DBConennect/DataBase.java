package DBConennect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DataBase {
	private Connection con;
	public DataBase() {
		try {
			Class.forName("org.postgresql.Driver");
			System.out.println("");
			
			String url   = "jdbc:postgresql://aws-1-ap-south-1.pooler.supabase.com:6543/postgres?sslmode=require";
			String user  = "postgres.alpgssfoepyqblytspgi";
			String pw    = "Werwer0519!";
			
			con = DriverManager.getConnection(url, user, pw);
			System.out.println("postgresql Connection");
		}catch(ClassNotFoundException e) {
			e.printStackTrace();
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public Connection getConnection() {
		// TODO Auto-generated method stub
		return con;
	}


}

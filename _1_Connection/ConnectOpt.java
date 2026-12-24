package _1_Connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectOpt {
	public static final String Driver="com.mysql.cj.jdbc.Driver";
	public static final String url="jdbc:mysql://localhost:3306/advJava3_30";
	public static final String username="root";
    public static final String password=System.getenv("DB_PASSWORD");
	public static void main(String[] args) {
//		driver , LocalHost ,userName ,password
		try {
			// driver
			Class.forName(Driver);
			
			// Btana hai us jagah jakr kaam kro
			Connection con=DriverManager.getConnection(url,username,password);
			if(con!=null) {
				System.out.println("Connection is created");
			}
			else {
				System.out.println("Connection not created");
			}
			
		
		}
		catch(Exception e){
			System.out.println(e);
		};

	}

}

package _1_Connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class Connect {

	public static void main(String[] args) {
//		driver , LocalHost ,userName ,password
		try {
			// driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			// Btana hai us jagah jakr kaam kro
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/advJava3_30","root",System.getenv("DB_PASSWORD"));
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

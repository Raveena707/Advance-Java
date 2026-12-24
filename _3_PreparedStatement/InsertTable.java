package _3_PreparedStatement;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class InsertTable {
	
		public static final String Driver="com.mysql.cj.jdbc.Driver";
		public static final String url="jdbc:mysql://localhost:3306/advJava3_30";
		public static final String username="root";
	    public static final String password=System.getenv("DB_PASSWORD");
	    
	    public static final String query="insert into ducat values(?,?,?,?)";

	public static void main(String[] args) {
		try {
			
			Class.forName(Driver);
			
			
			Connection con=DriverManager.getConnection(url,username,password);
			
			PreparedStatement ps=con.prepareStatement(query);
			
//			InputstreamReader isr=new InputstreamReader(System.in);
			
			BufferedReader br =new BufferedReader( new InputStreamReader(System.in));
			System.out.println("Enter your Id");
			int id =Integer.parseInt(br.readLine());
			
			System.out.println("Enter your Name");
			String name=(br.readLine());
			
			System.out.println("Enter your Course");
			String Course =(br.readLine());
			
			System.out.println("Enter your Age");
			int age =Integer.parseInt(br.readLine());
			
			
//			"insert into ducat values(?,?,?,?)"
			ps.setInt(1,id);
			ps.setString(2,name);
			ps.setString(3,Course);
			ps.setInt(4,age);
//			
			
			int k= ps.executeUpdate();
			
			if(k!=0) {
				System.out.println("Data inserted");
			}
			else {
				System.out.println("Data is not inserted");
			}
			
		}
		
		catch(Exception e) {
			System.out.println(e);
			
		}
			

	}

}

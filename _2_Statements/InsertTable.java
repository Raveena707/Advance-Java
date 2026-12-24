package _2_Statements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertTable {
	
		public static final String Driver="com.mysql.cj.jdbc.Driver";
		public static final String url="jdbc:mysql://localhost:3306/advJava3_30";
		public static final String username="root";
	    public static final String password=System.getenv("DB_PASSWORD");
	    
	    public static final String query="insert into ducat values(12012,'Raveena','Java',25),(12013,'Shri','Python',30)";

	public static void main(String[] args) {
		try {
			
			Class.forName(Driver);
			
			
			Connection con=DriverManager.getConnection(url,username,password);
			
			Statement st=con.createStatement();
			
//			non select command executeUpdate use with variable
//			Statement is used for Creating query in a code or program basically it is static 
			
			int k= st.executeUpdate(query);
			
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

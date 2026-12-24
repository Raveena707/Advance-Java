package _2_Statements;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateTable {
	
		public static final String Driver="com.mysql.cj.jdbc.Driver";
		public static final String url="jdbc:mysql://localhost:3306/advJava3_30";
		public static final String username="root";
	    public static final String password=System.getenv("DB_PASSWORD");
	    
	    public static final String query="create table ducat(id int primary key,sname varchar(30),cname varchar(30),age int not null)";

	public static void main(String[] args) {
		try {
			
			Class.forName(Driver);
			
			
			Connection con=DriverManager.getConnection(url,username,password);
			
			Statement st=con.createStatement();
			
			/* Statements ->
			 * make proper communication with jdbc ->
			 * 
			 * 1.Statement 
			 * 2.Prepared statement
			 * 3.Callable Statement
			 * 
			 * Statement->
			 * i. Static queries
			 * ii.code ke andar hi query ka data de rkha hai
			 * pre define ->
			 * int a=10,b=20, c=40
			 * 
			 * insert into stud values ("raveena",12,"Delhi");
			 * 
			 * 2. Prepared statement ->
			 * i.Dynamic queries
			 * ii.code ko run krne k bad query ko value di h
			 * int a=s.nextInt(); user define data
			 * insert into stud values (?,?,?);
			 * 
			 * Callable Statement
			 * when we want to give data into multiple table
			 * or
			 *  Mutiple table se data lena ho.
			 *  
			 *  learn execution command 
			 *  1. Query k andar kahi bhi "Select"
			 *  Resultset-> ExecuteQuery();
			 *  
			 *  2.Query k andar non select command hai 
			 *  
			 *  var-> executeUpdate();
			 * 
			 * 
			 * */
			
			

			
//			non select command executeUpdate use with variable
//			Statement is used for Creating query in a code or program basically it is static 
			
			int k= st.executeUpdate(query);
			
			if(k==0) {
				System.out.println("Table is created");
			}
			else {
				System.out.println("Table is not created");
			}
			
		}
		
		catch(Exception e) {
			System.out.println(e);
			
		}
			

	}

}

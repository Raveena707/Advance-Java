package _5_Callable;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;

public class CallableIN {

	public static final String Driver="com.mysql.cj.jdbc.Driver";
	public static final String url="jdbc:mysql://localhost:3306/advJava3_30";
	public static final String username="root";
    public static final String password=System.getenv("DB_PASSWORD");
    
    
    public static final String query= "{Call register(?,?,?,?,?,?,?,?,?,?,?,?)}";
    
	public static void main(String[] args) {
		
try {
			
			Class.forName(Driver);
			
			
			Connection con=DriverManager.getConnection(url,username,password);
			
			BufferedReader br =new BufferedReader( new InputStreamReader(System.in));
			
			CallableStatement cs= con.prepareCall(query);
			
			System.out.println("Enter your Account number");
			cs.setInt(1,Integer.parseInt(br.readLine()));
			
			System.out.println("Enter your customerId");
			cs.setInt(2,Integer.parseInt(br.readLine()));
			
//			int cid =Integer.parseInt(br.readLine());
//			cs.setInt(2, cid);  alternative
			
			System.out.println("Enter your Name");
			cs.setString(3,(br.readLine()));
			
			System.out.println("Enter your Balance");
			cs.setInt(4,Integer.parseInt(br.readLine()));
			
			System.out.println("Enter your Account Type ");
			cs.setString(5,(br.readLine()));
			
			System.out.println("Enter your House Number");
			cs.setString(6,(br.readLine()));
			
			System.out.println("Enter your Street Name");
			cs.setString(7,(br.readLine()));
			
			System.out.println("Enter your City");
			cs.setString(8,(br.readLine()));
			System.out.println("Enter your State");
			cs.setString(9,(br.readLine()));
			
			System.out.println("Enter your Pincode");
			cs.setInt(10,Integer.parseInt(br.readLine()));
			System.out.println("Enter your Mail id");
			cs.setString(11,(br.readLine()));
			
			System.out.println("Enter your Phone no.");
			cs.setString(12,(br.readLine()));
			
			cs.execute();
			
			System.out.println("Record Inserted");
			
			
}
catch(Exception e) {
	System.out.println(e);
}

	}

}

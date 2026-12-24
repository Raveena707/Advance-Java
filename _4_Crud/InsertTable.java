package _4_Crud;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class InsertTable {
	
		public static final String Driver="com.mysql.cj.jdbc.Driver";
		public static final String url="jdbc:mysql://localhost:3306/advJava3_30";
		public static final String username="root";
	    public static final String password=System.getenv("DB_PASSWORD");
	    
	    public static final String GetAllData="select*from ducat";
	    public static final String GetDataById="select*from ducat where id=?";
	    public static final String InsertData="insert into ducat values(?,?,?,?)";
	    public static final String UpdateData="update ducat set sname=? ,cname=?,age=? where id=?";
	    public static final String DeleteData="Delete from ducat where id=?";

	public static void main(String[] args) {
		try {
			
			Class.forName(Driver);
			
			
			Connection con=DriverManager.getConnection(url,username,password);
			
			
			
//			InputstreamReader isr=new InputstreamReader(System.in);
			
			BufferedReader br =new BufferedReader( new InputStreamReader(System.in));
			
			PreparedStatement ps1= con.prepareStatement(GetAllData);
			PreparedStatement ps2= con.prepareStatement(GetDataById);
			PreparedStatement ps3= con.prepareStatement(InsertData);
			PreparedStatement ps4= con.prepareStatement(UpdateData);
			PreparedStatement ps5= con.prepareStatement(DeleteData);
			
			while(true) {
				System.out.println("\n----CRUD OPERATION----");
				System.out.println("1.Display all data");
				System.out.println("2.Display data by id");
				System.out.println("3.Insert new data");
				System.out.println("4.Update data");
				System.out.println("5.Delete data");
				System.out.println("6.Exit");
				
				System.out.println("Enter your choice");
				int choice= Integer.parseInt(br.readLine());
				
				switch(choice) {
				case 1:{
					ResultSet rs=ps1.executeQuery();
					
					System.out.println("--------------------------");
					 while(rs.next()) {
						 System.out.println(rs.getInt(1)+ "\t"+ rs.getString(2)+ "\t"+rs.getString(3)+ "\t"+rs.getString(4));
					 }
					 System.out.println("--------------------------");
				}
					 break;
				case 2:{
					System.out.println("Enter your Id");
					int id =Integer.parseInt(br.readLine());
					ps2.setInt(1,id);
					
                   ResultSet rs1=ps2.executeQuery();
					
					System.out.println("--------------------------");
					 while(rs1.next()) {
						 System.out.println(rs1.getInt(1)+ "\t"+ rs1.getString(2)+ "\t"+rs1.getString(3)+ "\t"+rs1.getString(4));
					 }
					 System.out.println("--------------------------");
				}
					 break;
					 
				case 3:{
					System.out.println("Enter your Id");
					int nid= Integer.parseInt(br.readLine());
					
					System.out.println("Enter your Name");
					String name = br.readLine();
					
					System.out.println("Enter your Course");
					String course = br.readLine();
					
					System.out.println("Enter your Age");
					int age = Integer.parseInt(br.readLine());
					
					ps3.setInt(1,nid);
					ps3.setString(2,name);
					ps3.setString(3,course);
					ps3.setInt(4,age);
					
					int k= ps3.executeUpdate();
					
					if(k>=0) {
						System.out.println("Record inserted");
					}
					else {
						System.out.println("Record not inserted");
					}
				}
					break;
				case 4:{
					System.out.println("Enter your id");
					int nid=Integer.parseInt(br.readLine());
					
					ps2.setInt(1,nid);
					ResultSet rs4=ps2.executeQuery();
					
					if(rs4.next()) {
						System.out.println("Old Name :" + rs4.getString(2));
						System.out.println("Enter your New Name :");
						String name=br.readLine();
						
						System.out.println("Old Course :" + rs4.getString(3));
						System.out.println("Enter your New Course :");
						String cname=br.readLine();
						
						System.out.println("Old Age :" + rs4.getString(4));
						System.out.println("Enter your New Age :");
						int age=Integer.parseInt(br.readLine());
						
						ps4.setString(1,name);
						ps4.setString(2,cname);
						ps4.setInt(3, age);
						ps4.setInt(4, nid);
						
						int k=ps4.executeUpdate();
						if(k>0) {
							System.out.println("Update done");
						}
						else {
							System.out.println("Failed to update");
						}
						
						
					}
					
					else {
						System.out.println("Id not exist");
					}
					
					break;
				}
				
				case 5:{
					System.out.println("Enter your id");
					int nid=Integer.parseInt(br.readLine());
					
					ps2.setInt(1,nid);
					ResultSet rs4=ps2.executeQuery();
					if(rs4.next()) {
						ps5.setInt(1,nid);
						int k=ps5.executeUpdate();
						if(k>0) {
							System.out.println("Update done");
						}
						else {
							System.out.println("Failed to update");
						}
						
					}
					else {
						System.out.println("Id not exist");
					}
					break;
				}
				
				case 6:{
					System.out.println("End");
					return;
				}
				
				default:{
					System.out.println("Invalid choice");
				}
					
					
					

					
				} 
				
			}
			
		}
		
		catch(Exception e) {
			System.out.println(e);
			
		}
			

	}

}

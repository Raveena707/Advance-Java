package com.logic.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static final String Driver="com.mysql.cj.jdbc.Driver";
	public static final String url="jdbc:mysql://localhost:3306/advJava3_30";
	public static final String username="root";
    public static final String password=System.getenv("DB_PASSWORD");
    
    public static Connection getConnection() {
    	
    	Connection con=null;
    	
    	try {
    		Class.forName(Driver);
    		con=DriverManager.getConnection(url,username,password);
    		
    	}
    	
    	catch(Exception e) {
    		
    		e.printStackTrace();
    		
    	}
    	
    	return con;
    }

	

}

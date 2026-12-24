package com.logic;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/login")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	public static final String Driver="com.mysql.cj.jdbc.Driver";
	public static final String url="jdbc:mysql://localhost:3306/advJava3_30";
	public static final String username="root";
    public static final String password=System.getenv("DB_PASSWORD");
    public static final String Query="Select * from uinfo where uname=? and pass=?";
    
    Connection con;
    
    public void init() throws ServletException{
    	
    	try {
    		Class.forName(Driver);
    		
    		con=DriverManager.getConnection(url,username,password);
    		
    	}
    	catch(ClassNotFoundException e){
    		 throw new ServletException("JDBC ka driver is not found");
    	}
    	
    	catch(SQLException e) {
    		throw new ServletException("Database Connection error");
    		
    	}
    	
    	
    }
	
	
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		res.setContentType("text/html");
		 PrintWriter pw= res.getWriter();
		 
		 String uname= req.getParameter("uname");
		 String password= req.getParameter("pass");
		 
		 try {
			PreparedStatement ps =con.prepareStatement(Query); 
			
			ps.setString(1, uname);
			ps.setString(2, password);
			
			ResultSet rs=ps.executeQuery();
			
			pw.println("<html><body bgcolor='black' text='white'><center>");
			
			if(rs.next()) {
				pw.print("<h2> Welcome "+ uname +"!!! </h2>");
			}
			else {
				pw.print("<h2> Invalid Username or Password </h2>");
			}
			
			pw.print("</center></body></html>");
			
		 }
		 
		 catch(Exception e) {
			 pw.print("<h3> Error: "+e.getMessage()+"</h3> ");
			 
		 }
		 
	}

}

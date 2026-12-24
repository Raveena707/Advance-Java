package com.logic;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/reg")
public class RegServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	
	public static final String Driver="com.mysql.cj.jdbc.Driver";
	public static final String url="jdbc:mysql://localhost:3306/advJava3_30";
	public static final String username="root";
    public static final String password=System.getenv("DB_PASSWORD");
    public static final String Query="insert into uinfo values(?,?,?,?)";
    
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
		
		if(con==null) {
			throw new ServletException("Database Connection is null");
		}
		
		res.setContentType("text/html");
		
		PrintWriter pw= res.getWriter();
		
		String fname= req.getParameter("fname");
		 String lname= req.getParameter("lname");
		 String uname= req.getParameter("uname");
		 String password= req.getParameter("pass");
		 
		 try {
			 
			 PreparedStatement ps=con.prepareStatement(Query);
			 ps.setString(1,fname);
			 ps.setString(2,lname);
			 ps.setString(3,uname);
			 ps.setString(4,password);
			 
			 ps.executeUpdate();
			 
			 pw.println("<html><body bgColor='black' text='white'> <center>");
			 pw.println("<h2>Registration Successfull</h2>");
			 pw.println("<a href='login.html' >Go to login page</a>");
			 pw.println("</center></body></html>");
			 
		 }
		 catch(Exception e) {
			 pw.println("<h3> Error: "+e.getMessage()+"</h3>");
		 }
		
		
		
		
		
		
	}

}

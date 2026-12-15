package com.logic;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/add") 
public class AddServlet extends GenericServlet {
	
	
	private static final long serialVersionUID = 1L;
	


	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		res.setContentType("text/html");
		 PrintWriter pw=res.getWriter();
//		 pw.println("<h1>inside Add servlet</h1>");
		 
		 
		 int first=Integer.parseInt(req.getParameter("first"));
		 int second=Integer.parseInt(req.getParameter("second"));
		 
		 pw.println("Addition of your number is:" +((first)+(second)));
		 
		 RequestDispatcher rd=req.getRequestDispatcher("AddOutput.html");
		 rd.include(req, res);
		 
		
	}

}

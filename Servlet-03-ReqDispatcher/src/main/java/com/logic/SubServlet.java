package com.logic;

import java.io.IOException;

import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/sub")
public class SubServlet extends GenericServlet {
	

	private static final long serialVersionUID = 1L;
	

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		res.setContentType("text/html");
		
		 PrintWriter pw=res.getWriter();
//		 pw.println("<h1>Inside Sub Servlet</h1>");
		 
		 int first= Integer.parseInt(req.getParameter("first"));
		 int second= Integer.parseInt(req.getParameter("second"));
		 
		 if(first>second) {
			 pw.println("Subtraction of your number is:"+ ((first)-(second)));
		 }
		 
		 else {
			 pw.println("Subtraction of your number is:"+ ((second)-(first)));
		 }
		 

		 RequestDispatcher rd=req.getRequestDispatcher("SubOutput.html");
		 rd.include(req, res);
		 
		 
		 
		 
		
	}

}

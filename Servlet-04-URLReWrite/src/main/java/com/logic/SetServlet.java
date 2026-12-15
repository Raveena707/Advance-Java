package com.logic;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/set")
public class SetServlet extends GenericServlet {
	private static final long serialVersionUID = 1L;
       

	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		res.setContentType("text/html");
		
		PrintWriter pw=res.getWriter();
		
		String book1= req.getParameter("book1");
		String book2= req.getParameter("book2");
		String book3= req.getParameter("book3");
		String book4= req.getParameter("book4");
		
		pw.print("<h1> Your books are added to cart</h1>");
		
		pw.print("<a href='get?book1="+ book1 + "&book2" + book2 + "&book3"+ book3 +  "&book4" + 
		book4+"'> Next </a>");
	}

}

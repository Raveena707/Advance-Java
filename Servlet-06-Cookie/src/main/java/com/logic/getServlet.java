package com.logic;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/get")
public class getServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
      

	public void service( HttpServletRequest req,  HttpServletResponse res) throws ServletException, IOException {
		
		
		res.setContentType("text/html");
		
		PrintWriter pw= res.getWriter();
		pw.print("<h1>Get Servlet</h1>");
		
		String book1= req.getParameter("book1");
		String book2= req.getParameter("book2");
		String book3= req.getParameter("book3");
		String book4= req.getParameter("book4");
		
		if(book1!=null) {
			pw.print("<li>"+ book1+"</li> <br>");
		}
		
		if(book2!=null) {
			pw.print("<li>"+ book2+"</li> <br>");
		}
		
		if(book3!=null) {
			pw.print("<li>"+ book3+"</li> <br>");
		}
		
		if(book4!=null) {
			pw.print("<li>"+ book4+"</li> <br>");
		}
		
		Cookie ck[]= req.getCookies(); 
		
		for(Cookie c: ck) {
			if(c.getName().equals("book_1")) {
				pw.print(c.getValue() +"<br>");
			}
			
			if(c.getName().equals("book_2")) {
				pw.print(c.getValue() +"<br>");
			}
			
			if(c.getName().equals("book_3")) {
				pw.print(c.getValue() +"<br>");
			}
			
			if(c.getName().equals("book_4")) {
				pw.print(c.getValue() +"<br>");
			}
		}
		
		
		
	
	}

}

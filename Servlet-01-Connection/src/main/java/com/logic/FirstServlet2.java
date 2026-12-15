package com.logic;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;


@WebServlet("/Server")
public class FirstServlet2 extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
   
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
//		MIME type
		
		res.setContentType("text/html");
		
		
//		PrintWriter
		PrintWriter pw =res.getWriter();
		pw.print("Hello this is a Generic Class");
		
	}

}

package com.logic;

import java.io.IOException;


import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/main" )
public class MainServlet extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
  	
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		res.setContentType("text/html");
		
		
		String Opt =req.getParameter("s");
		
		if(Opt.equalsIgnoreCase("add")){
			
			RequestDispatcher rd= req.getRequestDispatcher("add");
			rd.forward(req, res);
			
		}
		else {
			RequestDispatcher rd= req.getRequestDispatcher("sub");
			rd.forward(req, res);
			}
	}

}

package com.logic;

import java.io.IOException;

import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
@WebServlet("/logic")

public class Student extends GenericServlet{

	
	private static final long serialVersionUID = 1L;

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		res.setContentType("text/html");
		
		PrintWriter pw= res.getWriter();
		
		String name =req.getParameter("name");
		String gender =req.getParameter("gender");
		String Course =req.getParameter("courses");
		String doj =req.getParameter("date");
		String fee =req.getParameter("fee");
		String state =req.getParameter("state");
		
		pw.print("------Student Details------"+"<br>");
		pw.print("Name Of Student: " + name+"<br>");
		pw.print("Gender: " + gender+"<br>");
		pw.print("Course name: " + Course+"<br>");
		pw.print("Date of joining: " + doj+"<br>");
		pw.print("fee: " + fee+"<br>");
		pw.print("State name: " + state+"<br>");
	}

}

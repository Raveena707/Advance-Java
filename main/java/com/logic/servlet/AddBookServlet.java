package com.logic.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

import com.logic.bean.BookBean;
import com.logic.dao.AddBookDAO;

@WebServlet("/add")
public class AddBookServlet extends GenericServlet {
	private static final long serialVersionUID = 1L;
      
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		res.setContentType("text/html");
		PrintWriter pw=res.getWriter();
		
		BookBean bb = new  BookBean();
		
		bb.setId(Integer.parseInt(req.getParameter("id")));
		bb.setName((req.getParameter("name")));
		bb.setPrice(Integer.parseInt(req.getParameter("price")));
		bb.setAuthor((req.getParameter("author")));
		int k= new AddBookDAO().saveBook(bb);
		
		if (k>0) {
		pw.print("<font color=green>Book Added Successfully</font> <br>");
		RequestDispatcher rd=req.getRequestDispatcher("index.html");
		rd.include(req, res);
		}
		else {
			pw.print("<font color=red>Book failed to add</font> <br>");
			RequestDispatcher rd=req.getRequestDispatcher("index.html");
			rd.include(req, res);
		}
	}

}

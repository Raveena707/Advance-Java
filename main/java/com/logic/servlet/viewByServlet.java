package com.logic.servlet;

import java.io.IOException;
import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

import com.logic.bean.BookBean;
import com.logic.dao.viewByDAO;

@WebServlet("/viewBy")
public class viewByServlet extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		BookBean bb=new BookBean();
		bb.setId(Integer.parseInt(req.getParameter("id")));
		bb= new viewByDAO().getById(bb);
		
		req.setAttribute("bean",bb);
		req.getRequestDispatcher("/WEB-INF/viewOutput.jsp").include(req, res);
	}

}

package com.logic.servlet;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.GenericServlet;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

import com.logic.bean.BookBean;
import com.logic.dao.ViewBookDAO;

@WebServlet("/view")
public class ViewBookServlet extends GenericServlet {
	private static final long serialVersionUID = 1L;
       
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		ArrayList<BookBean> al= new ViewBookDAO().getAllBook();
		req.setAttribute("list", al);
		RequestDispatcher rd=req.getRequestDispatcher("/WEB-INF/ViewBook.jsp");
		rd.include(req,res);
	}

}

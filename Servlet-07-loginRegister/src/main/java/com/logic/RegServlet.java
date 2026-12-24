package com.logic;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/reg")
public class RegServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String QUERY = "insert into uinfo values(?,?,?,?)";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String fname = req.getParameter("fname");
        String lname = req.getParameter("lname");
        String uname = req.getParameter("uname");
        String password = req.getParameter("pass");
        if (uname == null || uname.isBlank() || password == null || password.isEmpty()) {
            res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Username and password are required");
            return;
        }

        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(QUERY)) {
            ps.setString(1, fname);
            ps.setString(2, lname);
            ps.setString(3, uname);
            ps.setString(4, PasswordUtil.hash(password));
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new ServletException("Registration failed", e);
        }

        res.setContentType("text/html;charset=UTF-8");
        PrintWriter pw = res.getWriter();
        pw.println("<html><body bgcolor='black' text='white'><center>");
        pw.println("<h2>Registration Successful</h2>");
        pw.println("<a href='login.html'>Go to login page</a>");
        pw.println("</center></body></html>");
    }
}

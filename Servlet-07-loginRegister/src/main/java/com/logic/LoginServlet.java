package com.logic;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static final String QUERY = "select pass from uinfo where uname=?";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String uname = req.getParameter("uname");
        String password = req.getParameter("pass");
        if (uname == null || password == null) {
            res.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        boolean valid = false;
        try (Connection con = DBUtil.getConnection();
             PreparedStatement ps = con.prepareStatement(QUERY)) {
            ps.setString(1, uname);
            try (ResultSet rs = ps.executeQuery()) {
                valid = rs.next() && PasswordUtil.matches(password, rs.getString("pass"));
            }
        } catch (SQLException e) {
            throw new ServletException("Login failed", e);
        }

        res.setContentType("text/html;charset=UTF-8");
        PrintWriter pw = res.getWriter();
        pw.println("<html><body bgcolor='black' text='white'><center>");
        pw.println(valid ? "<h2>Welcome " + escape(uname) + "!</h2>" : "<h2>Invalid Username or Password</h2>");
        pw.println("</center></body></html>");
    }

    private static String escape(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }
}

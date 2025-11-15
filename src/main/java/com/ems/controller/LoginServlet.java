package com.ems.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

import com.ems.dao.UserDao;
import com.ems.model.User;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        UserDao dao = new UserDao();
        User u = dao.authenticate(username, password);

        if (u != null) {
            req.getRequestDispatcher("employee.jsp").forward(req, resp);
        } else {
            req.setAttribute("error", "Invalid Credentials");
            req.getRequestDispatcher("login.html").forward(req, resp);
        }
    }
}

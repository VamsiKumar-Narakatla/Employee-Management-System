package com.ems.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class UpdateEmployeeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.getRequestDispatcher("update.jsp").forward(req, resp);
    }
}

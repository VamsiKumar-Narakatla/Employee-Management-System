package com.ems.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

import com.ems.dao.EmpDao;

public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        EmpDao dao = new EmpDao();

        req.setAttribute("total", dao.getTotalEmployees());
        req.setAttribute("max", dao.getMaxSalary());
        req.setAttribute("min", dao.getMinSalary());
        req.setAttribute("avg", dao.getAverageSalary());

        req.getRequestDispatcher("dashboard.jsp").forward(req, resp);
    }
}

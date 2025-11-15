package com.ems.controller;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.http.*;

import com.ems.dao.EmpDao;
import com.ems.model.Employee;

public class SortEmployeeServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String field = req.getParameter("field");
        String order = req.getParameter("order");

        EmpDao dao = new EmpDao();
        List<Employee> sorted = dao.sortEmployees(field, order);

        req.setAttribute("sortedList", sorted);
        req.getRequestDispatcher("sortemployee.jsp").forward(req, resp);
    }
}

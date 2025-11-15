package com.ems.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

import com.ems.dao.EmpDao;
import com.ems.model.Employee;
import com.ems.service.ValidationService;

public class SearchEmployeeServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String empid = req.getParameter("empid");

        ValidationService validator = new ValidationService();
        if (!validator.isValidId(empid)) {
            req.setAttribute("error", "Invalid ID");
            req.getRequestDispatcher("update.jsp").forward(req, resp);
            return;
        }

        EmpDao dao = new EmpDao();
        Employee emp = dao.searchById(Integer.parseInt(empid));

        if (emp == null) {
            req.setAttribute("error", "Employee Not Found");
            req.getRequestDispatcher("update.jsp").forward(req, resp);
            return;
        }

        req.setAttribute("emp", emp);
        req.getRequestDispatcher("updateemployee.jsp").forward(req, resp);
    }
}

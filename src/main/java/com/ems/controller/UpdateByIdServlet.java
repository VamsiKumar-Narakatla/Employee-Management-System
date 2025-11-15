package com.ems.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

import com.ems.dao.EmpDao;
import com.ems.model.Employee;
import com.ems.service.ValidationService;

public class UpdateByIdServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String id = req.getParameter("empid");
        String name = req.getParameter("empname");
        String age = req.getParameter("age");
        String salary = req.getParameter("salary");

        ValidationService validator = new ValidationService();

        if (!validator.isValidId(id)
                || !validator.isValidName(name)
                || !validator.isValidAge(age)
                || !validator.isValidSalary(salary)) {

            req.setAttribute("error", "Invalid details!");
            req.getRequestDispatcher("update.jsp").forward(req, resp);
            return;
        }

        Employee emp = new Employee(Integer.parseInt(id), name,
                Integer.parseInt(age), Double.parseDouble(salary));

        EmpDao dao = new EmpDao();
        boolean success = dao.updateEmployee(emp);

        if (success) {
            req.setAttribute("empname", name);
            req.setAttribute("name", "Updated");
            req.getRequestDispatcher("success.jsp").forward(req, resp);
        } else {
            req.setAttribute("error", "Update Failed!");
            req.getRequestDispatcher("update.jsp").forward(req, resp);
        }
    }
}

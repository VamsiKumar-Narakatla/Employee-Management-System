package com.ems.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.model.Employee;
import com.ems.service.ValidationService;
import com.ems.dao.EmpDao;

public class AddEmployeeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Open Add Employee Form
        RequestDispatcher rd = req.getRequestDispatcher("addemployee.jsp");
        rd.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("ename");
        String age = req.getParameter("age");
        String salary = req.getParameter("sal");

        ValidationService validator = new ValidationService();

        // VALIDATION
        if (!validator.isValidName(name)) {
            req.setAttribute("error", "Invalid Name! Only letters allowed.");
            req.getRequestDispatcher("addemployee.jsp").forward(req, resp);
            return;
        }

        if (!validator.isValidAge(age)) {
            req.setAttribute("error", "Invalid Age! Must be between 18 and 65.");
            req.getRequestDispatcher("addemployee.jsp").forward(req, resp);
            return;
        }

        if (!validator.isValidSalary(salary)) {
            req.setAttribute("error", "Invalid Salary! Must be greater than 0.");
            req.getRequestDispatcher("addemployee.jsp").forward(req, resp);
            return;
        }

        // CREATE EMPLOYEE OBJECT
        Employee emp = new Employee(
                name,
                Integer.parseInt(age),
                Double.parseDouble(salary)
        );

        EmpDao dao = new EmpDao();
        boolean success = dao.addEmployee(emp);

        if (success) {
            req.setAttribute("empname", name);
            req.setAttribute("name", "Added");
            req.getRequestDispatcher("success.jsp").forward(req, resp);
        } else {
            req.setAttribute("error", "Failed to Add Employee.");
            req.getRequestDispatcher("addemployee.jsp").forward(req, resp);
        }
    }
}

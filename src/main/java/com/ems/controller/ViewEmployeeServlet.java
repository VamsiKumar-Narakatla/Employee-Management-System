package com.ems.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.dao.EmpDao;
import com.ems.model.Employee;

public class ViewEmployeeServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        EmpDao dao = new EmpDao();
        List<Employee> list = dao.getAllEmployees();

        req.setAttribute("emplist", list);

        RequestDispatcher rd = req.getRequestDispatcher("viewemployee.jsp");
        rd.forward(req, resp);
    }
}

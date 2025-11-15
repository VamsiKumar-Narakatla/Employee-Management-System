package com.ems.controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

import com.ems.dao.EmpDao;
import com.ems.service.ValidationService;

public class DeleteByIdServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String id = req.getParameter("empid");

        ValidationService validator = new ValidationService();

        if (!validator.isValidId(id)) {
            req.setAttribute("error", "Invalid ID!");
            req.getRequestDispatcher("delete.jsp").forward(req, resp);
            return;
        }

        EmpDao dao = new EmpDao();
        boolean success = dao.deleteById(Integer.parseInt(id));

        if (success) {
            req.setAttribute("empname", "");
            req.setAttribute("name", "Deleted");
            req.getRequestDispatcher("success.jsp").forward(req, resp);
        } else {
            req.setAttribute("error", "Delete Failed!");
            req.getRequestDispatcher("delete.jsp").forward(req, resp);
        }
    }
}

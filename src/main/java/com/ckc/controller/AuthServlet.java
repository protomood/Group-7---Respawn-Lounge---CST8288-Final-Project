package com.ckc.controller;

import com.ckc.dao.UserDAO;
import com.ckc.factory.UserFactory;
import com.ckc.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

/**
 * Controller Servlet managing login, registration, and logout via HttpSession.
 *
 * @author Michael Muliro
 */
@WebServlet("/auth")
public class AuthServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("register".equals(action)) {
                String name = req.getParameter("name");
                String email = req.getParameter("email");
                String password = req.getParameter("password");
                String role = req.getParameter("role");

                User newUser = UserFactory.createUser(role, 0, name, email, password, 50.00);
                userDAO.registerUser(newUser);
                resp.sendRedirect("login.jsp?registered=1");
            } else {
                String email = req.getParameter("email");
                String password = req.getParameter("password");
                User user = userDAO.authenticate(email, password);
                if (user != null) {
                    HttpSession session = req.getSession(true);
                    session.setAttribute("currentUser", user);
                    resp.sendRedirect("dashboard");
                } else {
                    resp.sendRedirect("login.jsp?error=1");
                }
            }
        } catch (SQLException e) {
            throw new ServletException("Authentication database error", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);
        if (session != null) session.invalidate();
        resp.sendRedirect("login.jsp");
    }
}

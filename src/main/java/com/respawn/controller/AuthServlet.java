package com.respawn.controller;

import com.respawn.dao.UserDAO;
import com.respawn.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

/**
 * Controller Servlet managing user registration, authentication, and session logout (FR-01).
 *
 * @author Michael Muliro
 * @version 1.0
 */
@WebServlet("/auth")
public class AuthServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("login".equals(action)) {
                User user = userDAO.authenticate(req.getParameter("username"), req.getParameter("password"));
                if (user != null) {
                    HttpSession session = req.getSession();
                    session.setAttribute("currentUser", user);
                    resp.sendRedirect("dashboard");
                } else {
                    req.setAttribute("error", "Invalid username or password.");
                    req.getRequestDispatcher("login.jsp").forward(req, resp);
                }
            } else if ("register".equals(action)) {
                userDAO.register(
                    req.getParameter("username"),
                    req.getParameter("password"),
                    req.getParameter("email"),
                    req.getParameter("role")
                );
                resp.sendRedirect("login.jsp?registered=true");
            }
        } catch (SQLException e) {
            throw new ServletException("Database error during authentication", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);
        if (session != null) session.invalidate();
        resp.sendRedirect("login.jsp");
    }
}

package com.respawn.controller;

import com.respawn.dao.*;
import com.respawn.factory.TransactionFactory;
import com.respawn.model.User;
import com.respawn.service.credit.CoachingCreditStrategy;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

/**
 * Controller Servlet awarding lounge credits for donations, coaching, and maintenance (FR-03).
 *
 * @author Michael Muliro
 * @version 1.0
 */
@WebServlet("/contribute")
public class ContributionServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();
    private final LedgerDAO ledgerDAO = new LedgerDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("currentUser");
        if (user == null) { resp.sendRedirect("login.jsp"); return; }

        String category = req.getParameter("category");
        int hours = Integer.parseInt(req.getParameter("hours"));
        double earned = "COACHING".equals(category)
                ? new CoachingCreditStrategy().calculateCredits(hours, 15.0)
                : hours * 15.0;

        try {
            user.updateBalance(earned);
            userDAO.updateBalance(user.getUserId(), user.getCreditBalance());
            ledgerDAO.save(TransactionFactory.createTransaction(user.getUserId(), "CREDIT", category, earned));
            resp.sendRedirect("dashboard?msg=Credits+earned");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}

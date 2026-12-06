package com.ckc.controller;

import com.ckc.dao.*;
import com.ckc.factory.TransactionFactory;
import com.ckc.model.*;
import com.ckc.service.credit.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

/**
 * Handles member contributions (donations, training sessions, maintenance/work orders) to earn credits.
 *
 * @author Michael Muliro
 */
@WebServlet("/contribute")
public class ContributionAndWorkOrderServlet extends HttpServlet {
    private final ConsumableDAO consumableDAO = new ConsumableDAO();
    private final WorkOrderDAO workOrderDAO = new WorkOrderDAO();
    private final UserDAO userDAO = new UserDAO();
    private final LedgerDAO ledgerDAO = new LedgerDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("currentUser");
        String type = req.getParameter("contributionType");

        try {
            if ("DONATION".equals(type)) {
                int consumableId = Integer.parseInt(req.getParameter("consumableId"));
                double qty = Double.parseDouble(req.getParameter("qty"));
                Consumable item = consumableDAO.findById(consumableId);

                CreditCalculationStrategy strategy = new ConsumableDonationCreditStrategy();
                double earned = strategy.calculate(qty, item.getCreditRatePerUnit());

                consumableDAO.adjustStock(consumableId, qty);
                userDAO.updateBalance(user.getUserId(), earned);
                ledgerDAO.recordTransaction(TransactionFactory.createTransaction(
                        user.getUserId(), "CREDIT", "DONATION", "Donated " + qty + " " + item.getUnit() + " " + item.getItemName(), earned));

            } else if ("TRAINING".equals(type)) {
                String topic = req.getParameter("topic");
                CreditCalculationStrategy strategy = new TrainingAndWorkOrderCreditStrategy();
                double earned = strategy.calculate(1.0, 40.0);

                userDAO.updateBalance(user.getUserId(), earned);
                ledgerDAO.recordTransaction(TransactionFactory.createTransaction(
                        user.getUserId(), "CREDIT", "TRAINING", "Delivered Training: " + topic, earned));

            } else if ("COMPLETE_WORK_ORDER".equals(type)) {
                int workOrderId = Integer.parseInt(req.getParameter("workOrderId"));
                WorkOrder completed = workOrderDAO.completeOrder(workOrderId, user.getUserId());
                if (completed != null) {
                    userDAO.updateBalance(user.getUserId(), completed.getCreditReward());
                    ledgerDAO.recordTransaction(TransactionFactory.createTransaction(
                            user.getUserId(), "CREDIT", completed.getOrderType().equals("MAINTENANCE") ? "MAINTENANCE" : "WORK_ORDER",
                            "Completed: " + completed.getTitle(), completed.getCreditReward()));
                }
            } else if ("NEW_WORK_ORDER".equals(type)) {
                WorkOrder wo = new WorkOrder();
                wo.setOrderType(req.getParameter("orderType"));
                wo.setTitle(req.getParameter("title"));
                wo.setPriority(req.getParameter("priority"));
                wo.setCreditReward(Double.parseDouble(req.getParameter("creditReward")));
                workOrderDAO.createWorkOrder(wo);
            }
            resp.sendRedirect("dashboard?msg=contribution_recorded");
        } catch (SQLException e) {
            throw new ServletException("Error recording contribution", e);
        }
    }
}

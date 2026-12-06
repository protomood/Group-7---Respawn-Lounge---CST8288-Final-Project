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
import java.time.LocalDateTime;

/**
 * Handles kitchen equipment usage sessions and ingredient consumption debits (FR-03).
 *
 * @author Michael Muliro
 */
@WebServlet("/session")
public class SessionTrackingServlet extends HttpServlet {
    private final EquipmentDAO equipmentDAO = new EquipmentDAO();
    private final ConsumableDAO consumableDAO = new ConsumableDAO();
    private final SessionDAO sessionDAO = new SessionDAO();
    private final UserDAO userDAO = new UserDAO();
    private final LedgerDAO ledgerDAO = new LedgerDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession httpSession = req.getSession(false);
        if (httpSession == null || httpSession.getAttribute("currentUser") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) httpSession.getAttribute("currentUser");
        try {
            int equipmentId = Integer.parseInt(req.getParameter("equipmentId"));
            double hours = Double.parseDouble(req.getParameter("hours"));
            int consumableId = Integer.parseInt(req.getParameter("consumableId"));
            double consumableQty = Double.parseDouble(req.getParameter("consumableQty"));

            Equipment eq = equipmentDAO.findById(equipmentId);
            Consumable item = consumableDAO.findById(consumableId);

            CreditCalculationStrategy debitStrategy = new EquipmentUsageDebitStrategy();
            double equipmentDebit = debitStrategy.calculate(hours, eq.getHourlyCreditRate());
            double consumableDebit = (item != null && consumableQty > 0) ? (consumableQty * item.getCreditRatePerUnit()) : 0.0;
            double totalDebit = equipmentDebit + consumableDebit;

            UsageSession usageSession = new UsageSessionBuilder()
                    .forUser(user.getUserId())
                    .onEquipment(equipmentId)
                    .checkInAt(LocalDateTime.now())
                    .withHours(hours)
                    .withConsumables(item != null ? item.getItemName() : "None", consumableQty)
                    .totalDebit(totalDebit)
                    .build();

            sessionDAO.saveSession(usageSession);
            equipmentDAO.updateStatusAndWear(equipmentId, "AVAILABLE", hours);
            if (item != null && consumableQty > 0) {
                consumableDAO.adjustStock(consumableId, -consumableQty);
            }
            userDAO.updateBalance(user.getUserId(), -totalDebit);

            String desc = eq.getAssetTag() + " (" + hours + " hrs)" + (consumableQty > 0 ? " + " + consumableQty + " " + item.getItemName() : "");
            ledgerDAO.recordTransaction(TransactionFactory.createTransaction(user.getUserId(), "DEBIT", "SESSION_USAGE", desc, totalDebit));

            resp.sendRedirect("dashboard?msg=session_logged");
        } catch (SQLException e) {
            throw new ServletException("Error logging equipment session", e);
        }
    }
}

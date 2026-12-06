package com.ckc.controller;

import com.ckc.dao.*;
import com.ckc.model.*;
import com.ckc.observer.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Central Controller loading equipment, inventory, alerts, work orders, and monthly ledger data.
 *
 * @author Michael Muliro
 */
@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private final UserDAO userDAO = new UserDAO();
    private final EquipmentDAO equipmentDAO = new EquipmentDAO();
    private final ConsumableDAO consumableDAO = new ConsumableDAO();
    private final SessionDAO sessionDAO = new SessionDAO();
    private final WorkOrderDAO workOrderDAO = new WorkOrderDAO();
    private final LedgerDAO ledgerDAO = new LedgerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        try {
            User sessionUser = (User) session.getAttribute("currentUser");
            User freshUser = userDAO.findById(sessionUser.getUserId());
            session.setAttribute("currentUser", freshUser);

            List<Equipment> equipmentList = equipmentDAO.findAll();
            List<Consumable> consumableList = consumableDAO.findAll();

            // Run Observer checks for predictive maintenance & low consumable stock
            KitchenMonitorSubject monitor = new KitchenMonitorSubject();
            MaintenanceAndStockObserver alertObserver = new MaintenanceAndStockObserver();
            monitor.attach(alertObserver);
            for (Equipment eq : equipmentList) monitor.evaluateEquipment(eq);
            for (Consumable c : consumableList) monitor.evaluateConsumable(c);

            req.setAttribute("equipmentList", equipmentList);
            req.setAttribute("consumableList", consumableList);
            req.setAttribute("recentSessions", sessionDAO.findRecentSessions());
            req.setAttribute("openWorkOrders", workOrderDAO.findOpenOrders());
            req.setAttribute("ledgerList", ledgerDAO.findByUser(freshUser.getUserId()));
            req.setAttribute("unsettledDebits", ledgerDAO.getUnsettledDebitTotal(freshUser.getUserId()));
            req.setAttribute("alerts", alertObserver.getActiveAlerts());

            req.getRequestDispatcher("dashboard.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException("Error loading CKC dashboard", e);
        }
    }
}

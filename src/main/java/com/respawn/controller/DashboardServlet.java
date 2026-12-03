package com.respawn.controller;

import com.respawn.dao.*;
import com.respawn.model.*;
import com.respawn.observer.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Controller Servlet assembling station lists, inventory alerts, and monthly ledger data
 * for the authenticated user's dashboard (FR-04, FR-05, FR-06).
 *
 * @author Michael Muliro
 * @version 1.0
 */
@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private final StationDAO stationDAO = new StationDAO();
    private final PeripheralDAO peripheralDAO = new PeripheralDAO();
    private final LedgerDAO ledgerDAO = new LedgerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("currentUser");
        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }
        try {
            List<GamingStation> stations = stationDAO.findAll();
            List<Peripheral> peripherals = peripheralDAO.findAll();
            List<LedgerTransaction> transactions = ledgerDAO.findByUserId(user.getUserId());

            LoungeInventorySubject subject = new LoungeInventorySubject();
            MaintenanceAlertObserver alertObserver = new MaintenanceAlertObserver();
            subject.attach(alertObserver);
            stations.forEach(subject::checkStationMaintenance);
            peripherals.forEach(subject::checkPeripheralStock);

            req.setAttribute("stations", stations);
            req.setAttribute("peripherals", peripherals);
            req.setAttribute("transactions", transactions);
            req.setAttribute("alerts", alertObserver.getActiveAlerts());
            req.getRequestDispatcher("dashboard.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}

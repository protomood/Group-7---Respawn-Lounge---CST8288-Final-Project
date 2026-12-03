package com.respawn.controller;

import com.respawn.dao.*;
import com.respawn.factory.TransactionFactory;
import com.respawn.model.*;
import com.respawn.service.credit.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

/**
 * Controller Servlet processing gaming station reservations and credit debits (FR-03).
 *
 * @author Michael Muliro
 * @version 1.0
 */
@WebServlet("/book")
public class BookingServlet extends HttpServlet {
    private final StationDAO stationDAO = new StationDAO();
    private final BookingDAO bookingDAO = new BookingDAO();
    private final UserDAO userDAO = new UserDAO();
    private final LedgerDAO ledgerDAO = new LedgerDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("currentUser");
        if (user == null) { resp.sendRedirect("login.jsp"); return; }

        try {
            int stationId = Integer.parseInt(req.getParameter("stationId"));
            int hours = Integer.parseInt(req.getParameter("hours"));
            String rateType = req.getParameter("rateType");

            GamingStation station = stationDAO.findById(stationId);
            RateStrategy strategy = "PEAK".equals(rateType) ? new PeakHourRateStrategy() : new OffPeakRateStrategy();
            double totalCost = strategy.calculateCredits(hours, station.getHourlyCreditCost());

            if (user.getCreditBalance() < totalCost) {
                resp.sendRedirect("dashboard?error=Insufficient+credits");
                return;
            }

            Booking booking = new BookingBuilder()
                    .setUserId(user.getUserId())
                    .setStation(stationId)
                    .setDuration(hours)
                    .setTotalCredits(totalCost)
                    .build();

            bookingDAO.save(booking);
            stationDAO.incrementServiceHours(stationId, hours);
            user.updateBalance(-totalCost);
            userDAO.updateBalance(user.getUserId(), user.getCreditBalance());
            ledgerDAO.save(TransactionFactory.createTransaction(user.getUserId(), "DEBIT", "BOOKING", totalCost));

            resp.sendRedirect("dashboard?msg=Booking+confirmed");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}

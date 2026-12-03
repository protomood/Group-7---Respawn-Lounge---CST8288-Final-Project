package com.respawn.controller;

import com.respawn.adapter.*;
import com.respawn.dao.LedgerDAO;
import com.respawn.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

/**
 * Controller Servlet exporting a member's monthly ledger as a downloadable CSV report (FR-06).
 *
 * @author Michael Muliro
 * @version 1.0
 */
@WebServlet("/exportLedger")
public class LedgerExportServlet extends HttpServlet {
    private final LedgerDAO ledgerDAO = new LedgerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("currentUser");
        if (user == null) { resp.sendRedirect("login.jsp"); return; }

        try {
            ReportExporter exporter = new CsvLedgerReportAdapter();
            String csvData = exporter.export(ledgerDAO.findByUserId(user.getUserId()));
            resp.setContentType("text/csv");
            resp.setHeader("Content-Disposition", "attachment; filename=\"monthly_ledger.csv\"");
            resp.getWriter().write(csvData);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}

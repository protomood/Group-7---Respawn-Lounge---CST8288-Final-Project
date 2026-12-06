package com.ckc.controller;

import com.ckc.adapter.CsvLedgerReportAdapter;
import com.ckc.adapter.ReportExporter;
import com.ckc.dao.LedgerDAO;
import com.ckc.model.LedgerTransaction;
import com.ckc.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Exports a member's monthly credit/debit ledger as CSV using the Adapter pattern (FR-06).
 *
 * @author Michael Muliro
 */
@WebServlet("/export-ledger")
public class LedgerExportServlet extends HttpServlet {
    private final LedgerDAO ledgerDAO = new LedgerDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("currentUser");
        try {
            List<LedgerTransaction> transactions = ledgerDAO.findByUser(user.getUserId());
            ReportExporter exporter = new CsvLedgerReportAdapter();
            String csvOutput = exporter.export(transactions);

            resp.setContentType("text/csv");
            resp.setHeader("Content-Disposition", "attachment; filename=\"CKC_Monthly_Ledger.csv\"");
            resp.getWriter().write(csvOutput);
        } catch (SQLException e) {
            throw new ServletException("Failed to export ledger CSV", e);
        }
    }
}

package com.ckc.controller;

import com.ckc.dao.ConsumableDAO;
import com.ckc.dao.EquipmentDAO;
import com.ckc.model.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

/**
 * RBAC Controller allowing Kitchen-Techs to register equipment and consumables (FR-02).
 *
 * @author Michael Muliro
 */
@WebServlet("/setup")
public class EquipmentSetupServlet extends HttpServlet {
    private final EquipmentDAO equipmentDAO = new EquipmentDAO();
    private final ConsumableDAO consumableDAO = new ConsumableDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("currentUser") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("currentUser");
        if (!"KITCHEN_TECH".equals(user.getRole())) {
            resp.sendRedirect("dashboard?error=unauthorized");
            return;
        }

        String setupType = req.getParameter("setupType");
        try {
            if ("EQUIPMENT".equals(setupType)) {
                Equipment eq = new Equipment();
                eq.setAssetTag(req.getParameter("assetTag"));
                eq.setMake(req.getParameter("make"));
                eq.setModel(req.getParameter("model"));
                eq.setCategory(req.getParameter("category"));
                eq.setHourlyCreditRate(Double.parseDouble(req.getParameter("hourlyCreditRate")));
                eq.setServiceThresholdHours(Double.parseDouble(req.getParameter("serviceThresholdHours")));
                equipmentDAO.insertEquipment(eq);
            } else if ("CONSUMABLE".equals(setupType)) {
                Consumable c = new Consumable();
                c.setItemName(req.getParameter("itemName"));
                c.setUnit(req.getParameter("unit"));
                c.setCurrentStock(Double.parseDouble(req.getParameter("currentStock")));
                c.setDailyConsumptionRate(Double.parseDouble(req.getParameter("dailyConsumptionRate")));
                c.setMinThreshold(Double.parseDouble(req.getParameter("minThreshold")));
                c.setCreditRatePerUnit(Double.parseDouble(req.getParameter("creditRatePerUnit")));
                consumableDAO.insertConsumable(c);
            }
            resp.sendRedirect("dashboard?msg=setup_saved");
        } catch (SQLException e) {
            throw new ServletException("Error saving kitchen setup item", e);
        }
    }
}

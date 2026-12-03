package com.respawn.controller;

import com.respawn.dao.*;
import com.respawn.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

/**
 * RBAC-protected Controller Servlet allowing Lounge-Techs to register stations and peripherals (FR-02).
 *
 * @author Michael Muliro
 * @version 1.0
 */
@WebServlet("/setup")
public class LoungeSetupServlet extends HttpServlet {
    private final StationDAO stationDAO = new StationDAO();
    private final PeripheralDAO peripheralDAO = new PeripheralDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getSession().getAttribute("currentUser");
        if (user == null || !"LOUNGE_TECH".equals(user.getRole())) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied: Lounge-Tech role required.");
            return;
        }
        String type = req.getParameter("setupType");
        try {
            if ("station".equals(type)) {
                stationDAO.save(req.getParameter("name"), req.getParameter("platform"), Double.parseDouble(req.getParameter("cost")));
            } else if ("peripheral".equals(type)) {
                peripheralDAO.save(req.getParameter("name"), req.getParameter("category"),
                        Integer.parseInt(req.getParameter("qty")), 3, Double.parseDouble(req.getParameter("cost")));
            }
            resp.sendRedirect("dashboard?msg=Lounge+item+registered");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}

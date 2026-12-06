package com.ckc.dao;

import com.ckc.model.WorkOrder;
import com.ckc.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO managing maintenance tasks and member/client prep work orders.
 *
 * @author Dhruv Malan
 */
public class WorkOrderDAO {

    public List<WorkOrder> findOpenOrders() throws SQLException {
        List<WorkOrder> list = new ArrayList<>();
        String sql = "SELECT * FROM work_orders WHERE status = 'OPEN' ORDER BY FIELD(priority, 'HIGH', 'MEDIUM', 'LOW')";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                WorkOrder wo = new WorkOrder();
                wo.setWorkOrderId(rs.getInt("work_order_id"));
                wo.setOrderType(rs.getString("order_type"));
                wo.setTitle(rs.getString("title"));
                wo.setEquipmentId((Integer) rs.getObject("equipment_id"));
                wo.setAssignedTo((Integer) rs.getObject("assigned_to"));
                wo.setPriority(rs.getString("priority"));
                wo.setStatus(rs.getString("status"));
                wo.setCreditReward(rs.getDouble("credit_reward"));
                list.add(wo);
            }
        }
        return list;
    }

    public WorkOrder completeOrder(int workOrderId, int techUserId) throws SQLException {
        String selectSql = "SELECT * FROM work_orders WHERE work_order_id = ? AND status = 'OPEN'";
        String updateSql = "UPDATE work_orders SET status = 'COMPLETED', assigned_to = ? WHERE work_order_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement psSelect = conn.prepareStatement(selectSql)) {
            psSelect.setInt(1, workOrderId);
            try (ResultSet rs = psSelect.executeQuery()) {
                if (rs.next()) {
                    WorkOrder wo = new WorkOrder();
                    wo.setWorkOrderId(rs.getInt("work_order_id"));
                    wo.setOrderType(rs.getString("order_type"));
                    wo.setTitle(rs.getString("title"));
                    wo.setCreditReward(rs.getDouble("credit_reward"));

                    try (PreparedStatement psUpdate = conn.prepareStatement(updateSql)) {
                        psUpdate.setInt(1, techUserId);
                        psUpdate.setInt(2, workOrderId);
                        psUpdate.executeUpdate();
                    }
                    return wo;
                }
            }
        }
        return null;
    }

    public void createWorkOrder(WorkOrder wo) throws SQLException {
        String sql = "INSERT INTO work_orders (order_type, title, priority, status, credit_reward) VALUES (?, ?, ?, 'OPEN', ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, wo.getOrderType());
            ps.setString(2, wo.getTitle());
            ps.setString(3, wo.getPriority());
            ps.setDouble(4, wo.getCreditReward());
            ps.executeUpdate();
        }
    }
}

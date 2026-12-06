<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.ckc.model.*" %>
<%
    User user = (User) session.getAttribute("currentUser");
    if (user == null) { response.sendRedirect("login.jsp"); return; }
    List<Equipment> equipmentList = (List<Equipment>) request.getAttribute("equipmentList");
    List<Consumable> consumableList = (List<Consumable>) request.getAttribute("consumableList");
    List<WorkOrder> openWorkOrders = (List<WorkOrder>) request.getAttribute("openWorkOrders");
    List<LedgerTransaction> ledgerList = (List<LedgerTransaction>) request.getAttribute("ledgerList");
    List<String> alerts = (List<String>) request.getAttribute("alerts");
    Double unsettledDebits = (Double) request.getAttribute("unsettledDebits");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard | Community Kitchen Co-op</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="navbar">
    <div class="brand">Community Kitchen Co-op (CKC)</div>
    <div>
        <span><strong><%= user.getName() %></strong> (<%= user.getRole() %>)</span> &nbsp;|&nbsp;
        <span style="color:#10b981; font-weight:700;">Balance: <%= String.format("%.2f", user.getCreditBalance()) %> Credits</span> &nbsp;|&nbsp;
        <a href="auth" style="color:#f87171; text-decoration:none;">Logout</a>
    </div>
</div>

<div class="container">
    <!-- FR-05 Predictive Maintenance & Low-Stock Alerts (Observer Pattern) -->
    <% if (alerts != null && !alerts.isEmpty()) {
        for (String alert : alerts) { %>
            <div class="alert-banner"><%= alert %></div>
    <%  }
    } %>

    <div class="grid-2">
        <!-- FR-03: Log Equipment Usage & Ingredient Consumption (Builder + Strategy) -->
        <div class="card">
            <h3>Use Kitchen Station / Log Session (FR-03)</h3>
            <form action="session" method="post">
                <label>Select Equipment</label>
                <select name="equipmentId" required>
                    <% for (Equipment eq : equipmentList) { %>
                        <option value="<%= eq.getEquipmentId() %>"><%= eq.getAssetTag() %> - <%= eq.getMake() %> <%= eq.getModel() %> (<%= eq.getHourlyCreditRate() %> cr/hr)</option>
                    <% } %>
                </select>
                <label>Access Hours Used</label>
                <input type="number" step="0.5" min="0.5" value="2.0" name="hours" required>
                <label>Ingredient / Consumable Used</label>
                <select name="consumableId">
                    <% for (Consumable c : consumableList) { %>
                        <option value="<%= c.getConsumableId() %>"><%= c.getItemName() %> (<%= c.getCreditRatePerUnit() %> cr/<%= c.getUnit() %>)</option>
                    <% } %>
                </select>
                <label>Quantity Consumed</label>
                <input type="number" step="0.5" min="0" value="0" name="consumableQty">
                <button type="submit">Complete Session &amp; Debit Credits</button>
            </form>
        </div>

        <!-- FR-03: Contribute to Earn Credits -->
        <div class="card">
            <h3>Contribute &amp; Earn Credits</h3>
            <form action="contribute" method="post">
                <input type="hidden" name="contributionType" value="DONATION">
                <label>Donate Ingredient / Supply (+10% Bonus)</label>
                <select name="consumableId">
                    <% for (Consumable c : consumableList) { %>
                        <option value="<%= c.getConsumableId() %>"><%= c.getItemName() %> (<%= c.getUnit() %>)</option>
                    <% } %>
                </select>
                <label>Quantity Donated</label>
                <input type="number" step="0.5" min="1" value="5" name="qty" required>
                <button type="submit">Donate &amp; Earn Credits</button>
            </form>

            <% if ("TRAINER".equals(user.getRole())) { %>
            <hr style="border-color:#334155; margin:1.25rem 0;">
            <form action="contribute" method="post">
                <input type="hidden" name="contributionType" value="TRAINING">
                <label>Deliver Safety / Equipment Training Session (+40 cr)</label>
                <input type="text" name="topic" placeholder="e.g., Commercial Convection Oven Safety" required>
                <button type="submit">Log Training Session</button>
            </form>
            <% } %>
        </div>
    </div>

    <!-- FR-02 & FR-05: Equipment Status & Wear Hours -->
    <div class="card">
        <h3>Shared Kitchen Equipment &amp; Wear Tracking (FR-02 / FR-05)</h3>
        <table>
            <tr><th>Asset Tag</th><th>Equipment</th><th>Category</th><th>Rate</th><th>Wear Hours</th><th>Status</th></tr>
            <% for (Equipment eq : equipmentList) { %>
            <tr>
                <td><strong><%= eq.getAssetTag() %></strong></td>
                <td><%= eq.getMake() %> <%= eq.getModel() %></td>
                <td><%= eq.getCategory() %></td>
                <td><%= eq.getHourlyCreditRate() %> cr/hr</td>
                <td><%= eq.getWearHours() %> / <%= eq.getServiceThresholdHours() %> hrs</td>
                <td><span class="badge <%= eq.needsMaintenance() ? "badge-warn" : "badge-ok" %>"><%= eq.needsMaintenance() ? "SERVICE DUE" : eq.getStatus() %></span></td>
            </tr>
            <% } %>
        </table>
    </div>

    <!-- FR-04: Consumables & Projected Time Until Depletion -->
    <div class="card">
        <h3>Consumables &amp; Depletion Forecast (FR-04)</h3>
        <table>
            <tr><th>Item</th><th>Stock Level</th><th>Daily Usage</th><th>Projected Depletion</th><th>Status</th></tr>
            <% for (Consumable c : consumableList) { %>
            <tr>
                <td><%= c.getItemName() %></td>
                <td><%= c.getCurrentStock() %> <%= c.getUnit() %></td>
                <td><%= c.getDailyConsumptionRate() %> <%= c.getUnit() %>/day</td>
                <td><strong><%= c.getProjectedDaysToDepletion() %> days</strong></td>
                <td><span class="badge <%= c.isLowStock() ? "badge-warn" : "badge-ok" %>"><%= c.isLowStock() ? "RESTOCK SOON" : "HEALTHY" %></span></td>
            </tr>
            <% } %>
        </table>
    </div>

    <!-- Work Orders & Maintenance Queue -->
    <div class="card">
        <h3>Maintenance Tasks &amp; Client/Member Work Orders</h3>
        <table>
            <tr><th>Type</th><th>Title</th><th>Priority</th><th>Reward</th><th>Action</th></tr>
            <% for (WorkOrder wo : openWorkOrders) { %>
            <tr>
                <td><%= wo.getOrderType() %></td>
                <td><%= wo.getTitle() %></td>
                <td><%= wo.getPriority() %></td>
                <td>+<%= wo.getCreditReward() %> cr</td>
                <td>
                    <form action="contribute" method="post" style="margin:0;">
                        <input type="hidden" name="contributionType" value="COMPLETE_WORK_ORDER">
                        <input type="hidden" name="workOrderId" value="<%= wo.getWorkOrderId() %>">
                        <button type="submit" class="btn-sm">Complete &amp; Claim</button>
                    </form>
                </td>
            </tr>
            <% } %>
        </table>
    </div>

    <!-- FR-02 Kitchen-Tech Setup Panel -->
    <% if ("KITCHEN_TECH".equals(user.getRole())) { %>
    <div class="grid-2">
        <div class="card">
            <h3>Kitchen-Tech: Register New Equipment (FR-02)</h3>
            <form action="setup" method="post">
                <input type="hidden" name="setupType" value="EQUIPMENT">
                <label>Asset Tag (Unique)</label><input type="text" name="assetTag" placeholder="CKC-RNG-04" required>
                <label>Make</label><input type="text" name="make" placeholder="Garland" required>
                <label>Model</label><input type="text" name="model" placeholder="G60-6R24RR" required>
                <label>Category</label><input type="text" name="category" placeholder="Commercial Range" required>
                <label>Hourly Credit Rate</label><input type="number" step="0.5" name="hourlyCreditRate" value="12.0" required>
                <label>Service Threshold (Hours)</label><input type="number" name="serviceThresholdHours" value="100" required>
                <button type="submit">Add Equipment</button>
            </form>
        </div>
        <div class="card">
            <h3>Kitchen-Tech: Submit Maintenance / Client Work Order</h3>
            <form action="contribute" method="post">
                <input type="hidden" name="contributionType" value="NEW_WORK_ORDER">
                <label>Order Type</label>
                <select name="orderType">
                    <option value="MAINTENANCE">Equipment Maintenance</option>
                    <option value="EXTERNAL_CLIENT">External Client Catering Order</option>
                    <option value="MEMBER_PREP">Member Prep Request</option>
                </select>
                <label>Title / Description</label><input type="text" name="title" required>
                <label>Priority</label>
                <select name="priority"><option value="HIGH">HIGH</option><option value="MEDIUM">MEDIUM</option><option value="LOW">LOW</option></select>
                <label>Credit Reward</label><input type="number" step="1" name="creditReward" value="30" required>
                <button type="submit">Create Work Order</button>
            </form>
        </div>
    </div>
    <% } %>

       <!-- FR-06: Monthly Credit/Debit Ledger & CSV Adapter Export -->
    <div class="card">
        <h3>Monthly Credit/Debit Ledger (FR-06) — Unsettled Debits (Due within 10 Days): <span style="color:#f59e0b;"><%= String.format("%.2f", unsettledDebits) %> cr</span></h3>
        <p style="margin: 0.5rem 0 1rem 0;">
            <a href="export-ledger" class="btn btn-sm">Export CSV (Adapter Pattern)</a>
        </p>
        <table>
            <tr><th>Month</th><th>Type</th><th>Category</th><th>Description</th><th>Amount</th><th>Settled</th></tr>
            <% if (ledgerList != null) {
                for (LedgerTransaction tx : ledgerList) { %>
            <tr>
                <td><%= tx.getBillingMonth() %></td>
                <td><strong><%= tx.getType() %></strong></td>
                <td><%= tx.getActivityCategory() %></td>
                <td><%= tx.getDescription() %></td>
                <td><%= tx.getType().equals("CREDIT") ? "+" : "-" %><%= tx.getAmount() %> cr</td>
                <td><%= tx.isSettled() ? "Yes" : "Due in 10d" %></td>
            </tr>
            <%  }
            } %>
        </table>
    </div>

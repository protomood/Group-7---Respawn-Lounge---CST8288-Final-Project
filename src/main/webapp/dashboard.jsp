<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, com.respawn.model.*" %>
<%
    User user = (User) session.getAttribute("currentUser");
    if (user == null) { response.sendRedirect("login.jsp"); return; }
    List<GamingStation> stations = (List<GamingStation>) request.getAttribute("stations");
    List<LedgerTransaction> transactions = (List<LedgerTransaction>) request.getAttribute("transactions");
    List<String> alerts = (List<String>) request.getAttribute("alerts");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Respawn Lounge | Dashboard</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<nav class="navbar">
    <div class="brand">
        <span class="brand-badge">RESPAWN</span>
        <h1>Lounge Command Center</h1>
    </div>
    <div class="user-pill">
        <span><strong><%= user.getUsername() %></strong></span>
        <span class="role-tag"><%= user.getRole() %></span>
        <span class="balance-chip"><%= user.getCreditBalance() %> Credits</span>
        <a href="auth" class="logout-link">Logout</a>
    </div>
</nav>

<div class="container">

    <% if (alerts != null && !alerts.isEmpty()) { %>
        <div class="alert-stack">
            <% for (String alert : alerts) { %>
                <div class="alert">⚠ <%= alert %></div>
            <% } %>
        </div>
    <% } %>

    <div class="grid-2">
        <div class="card">
            <div class="card-header">
                <h2>Book a Gaming Station</h2>
            </div>
            <form action="book" method="post">
                <div class="form-group">
                    <label>Select Rig / Console</label>
                    <select name="stationId">
                        <% if (stations != null) { for (GamingStation s : stations) { %>
                            <option value="<%= s.getStationId() %>"><%= s.getStationName() %> — <%= s.getPlatformType() %> (<%= s.getHourlyCreditCost() %> cr/hr)</option>
                        <% } } %>
                    </select>
                </div>
                <div class="form-group">
                    <label>Duration (Hours)</label>
                    <input type="number" name="hours" min="1" max="8" value="1" required>
                </div>
                <div class="form-group">
                    <label>Pricing Strategy</label>
                    <select name="rateType">
                        <option value="OFFPEAK">Off-Peak Rate (20% Discount)</option>
                        <option value="PEAK">Peak Evening Rate (+25% Surcharge)</option>
                    </select>
                </div>
                <button type="submit" class="btn">Confirm Booking & Debit Credits</button>
            </form>
        </div>

        <div class="card">
            <div class="card-header">
                <h2>Log Community Contribution</h2>
            </div>
            <form action="contribute" method="post">
                <div class="form-group">
                    <label>Contribution Type</label>
                    <select name="category">
                        <option value="DONATION">Peripheral Donation (15 cr/unit)</option>
                        <option value="COACHING">E-Sports Coaching Clinic (25 cr/hr)</option>
                        <option value="MAINTENANCE">Station Hardware Repair (15 cr/hr)</option>
                    </select>
                </div>
                <div class="form-group">
                    <label>Hours / Quantity Contributed</label>
                    <input type="number" name="hours" min="1" max="10" value="1" required>
                </div>
                <button type="submit" class="btn">Submit & Claim Credits</button>
            </form>
        </div>
    </div>

    <% if ("LOUNGE_TECH".equals(user.getRole())) { %>
    <div class="card">
        <div class="card-header">
            <h2>Lounge-Tech Admin: Register New Station</h2>
            <span class="role-tag">TECH ACCESS ONLY</span>
        </div>
        <form action="setup" method="post" class="grid-2" style="margin-bottom: 0;">
            <input type="hidden" name="setupType" value="station">
            <div class="form-group">
                <label>Station Name</label>
                <input type="text" name="name" placeholder="e.g. Rig-Beta-03" required>
            </div>
            <div class="form-group">
                <label>Platform Specs</label>
                <input type="text" name="platform" placeholder="e.g. PC RTX 4080" required>
            </div>
            <div class="form-group">
                <label>Hourly Credit Cost</label>
                <input type="number" step="0.01" name="cost" placeholder="15.00" required>
            </div>
            <div class="form-group" style="display:flex; align-items:flex-end;">
                <button type="submit" class="btn">Add Station to Catalog</button>
            </div>
        </form>
    </div>
    <% } %>

    <div class="card">
        <div class="card-header">
            <h2>Monthly Credit / Debit Ledger</h2>
            <a href="exportLedger" class="btn btn-secondary">⬇ Export CSV Report</a>
        </div>
        <div class="table-wrap">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Type</th>
                        <th>Category</th>
                        <th>Amount</th>
                        <th>Timestamp</th>
                    </tr>
                </thead>
                <tbody>
                    <% if (transactions != null && !transactions.isEmpty()) { %>
                        <% for (LedgerTransaction tx : transactions) { %>
                            <tr>
                                <td>#<%= tx.getTransactionId() %></td>
                                <td>
                                    <span class="<%= "CREDIT".equals(tx.getTransactionType()) ? "badge-credit" : "badge-debit" %>">
                                        <%= tx.getTransactionType() %>
                                    </span>
                                </td>
                                <td><%= tx.getCategory() %></td>
                                <td><strong><%= tx.getAmount() %> cr</strong></td>
                                <td style="color: var(--text-muted);"><%= tx.getCreatedAt() %></td>
                            </tr>
                        <% } %>
                    <% } else { %>
                        <tr>
                            <td colspan="5" style="text-align:center; color: var(--text-muted); padding: 24px;">
                                No transactions recorded yet. Book a station or log a contribution above!
                            </td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
        </div>
    </div>

</div>
</body>
</html>

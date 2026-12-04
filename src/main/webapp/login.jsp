<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Respawn Lounge | Sign In</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-container">
    <div class="brand" style="margin-bottom: 14px;">
        <span class="brand-badge">RESPAWN</span>
        <h1>E-Sports Lounge</h1>
    </div>
    <p class="subtitle">Sign in to book gaming stations, earn credits, and view your ledger.</p>

    <% if (request.getAttribute("error") != null) { %>
        <div class="alert alert-error" style="margin-bottom: 16px;"><%= request.getAttribute("error") %></div>
    <% } %>

    <form action="${pageContext.request.contextPath}/auth" method="post">
        <input type="hidden" name="action" value="login">
        <div class="form-group">
            <label>Username</label>
            <input type="text" name="username" placeholder="e.g. player1" required>
        </div>
        <div class="form-group">
            <label>Password</label>
            <input type="password" name="password" placeholder="••••••••" required>
        </div>
        <button type="submit" class="btn">Sign In</button>
    </form>

    <div class="auth-footer">
        New to Respawn Lounge? <a href="register.jsp">Create an account</a>
    </div>
</div>
</body>
</html>

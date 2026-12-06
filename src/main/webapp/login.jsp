<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login | Community Kitchen Co-op (CKC)</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="auth-box">
    <h2>Community Kitchen Co-op</h2>
    <p style="color:#94a3b8; font-size:0.9rem;">Sign in to manage stations, supplies &amp; co-op credits.</p>
    <% if (request.getParameter("error") != null) { %>
        <div class="alert-banner">Invalid email or password.</div>
    <% } %>
    <% if (request.getParameter("registered") != null) { %>
        <div class="alert-banner" style="border-color:#10b981; color:#a7f3d0;">Registration successful! Please log in.</div>
    <% } %>
    <form action="auth" method="post">
        <input type="hidden" name="action" value="login">
        <label>Email</label>
        <input type="email" name="email" placeholder="mahmoud@ckc.ca" required>
        <label>Password</label>
        <input type="password" name="password" placeholder="pass123" required>
        <button type="submit" style="width:100%;">Log In</button>
    </form>
    <p style="margin-top:1rem; font-size:0.85rem; color:#94a3b8;">
        New co-op member? <a href="register.jsp" style="color:#10b981;">Create an account</a>
    </p>
</div>
</body>
</html>

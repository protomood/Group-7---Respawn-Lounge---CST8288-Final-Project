<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register | Community Kitchen Co-op (CKC)</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="auth-box">
    <h2>Join Community Kitchen Co-op</h2>
    <form action="auth" method="post">
        <input type="hidden" name="action" value="register">
        <label>Full Name</label>
        <input type="text" name="name" required>
        <label>Email</label>
        <input type="email" name="email" required>
        <label>Password</label>
        <input type="password" name="password" required>
        <label>Co-op Role</label>
        <select name="role">
            <option value="USER">User (Standard Member)</option>
            <option value="TRAINER">Trainer (Food &amp; Equipment Safety)</option>
            <option value="KITCHEN_TECH">Kitchen-Tech (Maintenance &amp; Prep Orders)</option>
        </select>
        <button type="submit" style="width:100%;">Register (+50 Welcome Credits)</button>
    </form>
    <p style="margin-top:1rem; font-size:0.85rem;"><a href="login.jsp" style="color:#10b981;">Back to Login</a></p>
</div>
</body>
</html>

<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Respawn Lounge | Register</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="auth-container">
    <div class="brand" style="margin-bottom: 14px;">
        <span class="brand-badge">RESPAWN</span>
        <h1>Create Account</h1>
    </div>
    <p class="subtitle">Join the community and receive 50.00 starter credits.</p>

    <form action="auth" method="post">
        <input type="hidden" name="action" value="register">
        <div class="form-group">
            <label>Username</label>
            <input type="text" name="username" placeholder="Choose a gamertag" required>
        </div>
        <div class="form-group">
            <label>Email Address</label>
            <input type="email" name="email" placeholder="you@example.com" required>
        </div>
        <div class="form-group">
            <label>Password</label>
            <input type="password" name="password" placeholder="Create a password" required>
        </div>
        <div class="form-group">
            <label>Member Role</label>
            <select name="role">
                <option value="PLAYER">Player</option>
                <option value="COACH">Coach</option>
                <option value="LOUNGE_TECH">Lounge-Tech</option>
            </select>
        </div>
        <button type="submit" class="btn">Create Account</button>
    </form>

    <div class="auth-footer">
        Already have an account? <a href="login.jsp">Sign in</a>
    </div>
</div>
</body>
</html>

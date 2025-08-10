<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<jsp:include page="templates/header.jsp" />

<div class="container">
    <h2>User Registration</h2>

    <% String successMessage = (String) request.getAttribute("successMessage");
        String errorMessage = (String) request.getAttribute("errorMessage");
        if (successMessage != null) { %>
    <div class="message success"><%= successMessage %></div>
    <% } else if (errorMessage != null) { %>
    <div class="message error"><%= errorMessage %></div>
    <% } %>

    <form action="register" method="post">
        <label for="full_name">Full Name:</label>
        <input type="text" name="full_name" id="full_name" required>

        <label for="email">Email:</label>
        <input type="email" name="email" id="email" required>

        <label for="password">Password:</label>
        <input type="password" name="password" id="password" required>

        <label for="role">Role:</label>
        <select name="role" id="role" required>
            <option value="customer">Customer</option>
            <option value="staff">Staff</option>
            <option value="admin">Admin</option>
        </select>

        <label for="phone">Phone:</label>
        <input type="text" name="phone" id="phone">

        <label for="license_number">License Number:</label>
        <input type="text" name="license_number" id="license_number">

        <input type="submit" value="Register">
    </form>
</div>

<jsp:include page="templates/footer.jsp" />
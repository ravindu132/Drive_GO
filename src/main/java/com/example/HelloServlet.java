package com.example;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class HelloServlet extends HttpServlet {

    private static final Logger LOGGER = Logger.getLogger(HelloServlet.class.getName());

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");

        // Simple validation
        if (name == null || name.trim().isEmpty() || email == null || email.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Name and email cannot be empty.");
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }

        // Email format validation
        String emailPattern = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if (!email.matches(emailPattern)) {
            request.setAttribute("errorMessage", "Invalid email format.");
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }

        Connection conn = null;
        PreparedStatement stmt = null;

        try {
            // 1️⃣ Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2️⃣ Connect to the database
            String url = "jdbc:mysql://localhost:3306/mywebapp";
            String dbUser = "root"; // change if different
            String dbPass = "Ravindu@333"; // change to your MySQL password
            conn = DriverManager.getConnection(url, dbUser, dbPass);

            // 3️⃣ Prepare SQL INSERT statement
            String sql = "INSERT INTO users (name, email) VALUES (?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, name);
            stmt.setString(2, email);

            // 4️⃣ Execute update
            int rowsInserted = stmt.executeUpdate();

            if (rowsInserted > 0) {
                request.setAttribute("successMessage", "Form submitted successfully!");
            } else {
                request.setAttribute("errorMessage", "Something went wrong. Please try again.");
            }

        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "Database driver not found.", e);
            request.setAttribute("errorMessage", "Database driver not found.");
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Database error: " + e.getMessage(), e);
            request.setAttribute("errorMessage", "Database error: " + e.getMessage());
        } finally {
            // Close resources
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                LOGGER.log(Level.SEVERE, "Error closing resources.", e);
            }
        }

        // Redirect back to JSP with message
        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}

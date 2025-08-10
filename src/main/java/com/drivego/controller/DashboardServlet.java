package com.drivego.controller;

import com.drivego.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("user") != null) {
            User user = (User) session.getAttribute("user");
            String role = user.getRole();

            switch (role) {
                case "Owner":
                case "Admin":
                    request.getRequestDispatcher("/admin/dashboard.jsp").forward(request, response);
                    break;
                case "Senior Employee":
                case "Customer support":
                    request.getRequestDispatcher("/staff/dashboard.jsp").forward(request, response);
                    break;
                case "Regular Customer":
                    request.getRequestDispatcher("/customer/dashboard.jsp").forward(request, response);
                    break;
                case "Marketing manager":
                    request.getRequestDispatcher("/marketing/dashboard.jsp").forward(request, response);
                    break;
                default:
                    // Handle unknown role or redirect to a generic dashboard
                    request.setAttribute("errorMessage", "Unknown user role.");
                    request.getRequestDispatcher("/login.jsp").forward(request, response);
                    break;
            }
        } else {
            // Not logged in, redirect to login page
            response.sendRedirect(request.getContextPath() + "/login.jsp");
        }
    }
}

package com.drivego.filter;

import com.drivego.model.User;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebFilter("/*")
public class AuthenticationFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Initialization code if needed
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);

        String path = httpRequest.getRequestURI().substring(httpRequest.getContextPath().length());

        // Public resources that do not require authentication
        if (path.startsWith("/login.jsp") || path.startsWith("/login") ||
            path.startsWith("/index.jsp") || path.startsWith("/register") ||
            path.startsWith("/css/") || path.startsWith("/js/") ||
            path.startsWith("/images/")) {
            chain.doFilter(request, response);
            return;
        }

        // Check if user is logged in
        boolean isLoggedIn = (session != null && session.getAttribute("user") != null);

        if (isLoggedIn) {
            User user = (User) session.getAttribute("user");
            String role = user.getRole();

            // Role-based access control
            if (path.startsWith("/admin/") && !("Owner".equals(role) || "Admin".equals(role))) {
                httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied");
                return;
            } else if (path.startsWith("/staff/") && !("Owner".equals(role) || "Admin".equals(role) || "Senior Employee".equals(role) || "Customer support".equals(role))) {
                httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied");
                return;
            } else if (path.startsWith("/customer/") && !("Owner".equals(role) || "Admin".equals(role) || "Regular Customer".equals(role))) {
                httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied");
                return;
            } else if (path.startsWith("/marketing/") && !("Owner".equals(role) || "Admin".equals(role) || "Marketing manager".equals(role))) {
                httpResponse.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied");
                return;
            }

            // If authorized, continue the chain
            chain.doFilter(request, response);
        } else {
            // If not logged in, redirect to login page
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
        }
    }

    @Override
    public void destroy() {
        // Cleanup code if needed
    }
}

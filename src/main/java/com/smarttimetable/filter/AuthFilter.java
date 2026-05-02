package com.smarttimetable.filter;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Authentication Filter.
 * Intercepts all requests and checks for valid admin session.
 * Allows access to login page, static resources (CSS/JS/images) without authentication.
 */
public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // No initialization needed
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        String uri = request.getRequestURI();
        String contextPath = request.getContextPath();
        String path = uri.substring(contextPath.length());

        // Allow access to login page and static resources without authentication
        if (path.equals("/login") || path.equals("/login.jsp") ||
            path.startsWith("/css/") || path.startsWith("/js/") || path.startsWith("/images/") ||
            path.equals("/") || path.isEmpty()) {
            chain.doFilter(request, response);
            return;
        }

        // Check for valid session
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("admin") != null) {
            // Authenticated - proceed
            chain.doFilter(request, response);
        } else {
            // Not authenticated - redirect to login
            response.sendRedirect(contextPath + "/login");
        }
    }

    @Override
    public void destroy() {
        // No cleanup needed
    }
}

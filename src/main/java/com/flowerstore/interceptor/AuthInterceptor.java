package com.flowerstore.interceptor;

import com.flowerstore.entity.User;
import com.flowerstore.entity.enums.Role;
import com.flowerstore.utils.SessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        User user = (session != null) ? SessionUtils.getCurrentUser(session) : null;
        String uri = request.getRequestURI();
        String contextPath = request.getContextPath();
        String path = (contextPath != null && !contextPath.isEmpty()) ? uri.substring(contextPath.length()) : uri;

        if (user == null) {
            request.getSession(true).setAttribute("redirectUrl", uri);
            response.sendRedirect(contextPath + "/login?message=unauthenticated");
            return false;
        }

        if (path.startsWith("/admin") && user.getRole() != Role.ADMIN) {
            response.sendRedirect(contextPath + "/error/403");
            return false;
        }

        return true;
    }
}

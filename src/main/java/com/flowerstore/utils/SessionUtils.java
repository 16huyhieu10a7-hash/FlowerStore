package com.flowerstore.utils;

import com.flowerstore.entity.User;
import com.flowerstore.entity.enums.Role;
import jakarta.servlet.http.HttpSession;

public class SessionUtils {

    public static final String CURRENT_USER_KEY = "currentUser";

    public static void setCurrentUser(HttpSession session, User user) {
        if (session != null) {
            session.setAttribute(CURRENT_USER_KEY, user);
        }
    }

    public static User getCurrentUser(HttpSession session) {
        if (session == null) {
            return null;
        }
        Object user = session.getAttribute(CURRENT_USER_KEY);
        return (user instanceof User) ? (User) user : null;
    }

    public static void removeCurrentUser(HttpSession session) {
        if (session != null) {
            session.removeAttribute(CURRENT_USER_KEY);
        }
    }

    public static boolean isLoggedIn(HttpSession session) {
        return getCurrentUser(session) != null;
    }

    public static boolean isAdmin(HttpSession session) {
        User user = getCurrentUser(session);
        return user != null && Role.ADMIN.equals(user.getRole());
    }
}

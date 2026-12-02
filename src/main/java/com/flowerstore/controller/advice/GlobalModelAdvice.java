package com.flowerstore.controller.advice;

import com.flowerstore.entity.Category;
import com.flowerstore.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.flowerstore.entity.User;
import com.flowerstore.utils.SessionUtils;
import jakarta.servlet.http.HttpSession;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

@ControllerAdvice
public class GlobalModelAdvice {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private com.flowerstore.service.CartService cartService;

    @Autowired
    private com.flowerstore.repository.OrderRepository orderRepository;

    @ModelAttribute("globalCategories")
    public List<Category> getGlobalCategories() {
        return categoryService.findAll();
    }

    @ModelAttribute("currentUser")
    public User getCurrentUser(HttpSession session) {
        return SessionUtils.getCurrentUser(session);
    }

    @ModelAttribute("cartCount")
    public int getCartCount() {
        return cartService.getCount();
    }

    @ModelAttribute("currentUri")
    public String getCurrentUri(jakarta.servlet.http.HttpServletRequest request) {
        return request.getRequestURI();
    }

    @ModelAttribute("pendingOrdersCount")
    public long getPendingOrdersCount() {
        return orderRepository.countByOrderStatus(com.flowerstore.entity.enums.OrderStatus.PLACED);
    }
}

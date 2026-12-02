package com.flowerstore.service;

import com.flowerstore.entity.Order;
import com.flowerstore.entity.User;
import com.flowerstore.entity.enums.OrderStatus;
import com.flowerstore.model.CartItem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface OrderService {
    Order createOrder(Order order, Collection<CartItem> items, User user);
    Optional<Order> findByOrderCode(String orderCode);
    Optional<Order> findById(Long id);
    List<Order> findByUserId(Long userId);
    Page<Order> findAll(Pageable pageable);
    Page<Order> findByStatus(OrderStatus status, Pageable pageable);
    Order updateStatus(Long orderId, OrderStatus status);
}

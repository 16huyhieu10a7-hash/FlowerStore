package com.flowerstore.service.impl;

import com.flowerstore.entity.Order;
import com.flowerstore.entity.OrderDetail;
import com.flowerstore.entity.User;
import com.flowerstore.entity.enums.OrderStatus;
import com.flowerstore.model.CartItem;
import com.flowerstore.repository.OrderRepository;
import com.flowerstore.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Override
    @Transactional
    public Order createOrder(Order order, Collection<CartItem> items, User user) {
        if (order.getOrderCode() == null || order.getOrderCode().isBlank()) {
            order.setOrderCode("HD-" + System.currentTimeMillis());
        }
        order.setUser(user);
        order.setOrderedAt(LocalDateTime.now());
        if (order.getOrderStatus() == null) {
            order.setOrderStatus(OrderStatus.PLACED);
        }

        BigDecimal total = BigDecimal.ZERO;
        if (items != null) {
            for (CartItem item : items) {
                OrderDetail detail = new OrderDetail();
                detail.setOrder(order);
                detail.setProduct(item.getProduct());
                detail.setPrice(item.getProduct().getPrice());
                detail.setQuantity(item.getQuantity());
                detail.setCardMessage(item.getCardMessage());
                order.getOrderDetails().add(detail);
                total = total.add(item.getAmount());
            }
        }
        order.setTotalAmount(total);

        return orderRepository.save(order);
    }

    @Override
    public Optional<Order> findByOrderCode(String orderCode) {
        if (orderCode == null || orderCode.isBlank()) {
            return Optional.empty();
        }
        return orderRepository.findByOrderCode(orderCode.trim());
    }

    @Override
    public Optional<Order> findById(Long id) {
        if (id == null) return Optional.empty();
        return orderRepository.findById(id);
    }

    @Override
    public List<Order> findByUserId(Long userId) {
        if (userId == null) return Collections.emptyList();
        return orderRepository.findByUserIdOrderByOrderedAtDesc(userId);
    }

    @Override
    public Page<Order> findAll(Pageable pageable) {
        return orderRepository.findAll(pageable);
    }

    @Override
    public Page<Order> findByStatus(OrderStatus status, Pageable pageable) {
        if (status == null) {
            return orderRepository.findAll(pageable);
        }
        return orderRepository.findByOrderStatus(status, pageable);
    }

    @Override
    @Transactional
    public Order updateStatus(Long orderId, OrderStatus status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Đơn hàng không tồn tại: " + orderId));
        order.setOrderStatus(status);
        if (status == OrderStatus.CONFIRMED && order.getConfirmedAt() == null) {
            order.setConfirmedAt(LocalDateTime.now());
        } else if (status == OrderStatus.COMPLETED && order.getDeliveredAt() == null) {
            order.setDeliveredAt(LocalDateTime.now());
            if (order.getUser() != null) {
                User user = order.getUser();
                BigDecimal currentSpent = user.getTotalSpent() != null ? user.getTotalSpent() : BigDecimal.ZERO;
                user.setTotalSpent(currentSpent.add(order.getTotalAmount() != null ? order.getTotalAmount() : BigDecimal.ZERO));
            }
        } else if (status == OrderStatus.CANCELLED && order.getCancelledAt() == null) {
            order.setCancelledAt(LocalDateTime.now());
        }
        return orderRepository.save(order);
    }
}

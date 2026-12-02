package com.flowerstore.repository;

import com.flowerstore.entity.Order;
import com.flowerstore.entity.enums.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findByOrderCode(String orderCode);

    @Query("SELECT DISTINCT o FROM Order o LEFT JOIN FETCH o.orderDetails d LEFT JOIN FETCH d.product WHERE o.user.id = :userId ORDER BY o.orderedAt DESC")
    List<Order> findByUserIdOrderByOrderedAtDesc(@Param("userId") Long userId);

    Page<Order> findByOrderStatus(OrderStatus orderStatus, Pageable pageable);

    @Query("SELECT o FROM Order o WHERE " +
           "(:status IS NULL OR o.orderStatus = :status) AND " +
           "(:keyword IS NULL OR :keyword = '' OR " +
           " LOWER(o.orderCode) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           " LOWER(o.recipientName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           " o.recipientPhone LIKE CONCAT('%', :keyword, '%')) " +
           "ORDER BY o.orderedAt DESC")
    Page<Order> searchOrders(@Param("status") OrderStatus status,
                             @Param("keyword") String keyword,
                             Pageable pageable);

    long countByOrderStatus(OrderStatus status);

    @Query("SELECT COALESCE(SUM(o.totalAmount), 0) FROM Order o WHERE o.orderStatus = :status")
    BigDecimal sumTotalAmountByStatus(@Param("status") OrderStatus status);

    @Query("SELECT COALESCE(SUM(o.totalAmount), 0) FROM Order o WHERE o.orderStatus = :status AND o.orderedAt >= :since")
    BigDecimal sumTotalAmountByStatusAndOrderedAtAfter(@Param("status") OrderStatus status, @Param("since") LocalDateTime since);

    List<Order> findTop5ByOrderByOrderedAtDesc();
}

package com.flowerstore.controller.admin;

import com.flowerstore.entity.Order;
import com.flowerstore.entity.User;
import com.flowerstore.entity.enums.OrderStatus;
import com.flowerstore.entity.enums.Role;
import com.flowerstore.repository.OrderRepository;
import com.flowerstore.repository.ProductRepository;
import com.flowerstore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminDashboardController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping({"", "/", "/dashboard"})
    public String dashboard(Model model) {
        LocalDateTime startOfDay = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);

        BigDecimal todayRevenue = orderRepository.sumTotalAmountByStatusAndOrderedAtAfter(OrderStatus.COMPLETED, startOfDay);
        BigDecimal totalCompletedRevenue = orderRepository.sumTotalAmountByStatus(OrderStatus.COMPLETED);

        long totalOrders = orderRepository.count();
        long pendingOrdersCount = orderRepository.countByOrderStatus(OrderStatus.PLACED);
        long activeProductsCount = productRepository.countByActiveTrue();
        long totalCustomersCount = userRepository.countByRole(Role.USER);

        List<Order> recentOrders = orderRepository.findTop5ByOrderByOrderedAtDesc();

        model.addAttribute("todayRevenue", todayRevenue != null ? todayRevenue : BigDecimal.ZERO);
        model.addAttribute("totalRevenue", totalCompletedRevenue != null ? totalCompletedRevenue : BigDecimal.ZERO);
        model.addAttribute("totalOrders", totalOrders);
        model.addAttribute("pendingOrdersCount", pendingOrdersCount);
        model.addAttribute("activeProductsCount", activeProductsCount);
        model.addAttribute("totalCustomersCount", totalCustomersCount);
        model.addAttribute("recentOrders", recentOrders);
        model.addAttribute("pageTitle", "Tổng Quan Hệ Thống");

        return "admin/dashboard";
    }

    @GetMapping("/revenue")
    public String revenue(Model model) {
        BigDecimal totalCompletedRevenue = orderRepository.sumTotalAmountByStatus(OrderStatus.COMPLETED);
        long completedOrdersCount = orderRepository.countByOrderStatus(OrderStatus.COMPLETED);
        long totalOrdersCount = orderRepository.count();

        BigDecimal avgOrderValue = BigDecimal.ZERO;
        if (completedOrdersCount > 0 && totalCompletedRevenue != null) {
            avgOrderValue = totalCompletedRevenue.divide(BigDecimal.valueOf(completedOrdersCount), 0, RoundingMode.HALF_UP);
        }

        long placedCount = orderRepository.countByOrderStatus(OrderStatus.PLACED);
        long cancelledCount = orderRepository.countByOrderStatus(OrderStatus.CANCELLED);

        model.addAttribute("totalCompletedRevenue", totalCompletedRevenue != null ? totalCompletedRevenue : BigDecimal.ZERO);
        model.addAttribute("completedOrdersCount", completedOrdersCount);
        model.addAttribute("totalOrdersCount", totalOrdersCount);
        model.addAttribute("avgOrderValue", avgOrderValue);
        model.addAttribute("placedCount", placedCount);
        model.addAttribute("cancelledCount", cancelledCount);
        model.addAttribute("pageTitle", "Báo Cáo Doanh Thu");

        return "admin/revenue";
    }

    @GetMapping("/vip-customers")
    public String vipCustomers(Model model) {
        List<User> topVipUsers = userRepository.findTop10ByRoleOrderByTotalSpentDesc(Role.USER);

        long platinumCount = topVipUsers.stream()
                .filter(u -> u.getTotalSpent() != null && u.getTotalSpent().compareTo(new BigDecimal("20000000")) >= 0)
                .count();

        long goldCount = topVipUsers.stream()
                .filter(u -> u.getTotalSpent() != null &&
                             u.getTotalSpent().compareTo(new BigDecimal("10000000")) >= 0 &&
                             u.getTotalSpent().compareTo(new BigDecimal("20000000")) < 0)
                .count();

        long silverCount = topVipUsers.stream()
                .filter(u -> u.getTotalSpent() != null &&
                             u.getTotalSpent().compareTo(new BigDecimal("5000000")) >= 0 &&
                             u.getTotalSpent().compareTo(new BigDecimal("10000000")) < 0)
                .count();

        model.addAttribute("vipUsers", topVipUsers);
        model.addAttribute("platinumCount", platinumCount);
        model.addAttribute("goldCount", goldCount);
        model.addAttribute("silverCount", silverCount);
        model.addAttribute("pageTitle", "Khách Hàng Thân Thiết (VIP)");

        return "admin/vip-customers";
    }
}

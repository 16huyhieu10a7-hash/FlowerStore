package com.flowerstore.controller.admin;

import com.flowerstore.entity.Order;
import com.flowerstore.entity.enums.OrderStatus;
import com.flowerstore.repository.OrderRepository;
import com.flowerstore.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/orders")
public class AdminOrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String list(@RequestParam(value = "page", defaultValue = "0") int page,
                       @RequestParam(value = "status", required = false) String statusStr,
                       @RequestParam(value = "q", required = false) String keyword,
                       Model model) {
        OrderStatus status = null;
        if (statusStr != null && !statusStr.isBlank() && !"ALL".equalsIgnoreCase(statusStr)) {
            try {
                status = OrderStatus.valueOf(statusStr.toUpperCase());
            } catch (IllegalArgumentException ignored) {}
        }

        Page<Order> ordersPage = orderRepository.searchOrders(
                status,
                keyword != null ? keyword.trim() : null,
                PageRequest.of(page, 10)
        );

        long totalOrders = orderRepository.count();
        long pendingCount = orderRepository.countByOrderStatus(OrderStatus.PLACED);
        long confirmedCount = orderRepository.countByOrderStatus(OrderStatus.CONFIRMED);
        long deliveringCount = orderRepository.countByOrderStatus(OrderStatus.DELIVERING);
        long completedCount = orderRepository.countByOrderStatus(OrderStatus.COMPLETED);
        long cancelledCount = orderRepository.countByOrderStatus(OrderStatus.CANCELLED);

        model.addAttribute("ordersPage", ordersPage);
        model.addAttribute("currentStatus", statusStr != null ? statusStr.toUpperCase() : "ALL");
        model.addAttribute("keyword", keyword != null ? keyword : "");
        model.addAttribute("totalOrders", totalOrders);
        model.addAttribute("pendingCount", pendingCount);
        model.addAttribute("confirmedCount", confirmedCount);
        model.addAttribute("deliveringCount", deliveringCount);
        model.addAttribute("completedCount", completedCount);
        model.addAttribute("cancelledCount", cancelledCount);
        model.addAttribute("orderStatuses", OrderStatus.values());
        model.addAttribute("pageTitle", "Quản Lý Đơn Hàng");

        return "admin/order-list";
    }

    @PostMapping("/update-status")
    public String updateStatus(@RequestParam("orderId") Long orderId,
                               @RequestParam("status") OrderStatus status,
                               @RequestParam(value = "page", defaultValue = "0") int page,
                               @RequestParam(value = "currentStatus", required = false) String currentStatus,
                               RedirectAttributes ra) {
        try {
            orderService.updateStatus(orderId, status);
            ra.addFlashAttribute("message", "Cập nhật trạng thái đơn hàng #" + orderId + " sang [" + status.getDisplayName() + "] thành công!");
            ra.addFlashAttribute("messageType", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("message", "Lỗi: " + e.getMessage());
            ra.addFlashAttribute("messageType", "danger");
        }

        String redirect = "redirect:/admin/orders?page=" + page;
        if (currentStatus != null && !currentStatus.isBlank()) {
            redirect += "&status=" + currentStatus;
        }
        return redirect;
    }
}

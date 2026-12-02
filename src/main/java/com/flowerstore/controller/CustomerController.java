package com.flowerstore.controller;

import com.flowerstore.entity.Order;
import com.flowerstore.entity.User;
import com.flowerstore.entity.enums.OrderStatus;
import com.flowerstore.service.OrderService;
import com.flowerstore.service.UserService;
import com.flowerstore.utils.SessionUtils;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.stream.Collectors;

@Controller
public class CustomerController {

    @Autowired
    private UserService userService;

    @Autowired
    private OrderService orderService;

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {
        User sessionUser = SessionUtils.getCurrentUser(session);
        if (sessionUser == null) {
            return "redirect:/login";
        }

        User user = userService.findById(sessionUser.getId()).orElse(sessionUser);
        SessionUtils.setCurrentUser(session, user);

        int orderCount = orderService.findByUserId(user.getId()).size();

        model.addAttribute("user", user);
        model.addAttribute("orderCount", orderCount);
        return "client/profile";
    }

    @PostMapping("/profile")
    public String updateProfile(@RequestParam("fullName") String fullName,
                                @RequestParam(value = "phone", required = false) String phone,
                                @RequestParam(value = "address", required = false) String address,
                                HttpSession session,
                                RedirectAttributes ra) {
        User sessionUser = SessionUtils.getCurrentUser(session);
        if (sessionUser == null) {
            return "redirect:/login";
        }

        if (fullName == null || fullName.trim().isEmpty()) {
            ra.addFlashAttribute("error", "Họ và tên không được để trống!");
            return "redirect:/profile";
        }

        if (phone != null && !phone.isBlank() && !phone.trim().matches("^0[0-9]{9,10}$")) {
            ra.addFlashAttribute("error", "Số điện thoại không hợp lệ (gồm 10-11 chữ số, bắt đầu bằng số 0)!");
            return "redirect:/profile";
        }

        User user = userService.findById(sessionUser.getId()).orElse(sessionUser);
        user.setFullName(fullName.trim());
        user.setPhone(phone != null && !phone.isBlank() ? phone.trim() : null);
        user.setAddress(address != null ? address.trim() : "");

        userService.save(user);
        SessionUtils.setCurrentUser(session, user);

        ra.addFlashAttribute("message", "Cập nhật thông tin cá nhân thành công!");
        return "redirect:/profile";
    }

    @GetMapping("/my-orders")
    public String myOrders(@RequestParam(value = "status", required = false) String status,
                           HttpSession session,
                           Model model) {
        User sessionUser = SessionUtils.getCurrentUser(session);
        if (sessionUser == null) {
            return "redirect:/login";
        }

        User user = userService.findById(sessionUser.getId()).orElse(sessionUser);
        List<Order> allOrders = orderService.findByUserId(user.getId());

        long placedCount = allOrders.stream().filter(o -> o.getOrderStatus() == OrderStatus.PLACED).count();
        long confirmedCount = allOrders.stream().filter(o -> o.getOrderStatus() == OrderStatus.CONFIRMED).count();
        long deliveringCount = allOrders.stream().filter(o -> o.getOrderStatus() == OrderStatus.DELIVERING).count();
        long completedCount = allOrders.stream().filter(o -> o.getOrderStatus() == OrderStatus.COMPLETED).count();
        long cancelledCount = allOrders.stream().filter(o -> o.getOrderStatus() == OrderStatus.CANCELLED).count();

        List<Order> displayOrders = allOrders;
        if (status != null && !status.isBlank() && !"ALL".equalsIgnoreCase(status)) {
            displayOrders = allOrders.stream()
                    .filter(o -> o.getOrderStatus().name().equalsIgnoreCase(status.trim()))
                    .collect(Collectors.toList());
        }

        model.addAttribute("user", user);
        model.addAttribute("orders", displayOrders);
        model.addAttribute("orderCount", allOrders.size());
        model.addAttribute("allOrdersCount", allOrders.size());
        model.addAttribute("placedCount", placedCount);
        model.addAttribute("confirmedCount", confirmedCount);
        model.addAttribute("deliveringCount", deliveringCount);
        model.addAttribute("completedCount", completedCount);
        model.addAttribute("cancelledCount", cancelledCount);
        model.addAttribute("currentStatus", status != null ? status.toUpperCase() : "ALL");

        return "client/my-orders";
    }

    @GetMapping("/change-password")
    public String changePassword(HttpSession session, Model model) {
        User sessionUser = SessionUtils.getCurrentUser(session);
        if (sessionUser == null) {
            return "redirect:/login";
        }

        User user = userService.findById(sessionUser.getId()).orElse(sessionUser);
        int orderCount = orderService.findByUserId(user.getId()).size();

        model.addAttribute("user", user);
        model.addAttribute("orderCount", orderCount);
        return "client/change-password";
    }

    @PostMapping("/change-password")
    public String handleChangePassword(@RequestParam("oldPassword") String oldPassword,
                                       @RequestParam("newPassword") String newPassword,
                                       @RequestParam("confirmNewPassword") String confirmNewPassword,
                                       HttpSession session,
                                       RedirectAttributes ra) {
        User sessionUser = SessionUtils.getCurrentUser(session);
        if (sessionUser == null) {
            return "redirect:/login";
        }

        if (oldPassword == null || oldPassword.isBlank()) {
            ra.addFlashAttribute("error", "Vui lòng nhập mật khẩu hiện tại!");
            return "redirect:/change-password";
        }

        if (newPassword == null || newPassword.length() < 6) {
            ra.addFlashAttribute("error", "Mật khẩu mới tối thiểu 6 ký tự!");
            return "redirect:/change-password";
        }

        if (!newPassword.equals(confirmNewPassword)) {
            ra.addFlashAttribute("error", "Xác nhận mật khẩu mới không khớp!");
            return "redirect:/change-password";
        }

        boolean success = userService.changePassword(sessionUser.getId(), oldPassword, newPassword);
        if (!success) {
            ra.addFlashAttribute("error", "Mật khẩu hiện tại không chính xác!");
            return "redirect:/change-password";
        }

        userService.findById(sessionUser.getId()).ifPresent(u -> SessionUtils.setCurrentUser(session, u));
        ra.addFlashAttribute("message", "Đổi mật khẩu thành công!");
        return "redirect:/change-password";
    }
}

package com.flowerstore.controller;

import com.flowerstore.entity.Order;
import com.flowerstore.entity.User;
import com.flowerstore.entity.enums.PaymentMethod;
import com.flowerstore.service.CartService;
import com.flowerstore.service.OrderService;
import com.flowerstore.utils.SessionUtils;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class CheckoutController {

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderService orderService;

    @GetMapping("/checkout")
    public String checkout(HttpSession session, Model model, RedirectAttributes ra) {
        if (cartService.isEmpty()) {
            ra.addFlashAttribute("message", "Giỏ hàng của bạn đang trống. Vui lòng chọn hoa trước khi thanh toán!");
            return "redirect:/cart";
        }

        if (!model.containsAttribute("order")) {
            Order order = new Order();
            User currentUser = SessionUtils.getCurrentUser(session);
            if (currentUser != null) {
                order.setRecipientName(currentUser.getFullName());
                order.setRecipientPhone(currentUser.getPhone());
                order.setRecipientAddress(currentUser.getAddress());
            }
            order.setPaymentMethod(PaymentMethod.COD);
            model.addAttribute("order", order);
        }

        model.addAttribute("items", cartService.getItems());
        model.addAttribute("total", cartService.getTotal());
        model.addAttribute("count", cartService.getCount());
        return "client/checkout";
    }

    @PostMapping("/checkout")
    public String processCheckout(@ModelAttribute("order") Order order,
                                  BindingResult result,
                                  HttpSession session,
                                  Model model,
                                  RedirectAttributes ra) {
        if (cartService.isEmpty()) {
            ra.addFlashAttribute("message", "Giỏ hàng của bạn đang trống!");
            return "redirect:/cart";
        }

        if (order.getRecipientName() == null || order.getRecipientName().isBlank()) {
            result.rejectValue("recipientName", "required", "Họ và tên người nhận không được để trống");
        }
        if (order.getRecipientPhone() == null || !order.getRecipientPhone().matches("^0[0-9]{9,10}$")) {
            result.rejectValue("recipientPhone", "invalid", "Số điện thoại không hợp lệ (10-11 chữ số, bắt đầu bằng 0)");
        }
        if (order.getRecipientAddress() == null || order.getRecipientAddress().isBlank()) {
            result.rejectValue("recipientAddress", "required", "Địa chỉ nhận hoa không được để trống");
        }
        if (order.getPaymentMethod() == null) {
            order.setPaymentMethod(PaymentMethod.COD);
        }

        if (result.hasErrors()) {
            model.addAttribute("items", cartService.getItems());
            model.addAttribute("total", cartService.getTotal());
            model.addAttribute("count", cartService.getCount());
            return "client/checkout";
        }

        User currentUser = SessionUtils.getCurrentUser(session);
        Order savedOrder = orderService.createOrder(order, cartService.getItems(), currentUser);

        // Làm rỗng giỏ hàng sau khi đặt thành công
        cartService.clear();

        return "redirect:/order-success?code=" + savedOrder.getOrderCode();
    }

    @GetMapping("/order-success")
    public String orderSuccess(@RequestParam(value = "code", required = false) String code, Model model) {
        if (code == null || code.isBlank()) {
            return "redirect:/";
        }

        Optional<Order> opt = orderService.findByOrderCode(code.trim());
        if (opt.isEmpty()) {
            return "redirect:/";
        }

        Order order = opt.get();
        model.addAttribute("order", order);
        model.addAttribute("orderDetails", order.getOrderDetails());
        return "client/order-success";
    }
}

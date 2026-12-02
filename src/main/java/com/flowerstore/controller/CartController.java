package com.flowerstore.controller;

import com.flowerstore.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping
    public String viewCart(Model model) {
        model.addAttribute("items", cartService.getItems());
        model.addAttribute("total", cartService.getTotal());
        model.addAttribute("count", cartService.getCount());
        return "client/cart";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam("productId") Long productId,
                            @RequestParam(value = "quantity", defaultValue = "1") int quantity,
                            @RequestParam(value = "cardMessage", required = false) String cardMessage,
                            @RequestParam(value = "buyNow", defaultValue = "false") boolean buyNow,
                            RedirectAttributes ra) {
        cartService.add(productId, quantity, cardMessage);
        if (buyNow) {
            return "redirect:/checkout";
        }
        ra.addFlashAttribute("message", "Đã thêm mẫu hoa vào giỏ hàng thành công!");
        return "redirect:/cart";
    }

    @PostMapping("/update")
    public String updateCart(@RequestParam("productId") Long productId,
                             @RequestParam("quantity") int quantity) {
        cartService.update(productId, quantity);
        return "redirect:/cart";
    }

    @GetMapping("/remove/{productId}")
    public String removeFromCart(@PathVariable("productId") Long productId,
                                 RedirectAttributes ra) {
        cartService.remove(productId);
        ra.addFlashAttribute("message", "Đã xóa sản phẩm khỏi giỏ hàng.");
        return "redirect:/cart";
    }

    @GetMapping("/clear")
    public String clearCart(RedirectAttributes ra) {
        cartService.clear();
        ra.addFlashAttribute("message", "Đã làm trống giỏ hàng.");
        return "redirect:/cart";
    }
}

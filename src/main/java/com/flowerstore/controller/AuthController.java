package com.flowerstore.controller;

import com.flowerstore.entity.User;
import com.flowerstore.entity.enums.Role;
import com.flowerstore.service.UserService;
import com.flowerstore.utils.CookieUtils;
import com.flowerstore.utils.SessionUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String login(HttpServletRequest request,
                        HttpSession session,
                        @RequestParam(value = "message", required = false) String messageParam,
                        Model model) {
        if (SessionUtils.isLoggedIn(session)) {
            User current = SessionUtils.getCurrentUser(session);
            return (current != null && current.getRole() == Role.ADMIN) ? "redirect:/admin/dashboard" : "redirect:/";
        }
        if ("unauthenticated".equals(messageParam) && !model.containsAttribute("error")) {
            model.addAttribute("error", "Vui lòng đăng nhập để tiếp tục truy cập.");
        }
        String rememberedEmail = CookieUtils.getCookieValue(request, CookieUtils.REMEMBER_ME_COOKIE);
        if (rememberedEmail != null && !model.containsAttribute("email")) {
            model.addAttribute("email", rememberedEmail);
            model.addAttribute("rememberMe", true);
        }
        return "client/login";
    }

    @PostMapping("/login")
    public String handleLogin(@RequestParam("email") String email,
                              @RequestParam("password") String password,
                              @RequestParam(value = "rememberMe", defaultValue = "false") boolean rememberMe,
                              HttpSession session,
                              HttpServletResponse response,
                              Model model) {
        Optional<User> opt = userService.login(email, password);
        if (opt.isEmpty()) {
            model.addAttribute("error", "Email hoặc mật khẩu không chính xác!");
            model.addAttribute("email", email);
            model.addAttribute("rememberMe", rememberMe);
            return "client/login";
        }

        User user = opt.get();
        SessionUtils.setCurrentUser(session, user);

        if (rememberMe) {
            CookieUtils.addCookie(response, CookieUtils.REMEMBER_ME_COOKIE, user.getEmail(), 7 * 24 * 3600);
        } else {
            CookieUtils.deleteCookie(response, CookieUtils.REMEMBER_ME_COOKIE);
        }

        String redirectUrl = (String) session.getAttribute("redirectUrl");
        if (redirectUrl != null && !redirectUrl.isBlank()) {
            session.removeAttribute("redirectUrl");
            if (user.getRole() == Role.ADMIN || !redirectUrl.contains("/admin")) {
                return "redirect:" + redirectUrl;
            }
        }

        return (user.getRole() == Role.ADMIN) ? "redirect:/admin/dashboard" : "redirect:/";
    }

    @GetMapping("/register")
    public String register(HttpSession session, Model model) {
        if (SessionUtils.isLoggedIn(session)) {
            return "redirect:/";
        }
        if (!model.containsAttribute("user")) {
            model.addAttribute("user", new User());
        }
        return "client/register";
    }

    @PostMapping("/register")
    public String handleRegister(@Valid @ModelAttribute("user") User user,
                                 BindingResult result,
                                 @RequestParam(value = "confirmPassword", required = false) String confirmPassword,
                                 Model model,
                                 RedirectAttributes ra) {
        if (user.getEmail() != null && !user.getEmail().isBlank() && userService.existsByEmail(user.getEmail())) {
            result.rejectValue("email", "duplicate", "Email này đã được đăng ký tài khoản");
        }

        if (user.getPassword() != null && (confirmPassword == null || !user.getPassword().equals(confirmPassword))) {
            result.rejectValue("password", "mismatch", "Xác nhận mật khẩu không khớp");
        }

        if (result.hasErrors()) {
            return "client/register";
        }

        userService.register(user);
        ra.addFlashAttribute("message", "Đăng ký tài khoản thành công! Vui lòng đăng nhập.");
        ra.addFlashAttribute("messageType", "success");
        return "redirect:/login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session, RedirectAttributes ra) {
        SessionUtils.removeCurrentUser(session);
        session.invalidate();
        ra.addFlashAttribute("message", "Bạn đã đăng xuất tài khoản thành công.");
        ra.addFlashAttribute("messageType", "success");
        return "redirect:/login";
    }

    @GetMapping("/forgot-password")
    public String forgotPassword(Model model) {
        return "client/forgot-password";
    }
}

package com.flowerstore.controller.admin;

import com.flowerstore.entity.User;
import com.flowerstore.entity.enums.Role;
import com.flowerstore.repository.UserRepository;
import com.flowerstore.service.UserService;
import com.flowerstore.utils.SessionUtils;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.Optional;

@Controller
@RequestMapping("/admin/accounts")
public class AdminAccountController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserService userService;

    @GetMapping
    public String list(@RequestParam(value = "page", defaultValue = "0") int page,
                       @RequestParam(value = "q", required = false) String keyword,
                       @RequestParam(value = "role", required = false) String roleStr,
                       @RequestParam(value = "active", required = false) Boolean active,
                       Model model) {
        Role role = null;
        if (roleStr != null && !roleStr.isBlank()) {
            try {
                role = Role.valueOf(roleStr.toUpperCase());
            } catch (IllegalArgumentException ignored) {}
        }

        Page<User> accountPage = userRepository.searchUsers(
                keyword != null ? keyword.trim() : null,
                role,
                active,
                PageRequest.of(page, 10)
        );

        model.addAttribute("accountPage", accountPage);
        model.addAttribute("keyword", keyword != null ? keyword : "");
        model.addAttribute("selectedRole", roleStr != null ? roleStr.toUpperCase() : "");
        model.addAttribute("selectedActive", active);
        model.addAttribute("roles", Role.values());
        model.addAttribute("totalAccounts", userRepository.count());
        model.addAttribute("pageTitle", "Quản Lý Tài Khoản");

        return "admin/account-list";
    }

    @GetMapping("/form")
    public String form(@RequestParam(value = "id", required = false) Long id, Model model, RedirectAttributes ra) {
        User user;
        if (id != null) {
            Optional<User> opt = userRepository.findById(id);
            if (opt.isEmpty()) {
                ra.addFlashAttribute("message", "Tài khoản không tồn tại!");
                ra.addFlashAttribute("messageType", "danger");
                return "redirect:/admin/accounts";
            }
            user = opt.get();
        } else {
            user = new User();
            user.setActive(true);
            user.setRole(Role.USER);
        }

        model.addAttribute("user", user);
        model.addAttribute("roles", Role.values());
        model.addAttribute("pageTitle", id != null ? "Cập Nhật Tài Khoản #" + id : "Thêm Mới Tài Khoản");
        return "admin/account-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute("user") User formUser,
                       @RequestParam(value = "newPassword", required = false) String newPassword,
                       HttpSession session,
                       RedirectAttributes ra) {
        User currentAdmin = SessionUtils.getCurrentUser(session);

        if (formUser.getId() == null) {
            // Create new
            if (formUser.getEmail() == null || formUser.getEmail().isBlank()) {
                ra.addFlashAttribute("message", "Email không được để trống!");
                ra.addFlashAttribute("messageType", "danger");
                return "redirect:/admin/accounts/form";
            }
            if (userRepository.existsByEmail(formUser.getEmail().trim())) {
                ra.addFlashAttribute("message", "Email này đã được sử dụng!");
                ra.addFlashAttribute("messageType", "danger");
                return "redirect:/admin/accounts/form";
            }
            if (newPassword == null || newPassword.isBlank()) {
                ra.addFlashAttribute("message", "Vui lòng nhập mật khẩu cho tài khoản mới!");
                ra.addFlashAttribute("messageType", "danger");
                return "redirect:/admin/accounts/form";
            }

            formUser.setPassword(newPassword.trim());
            if (formUser.getTotalSpent() == null) {
                formUser.setTotalSpent(BigDecimal.ZERO);
            }
            userRepository.save(formUser);
            ra.addFlashAttribute("message", "Thêm tài khoản mới thành công!");
            ra.addFlashAttribute("messageType", "success");
        } else {
            // Update existing
            Optional<User> opt = userRepository.findById(formUser.getId());
            if (opt.isEmpty()) {
                ra.addFlashAttribute("message", "Không tìm thấy tài khoản để cập nhật!");
                ra.addFlashAttribute("messageType", "danger");
                return "redirect:/admin/accounts";
            }

            User existing = opt.get();

            // Self-edit safety check
            if (currentAdmin != null && currentAdmin.getId().equals(existing.getId())) {
                if (formUser.getRole() != Role.ADMIN || Boolean.FALSE.equals(formUser.getActive())) {
                    ra.addFlashAttribute("message", "Bạn không thể tự hạ quyền hoặc tự khóa tài khoản của chính mình!");
                    ra.addFlashAttribute("messageType", "danger");
                    return "redirect:/admin/accounts/form?id=" + existing.getId();
                }
            }

            if (userRepository.existsByEmailAndIdNot(formUser.getEmail().trim(), existing.getId())) {
                ra.addFlashAttribute("message", "Email này đã được tài khoản khác sử dụng!");
                ra.addFlashAttribute("messageType", "danger");
                return "redirect:/admin/accounts/form?id=" + existing.getId();
            }

            existing.setFullName(formUser.getFullName());
            existing.setEmail(formUser.getEmail().trim());
            existing.setPhone(formUser.getPhone());
            existing.setAddress(formUser.getAddress());
            existing.setRole(formUser.getRole());
            existing.setActive(formUser.getActive());

            if (newPassword != null && !newPassword.isBlank()) {
                existing.setPassword(newPassword.trim());
            }

            userRepository.save(existing);
            ra.addFlashAttribute("message", "Cập nhật tài khoản #" + existing.getId() + " thành công!");
            ra.addFlashAttribute("messageType", "success");
        }

        return "redirect:/admin/accounts";
    }

    @PostMapping("/toggle-status")
    public String toggleStatus(@RequestParam("id") Long id,
                               @RequestParam(value = "page", defaultValue = "0") int page,
                               HttpSession session,
                               RedirectAttributes ra) {
        User currentAdmin = SessionUtils.getCurrentUser(session);
        if (currentAdmin != null && currentAdmin.getId().equals(id)) {
            ra.addFlashAttribute("message", "Bạn không thể tự khóa tài khoản quản trị của chính mình!");
            ra.addFlashAttribute("messageType", "danger");
            return "redirect:/admin/accounts?page=" + page;
        }

        Optional<User> opt = userRepository.findById(id);
        if (opt.isPresent()) {
            User user = opt.get();
            boolean newActive = !Boolean.TRUE.equals(user.getActive());
            user.setActive(newActive);
            userRepository.save(user);
            ra.addFlashAttribute("message", "Đã " + (newActive ? "mở khóa" : "tạm khóa") + " tài khoản " + user.getEmail() + "!");
            ra.addFlashAttribute("messageType", "success");
        }

        return "redirect:/admin/accounts?page=" + page;
    }
}

package com.flowerstore.selenium;

import com.flowerstore.entity.User;
import com.flowerstore.entity.enums.Role;
import com.flowerstore.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Kiểm Thử Tự Động Chức Năng Đăng Nhập (Login Selenium Test)")
public class LoginSeleniumTest extends BaseSeleniumTest {

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    public void ensureLockedUser() {
        if (userRepository.findByEmail("locked_user@gmail.com").isEmpty()) {
            User locked = new User();
            locked.setEmail("locked_user@gmail.com");
            locked.setFullName("Tài Khoản Bị Khóa");
            locked.setPassword("123456");
            locked.setRole(Role.USER);
            locked.setActive(false);
            locked.setTotalSpent(BigDecimal.ZERO);
            userRepository.save(locked);
        }
    }

    @Test
    @DisplayName("TC_LOGIN_01: Đăng nhập thành công với tài khoản Khách hàng (Role USER)")
    void testLoginSuccessUser_TC_LOGIN_01() {
        open("/login");
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-identity")));
        WebElement passwordInput = driver.findElement(By.id("login-password"));

        emailInput.sendKeys("user@gmail.com");
        passwordInput.sendKeys("123456");
        driver.findElement(By.cssSelector("form[action*='/login'] button[type='submit']")).click();

        wait.until(ExpectedConditions.urlToBe(baseUrl() + "/"));
        assertEquals(baseUrl() + "/", driver.getCurrentUrl());
        assertTrue(driver.getPageSource().contains("Đăng Xuất") || driver.getPageSource().contains("logout"),
                "Trang chủ phải hiển thị menu người dùng đã đăng nhập.");
    }

    @Test
    @DisplayName("TC_LOGIN_02: Đăng nhập thành công với tài khoản Quản trị viên (Role ADMIN)")
    void testLoginSuccessAdmin_TC_LOGIN_02() {
        open("/login");
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-identity")));
        WebElement passwordInput = driver.findElement(By.id("login-password"));

        emailInput.sendKeys("admin@flowerstore.vn");
        passwordInput.sendKeys("123456");
        driver.findElement(By.cssSelector("form[action*='/login'] button[type='submit']")).click();

        wait.until(ExpectedConditions.urlContains("/admin"));
        assertTrue(driver.getCurrentUrl().contains("/admin/dashboard"),
                "Tài khoản Admin phải tự động chuyển hướng đến /admin/dashboard");
        assertTrue(driver.getPageSource().contains("Quản Lý") || driver.getPageSource().contains("Admin"),
                "Giao diện Admin phải được hiển thị.");
    }

    @Test
    @DisplayName("TC_LOGIN_03: Đăng nhập có tích chọn Ghi nhớ đăng nhập (Remember Me)")
    void testLoginRememberMe_TC_LOGIN_03() {
        open("/login");
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-identity")));
        WebElement passwordInput = driver.findElement(By.id("login-password"));
        WebElement rememberCheckbox = driver.findElement(By.name("rememberMe"));

        emailInput.sendKeys("user@gmail.com");
        passwordInput.sendKeys("123456");
        if (!rememberCheckbox.isSelected()) {
            rememberCheckbox.click();
        }
        driver.findElement(By.cssSelector("form[action*='/login'] button[type='submit']")).click();

        wait.until(ExpectedConditions.urlToBe(baseUrl() + "/"));

        Cookie rememberCookie = driver.manage().getCookieNamed("remember_email");
        assertNotNull(rememberCookie, "Cookie 'remember_email' phải được tạo khi tích Remember Me.");
        assertEquals("user@gmail.com", rememberCookie.getValue());
    }

    @Test
    @DisplayName("TC_LOGIN_04: Điều hướng thông minh về trang đích sau khi đăng nhập (redirectUrl)")
    void testRedirectUrlAfterLogin_TC_LOGIN_04() {
        // Truy cập thẳng /profile khi chưa login -> Bị chặn sang /login?message=unauthenticated
        open("/profile");
        wait.until(ExpectedConditions.urlContains("/login"));
        assertTrue(driver.getCurrentUrl().contains("message=unauthenticated"));
        assertTrue(driver.getPageSource().contains("Vui lòng đăng nhập để tiếp tục"),
                "Phải hiển thị thông báo yêu cầu đăng nhập.");

        // Nhập tài khoản và submit
        driver.findElement(By.id("login-identity")).sendKeys("user@gmail.com");
        driver.findElement(By.id("login-password")).sendKeys("123456");
        driver.findElement(By.cssSelector("form[action*='/login'] button[type='submit']")).click();

        // Kiểm tra tự động chuyển về /profile
        wait.until(ExpectedConditions.urlContains("/profile"));
        assertTrue(driver.getCurrentUrl().contains("/profile"),
                "Sau khi đăng nhập thành công phải chuyển về đúng trang đích /profile");
    }

    @Test
    @DisplayName("TC_LOGIN_05: Đăng nhập thất bại do Email không tồn tại trong hệ thống")
    void testLoginFailNonExistentEmail_TC_LOGIN_05() {
        open("/login");
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-identity")));
        WebElement passwordInput = driver.findElement(By.id("login-password"));

        emailInput.sendKeys("nonexistent@flowerstore.vn");
        passwordInput.sendKeys("123456");
        driver.findElement(By.cssSelector("form[action*='/login'] button[type='submit']")).click();

        WebElement errorBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(), 'Email hoặc mật khẩu không chính xác')]")));
        assertNotNull(errorBox, "Phải hiển thị thông báo lỗi 'Email hoặc mật khẩu không chính xác!'");
        assertTrue(driver.getCurrentUrl().contains("/login"), "Vẫn giữ nguyên ở trang /login");
    }

    @Test
    @DisplayName("TC_LOGIN_06: Đăng nhập thất bại do nhập sai Mật khẩu")
    void testLoginFailWrongPassword_TC_LOGIN_06() {
        open("/login");
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-identity")));
        WebElement passwordInput = driver.findElement(By.id("login-password"));

        emailInput.sendKeys("user@gmail.com");
        passwordInput.sendKeys("wrongpassword999");
        driver.findElement(By.cssSelector("form[action*='/login'] button[type='submit']")).click();

        WebElement errorBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(), 'Email hoặc mật khẩu không chính xác')]")));
        assertNotNull(errorBox, "Phải hiển thị thông báo lỗi mật khẩu không chính xác.");
    }

    @Test
    @DisplayName("TC_LOGIN_07: Đăng nhập thất bại do Mật khẩu phân biệt chữ hoa chữ thường (Case-sensitive)")
    void testLoginPasswordCaseSensitive_TC_LOGIN_07() {
        open("/login");
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-identity")));
        WebElement passwordInput = driver.findElement(By.id("login-password"));

        emailInput.sendKeys("user@gmail.com");
        passwordInput.sendKeys("123456ABC");
        driver.findElement(By.cssSelector("form[action*='/login'] button[type='submit']")).click();

        WebElement errorBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(), 'Email hoặc mật khẩu không chính xác')]")));
        assertNotNull(errorBox, "Mật khẩu sai hoa thường phải bị từ chối.");
        assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test
    @DisplayName("TC_LOGIN_08: Validation form HTML5 khi để trống Email hoặc Mật khẩu")
    void testLoginBlankValidation_TC_LOGIN_08() {
        open("/login");
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-identity")));
        WebElement submitBtn = driver.findElement(By.cssSelector("form[action*='/login'] button[type='submit']"));

        // Để trống email và mật khẩu rồi bấm submit
        submitBtn.click();

        // Kiểm tra form không submit lên server (URL vẫn là /login)
        assertTrue(driver.getCurrentUrl().contains("/login"));
        // HTML5 required validation
        assertEquals("true", emailInput.getAttribute("required"));
    }

    @Test
    @DisplayName("TC_LOGIN_09: Validation form khi nhập Email sai định dạng chuẩn")
    void testLoginInvalidEmailFormat_TC_LOGIN_09() {
        open("/login");
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-identity")));
        WebElement passwordInput = driver.findElement(By.id("login-password"));
        WebElement submitBtn = driver.findElement(By.cssSelector("form[action*='/login'] button[type='submit']"));

        emailInput.sendKeys("usergmail.com");
        passwordInput.sendKeys("123456");
        submitBtn.click();

        Boolean isValid = (Boolean) executeJs("return arguments[0].checkValidity();", emailInput);
        assertFalse(isValid, "Trình duyệt phải kích hoạt validation type='email' khi email sai định dạng.");
        assertTrue(driver.getCurrentUrl().contains("/login"), "Form không được submit lên server.");
    }

    @Test
    @DisplayName("TC_LOGIN_10: Đăng nhập thất bại với tài khoản đã bị vô hiệu hóa (is_active = false)")
    void testLoginInactiveAccount_TC_LOGIN_10() {
        open("/login");
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-identity")));
        WebElement passwordInput = driver.findElement(By.id("login-password"));

        emailInput.sendKeys("locked_user@gmail.com");
        passwordInput.sendKeys("123456");
        driver.findElement(By.cssSelector("form[action*='/login'] button[type='submit']")).click();

        WebElement errorBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(), 'Email hoặc mật khẩu không chính xác')]")));
        assertNotNull(errorBox, "Tài khoản bị khóa phải bị từ chối đăng nhập.");
        assertTrue(driver.getCurrentUrl().contains("/login"));
    }

    @Test
    @DisplayName("TC_LOGIN_11: Xử lý tự động cắt khoảng trắng thừa ở Email (Trim Email)")
    void testLoginTrimEmail_TC_LOGIN_11() {
        open("/login");
        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-identity")));
        WebElement passwordInput = driver.findElement(By.id("login-password"));

        // Nhập email có khoảng trắng đầu và cuối
        emailInput.sendKeys("  user@gmail.com  ");
        passwordInput.sendKeys("123456");
        driver.findElement(By.cssSelector("form[action*='/login'] button[type='submit']")).click();

        wait.until(ExpectedConditions.urlToBe(baseUrl() + "/"));
        assertEquals(baseUrl() + "/", driver.getCurrentUrl(), "Đăng nhập thành công dù email có khoảng trắng.");
    }

    @Test
    @DisplayName("TC_LOGIN_12: Tự động điều hướng khi người dùng đã đăng nhập truy cập lại /login")
    void testRedirectIfAlreadyLoggedIn_TC_LOGIN_12() {
        // Đăng nhập trước
        loginAsUser();

        // Cố tình gõ lại URL /login
        open("/login");
        wait.until(ExpectedConditions.urlToBe(baseUrl() + "/"));
        assertEquals(baseUrl() + "/", driver.getCurrentUrl(),
                "Người dùng đã đăng nhập khi vào /login phải tự động chuyển hướng về trang chủ.");
    }

    @Test
    @DisplayName("TC_LOGIN_13: Đăng xuất tài khoản thành công (Logout)")
    void testLogout_TC_LOGIN_13() {
        // Đăng nhập trước
        loginAsUser();

        // Thực hiện đăng xuất
        open("/logout");
        wait.until(ExpectedConditions.urlContains("/login"));

        assertTrue(driver.getCurrentUrl().contains("/login"), "Sau khi đăng xuất phải về trang /login");
        assertTrue(driver.getPageSource().contains("Bạn đã đăng xuất tài khoản thành công"),
                "Phải hiển thị thông báo flash thông báo đăng xuất thành công.");
    }
}

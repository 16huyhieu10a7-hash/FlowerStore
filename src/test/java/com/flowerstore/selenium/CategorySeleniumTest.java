package com.flowerstore.selenium;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Kiểm Thử Tự Động Quản Lý Danh Mục Hoa (Category Selenium Test)")
public class CategorySeleniumTest extends BaseSeleniumTest {

    @Test
    @DisplayName("TC_CAT_01: Thêm mới danh mục hoa tươi hợp lệ thành công")
    void testCreateCategorySuccess_TC_CAT_01() {
        loginAsAdmin();
        open("/admin/categories");

        String uniqueSlug = "hoa-huong-duong-" + System.currentTimeMillis();
        String name = "Hoa Hướng Dương Đẹp";

        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        WebElement slugInput = driver.findElement(By.name("slug"));
        WebElement submitBtn = driver.findElement(By.cssSelector("form[action*='/admin/categories'] button[type='submit']"));

        nameInput.sendKeys(name);
        slugInput.sendKeys(uniqueSlug);
        jsClick(submitBtn);

        wait.until(ExpectedConditions.urlContains("/admin/categories"));
        assertTrue(driver.getPageSource().contains("Thêm danh mục mới thành công"),
                "Phải hiển thị thông báo thêm mới danh mục thành công.");
        assertTrue(driver.getPageSource().contains(name),
                "Danh mục mới phải xuất hiện trong bảng danh sách.");
    }

    @Test
    @DisplayName("TC_CAT_02: Thêm mới danh mục ở trạng thái Ẩn tạm thời")
    void testCreateCategoryHidden_TC_CAT_02() {
        loginAsAdmin();
        open("/admin/categories");

        String uniqueSlug = "hoa-an-" + System.currentTimeMillis();
        String name = "Danh Mục Thử Nghiệm Ẩn";

        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        WebElement slugInput = driver.findElement(By.name("slug"));
        Select activeSelect = new Select(driver.findElement(By.name("active")));

        nameInput.sendKeys(name);
        slugInput.sendKeys(uniqueSlug);
        activeSelect.selectByValue("false");

        WebElement submitBtn = driver.findElement(By.cssSelector("form[action*='/admin/categories'] button[type='submit']"));
        jsClick(submitBtn);

        wait.until(ExpectedConditions.urlContains("/admin/categories"));
        assertTrue(driver.getPageSource().contains("Thêm danh mục mới thành công"));
        assertTrue(driver.getPageSource().contains("Ẩn"),
                "Danh mục được tạo với trạng thái Ẩn phải hiển thị nhãn trạng thái Ẩn.");
    }

    @Test
    @DisplayName("TC_CAT_03: Validation lỗi khi để trống Tên danh mục")
    void testCreateCategoryBlankName_TC_CAT_03() {
        loginAsAdmin();
        open("/admin/categories");

        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        WebElement slugInput = driver.findElement(By.name("slug"));

        nameInput.clear();
        slugInput.sendKeys("slug-hop-le-" + System.currentTimeMillis());
        WebElement submitBtn = driver.findElement(By.cssSelector("form[action*='/admin/categories'] button[type='submit']"));
        jsClick(submitBtn);

        assertTrue(driver.getPageSource().contains("Tên danh mục không được để trống"),
                "Phải hiển thị thông báo lỗi khi để trống tên danh mục.");
    }

    @Test
    @DisplayName("TC_CAT_04: Validation lỗi khi Tên danh mục vượt quá độ dài tối đa (100 ký tự)")
    void testCreateCategoryNameTooLong_TC_CAT_04() {
        loginAsAdmin();
        open("/admin/categories");

        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        WebElement slugInput = driver.findElement(By.name("slug"));

        String longName = "Danh Mục Có Tên Rất Dài Vượt Quá Giới Hạn Cho Phép Một Trăm Ký Tự Để Kiểm Tra Validation Của Hệ Thống FlowerStore Online";
        nameInput.sendKeys(longName);
        slugInput.sendKeys("slug-test-long-name-" + System.currentTimeMillis());
        WebElement submitBtn = driver.findElement(By.cssSelector("form[action*='/admin/categories'] button[type='submit']"));
        jsClick(submitBtn);

        assertTrue(driver.getPageSource().contains("Tên danh mục tối đa 100 ký tự"),
                "Phải hiển thị thông báo lỗi khi tên danh mục dài hơn 100 ký tự.");
    }

    @Test
    @DisplayName("TC_CAT_05: Validation lỗi khi để trống Slug")
    void testCreateCategoryBlankSlug_TC_CAT_05() {
        loginAsAdmin();
        open("/admin/categories");

        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        WebElement slugInput = driver.findElement(By.name("slug"));

        nameInput.sendKeys("Hoa Cẩm Tú Cầu");
        slugInput.clear();
        WebElement submitBtn = driver.findElement(By.cssSelector("form[action*='/admin/categories'] button[type='submit']"));
        jsClick(submitBtn);

        assertTrue(driver.getPageSource().contains("Slug không được để trống"),
                "Phải hiển thị thông báo lỗi khi để trống slug.");
    }

    @Test
    @DisplayName("TC_CAT_06: Validation lỗi khi trùng Slug với danh mục đã tồn tại")
    void testCreateCategoryDuplicateSlug_TC_CAT_06() {
        loginAsAdmin();
        open("/admin/categories");

        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        WebElement slugInput = driver.findElement(By.name("slug"));

        // Dùng slug có sẵn trong CSDL
        nameInput.sendKeys("Hoa Tươi Trùng Lặp");
        slugInput.sendKeys("bo-hoa-tuoi");
        WebElement submitBtn = driver.findElement(By.cssSelector("form[action*='/admin/categories'] button[type='submit']"));
        jsClick(submitBtn);

        assertTrue(driver.getPageSource().contains("Đường dẫn slug này đã tồn tại"),
                "Phải báo lỗi khi slug bị trùng lặp với danh mục khác.");
    }

    @Test
    @DisplayName("TC_CAT_07: Tải thông tin danh mục lên form để chỉnh sửa")
    void testEditCategoryLoadData_TC_CAT_07() {
        loginAsAdmin();
        open("/admin/categories");

        // Bấm nút icon sửa đầu tiên trong bảng
        WebElement editBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[contains(@href, '/admin/categories/edit/')]")));
        jsClick(editBtn);

        wait.until(ExpectedConditions.urlContains("/admin/categories/edit/"));
        assertTrue(driver.getCurrentUrl().contains("/admin/categories/edit/"));

        WebElement nameInput = driver.findElement(By.name("name"));
        assertFalse(nameInput.getAttribute("value").isBlank(),
                "Tên danh mục phải được nạp sẵn vào form chỉnh sửa.");

        assertTrue(driver.getPageSource().contains("Cập Nhật Danh Mục"),
                "Tiêu đề form phải chuyển sang 'Cập Nhật Danh Mục'");
    }

    @Test
    @DisplayName("TC_CAT_08: Cập nhật thông tin danh mục thành công")
    void testUpdateCategorySuccess_TC_CAT_08() {
        loginAsAdmin();
        // Mở form edit danh mục ID 1
        open("/admin/categories/edit/1");

        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        String originalName = nameInput.getAttribute("value");
        String updatedName = originalName + " Update";

        nameInput.clear();
        nameInput.sendKeys(updatedName);
        WebElement submitBtn = driver.findElement(By.cssSelector("form[action*='/admin/categories'] button[type='submit']"));
        jsClick(submitBtn);

        wait.until(ExpectedConditions.urlContains("/admin/categories"));
        assertTrue(driver.getPageSource().contains("Cập nhật danh mục thành công"),
                "Phải hiển thị thông báo cập nhật thành công.");

        // Hoàn trả lại tên ban đầu
        open("/admin/categories/edit/1");
        WebElement revertInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        revertInput.clear();
        revertInput.sendKeys(originalName);
        WebElement revertSubmitBtn = driver.findElement(By.cssSelector("form[action*='/admin/categories'] button[type='submit']"));
        jsClick(revertSubmitBtn);
    }

    @Test
    @DisplayName("TC_CAT_09: Xử lý mở form chỉnh sửa với ID danh mục không tồn tại")
    void testEditNonExistentCategory_TC_CAT_09() {
        loginAsAdmin();
        open("/admin/categories/edit/99999");

        wait.until(ExpectedConditions.urlContains("/admin/categories"));
        assertTrue(driver.getPageSource().contains("Không tìm thấy danh mục yêu cầu!"),
                "Phải hiển thị thông báo lỗi khi truy cập form edit với ID không tồn tại.");
    }

    @Test
    @DisplayName("TC_CAT_10: Cập nhật danh mục thất bại do trùng Slug với danh mục khác")
    void testUpdateCategoryDuplicateSlug_TC_CAT_10() {
        loginAsAdmin();
        // Mở form edit danh mục ID 2
        open("/admin/categories/edit/2");

        WebElement slugInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("slug")));
        slugInput.clear();
        // Dùng slug của danh mục ID 1 ("bo-hoa-tuoi")
        slugInput.sendKeys("bo-hoa-tuoi");
        WebElement submitBtn = driver.findElement(By.cssSelector("form[action*='/admin/categories'] button[type='submit']"));
        jsClick(submitBtn);

        assertTrue(driver.getPageSource().contains("Đường dẫn slug này đã tồn tại"),
                "Phải báo lỗi khi cập nhật slug trùng với danh mục khác.");
    }

    @Test
    @DisplayName("TC_CAT_11: Chặn xóa an toàn khi danh mục đang chứa sản phẩm liên kết (Safe Delete)")
    void testSafeDeleteCategoryWithProducts_TC_CAT_11() {
        loginAsAdmin();
        open("/admin/categories");

        // Tìm dòng danh mục có số sản phẩm > 0 và bấm xóa
        WebElement deleteBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//tr[td[contains(text(), 'sản phẩm') and not(contains(text(), '0 sản phẩm'))]]//a[contains(@href, '/admin/categories/delete/')]")));
        jsClick(deleteBtn);

        // Xác nhận alert confirm
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();

        wait.until(ExpectedConditions.urlContains("/admin/categories"));
        assertTrue(driver.getPageSource().contains("Không thể xóa danh mục đang có sản phẩm liên kết"),
                "Hệ thống phải chặn xóa và hiển thị cảnh báo ràng buộc toàn vẹn dữ liệu.");
    }

    @Test
    @DisplayName("TC_CAT_12: Xóa thành công danh mục rỗng (không chứa sản phẩm nào)")
    void testDeleteEmptyCategory_TC_CAT_12() {
        loginAsAdmin();
        open("/admin/categories");

        // Tạo 1 danh mục rỗng trước
        String emptySlug = "danh-muc-xoa-test-" + System.currentTimeMillis();
        String emptyName = "Danh Mục Để Xóa";

        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        nameInput.sendKeys(emptyName);
        driver.findElement(By.name("slug")).sendKeys(emptySlug);
        WebElement submitBtn = driver.findElement(By.cssSelector("form[action*='/admin/categories'] button[type='submit']"));
        jsClick(submitBtn);
        wait.until(ExpectedConditions.urlContains("/admin/categories"));

        // Tìm đúng danh mục vừa tạo và bấm xóa
        WebElement deleteBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//tr[td//strong[contains(text(), '" + emptyName + "')]]//a[contains(@href, '/admin/categories/delete/')]")));
        jsClick(deleteBtn);

        // Xác nhận alert confirm
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();

        wait.until(ExpectedConditions.urlContains("/admin/categories"));
        assertTrue(driver.getPageSource().contains("Xóa danh mục thành công"),
                "Phải hiển thị thông báo xóa danh mục rỗng thành công.");
    }

    @Test
    @DisplayName("TC_CAT_13: Xóa danh mục với ID không tồn tại")
    void testDeleteNonExistentCategory_TC_CAT_13() {
        loginAsAdmin();
        open("/admin/categories/delete/99999");

        wait.until(ExpectedConditions.urlContains("/admin/categories"));
        assertTrue(driver.getPageSource().contains("Danh mục không tồn tại!"),
                "Phải hiển thị thông báo lỗi khi yêu cầu xóa ID danh mục không tồn tại.");
    }

    @Test
    @DisplayName("TC_CAT_14: Kiểm tra phân quyền truy cập chức năng Quản lý danh mục")
    void testSecurityUnauthorizedAccess_TC_CAT_14() {
        // Chưa đăng nhập, cố tình truy cập /admin/categories
        open("/admin/categories");
        wait.until(ExpectedConditions.urlContains("/login"));
        assertTrue(driver.getCurrentUrl().contains("/login"),
                "Khách chưa đăng nhập vào khu vực admin phải bị chuyển về /login.");

        // Đăng nhập tài khoản User thông thường (ROLE_USER)
        loginAsUser();

        // Tài khoản User cố tình truy cập /admin/categories -> Chặn 403 Forbidden
        open("/admin/categories");
        wait.until(ExpectedConditions.urlMatches(".*(/error/403|/login).*"));
        assertTrue(driver.getCurrentUrl().contains("/error/403") || driver.getPageSource().contains("403"),
                "Khách hàng ROLE_USER truy cập trang quản trị admin phải bị chặn trang 403 Forbidden.");
    }
}

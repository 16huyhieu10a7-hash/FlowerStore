package com.flowerstore.selenium;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Kiểm Thử Tự Động Chức Năng Giỏ Hàng (Cart Selenium Test)")
public class CartSeleniumTest extends BaseSeleniumTest {

    @BeforeEach
    public void clearCartSession() {
        // Luôn làm trống giỏ hàng trước mỗi test để đảm bảo tính độc lập
        open("/cart/clear");
    }

    @Test
    @DisplayName("TC_CART_01: Thêm sản phẩm mới vào giỏ hàng thành công")
    void testAddToCart_TC_CART_01() {
        open("/products/1");

        WebElement addCartBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("form[action*='/cart/add'] button[type='submit']:not([name='buyNow'])")));
        jsClick(addCartBtn);

        wait.until(ExpectedConditions.urlContains("/cart"));
        assertTrue(driver.getCurrentUrl().contains("/cart"));
        assertTrue(driver.getPageSource().contains("Đã thêm mẫu hoa vào giỏ hàng thành công"));

        WebElement countEl = driver.findElement(By.xpath("//strong[contains(text(), 'mẫu hoa')]"));
        assertTrue(countEl.getText().contains("1 mẫu hoa"), "Giỏ hàng phải có 1 mẫu hoa.");
    }

    @Test
    @DisplayName("TC_CART_02: Thêm sản phẩm vào giỏ hàng kèm lời chúc thiệp mừng")
    void testAddToCartWithCardMessage_TC_CART_02() {
        open("/products/2");

        WebElement cardInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("card-text")));
        WebElement qtyInput = driver.findElement(By.id("qty-input"));

        String message = "Chúc mừng sinh nhật mẹ yêu!";
        cardInput.sendKeys(message);

        qtyInput.clear();
        qtyInput.sendKeys("2");

        WebElement addCartBtn = driver.findElement(
                By.cssSelector("form[action*='/cart/add'] button[type='submit']:not([name='buyNow'])"));
        jsClick(addCartBtn);

        wait.until(ExpectedConditions.urlContains("/cart"));
        assertTrue(driver.getPageSource().contains(message),
                "Lời chúc thiệp mừng phải được hiển thị trong giỏ hàng.");
    }

    @Test
    @DisplayName("TC_CART_03: Thêm sản phẩm đã có sẵn trong giỏ hàng (Cộng dồn số lượng)")
    void testAddSameProductAccumulateQuantity_TC_CART_03() {
        // Thêm lần 1: số lượng 1
        open("/products/1");
        WebElement addBtn1 = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("form[action*='/cart/add'] button[type='submit']:not([name='buyNow'])")));
        jsClick(addBtn1);
        wait.until(ExpectedConditions.urlContains("/cart"));

        // Thêm lần 2: số lượng 2
        open("/products/1");
        WebElement qtyInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("qty-input")));
        qtyInput.clear();
        qtyInput.sendKeys("2");

        WebElement addBtn2 = driver.findElement(
                By.cssSelector("form[action*='/cart/add'] button[type='submit']:not([name='buyNow'])"));
        jsClick(addBtn2);
        wait.until(ExpectedConditions.urlContains("/cart"));

        // Kiểm tra số lượng input trong giỏ hàng phải là 3 (1 + 2)
        WebElement cartQtyInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input.qty-input[name='quantity']")));
        assertEquals("3", cartQtyInput.getAttribute("value"),
                "Số lượng sản phẩm trùng lặp phải được cộng dồn thành 3.");
    }

    @Test
    @DisplayName("TC_CART_04: Sử dụng nút 'Mua Ngay' (buyNow = true)")
    void testBuyNow_TC_CART_04() {
        open("/products/3");

        WebElement buyNowBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("form[action*='/cart/add'] button[name='buyNow']")));
        jsClick(buyNowBtn);

        // Bấm mua ngay sẽ dẫn tới /checkout (nếu chưa login bị interceptor chuyển tiếp tới /login)
        wait.until(ExpectedConditions.urlMatches(".*(/checkout|/login).*"));
        assertTrue(driver.getCurrentUrl().contains("/checkout") || driver.getCurrentUrl().contains("/login"),
                "Mua ngay phải chuyển hướng đến trang đặt hàng /checkout hoặc yêu cầu login.");
    }

    @Test
    @DisplayName("TC_CART_05: Tăng số lượng sản phẩm bằng nút (+) trong trang giỏ hàng")
    void testIncreaseQuantity_TC_CART_05() {
        // Thêm sản phẩm vào giỏ trước
        open("/products/1");
        WebElement addBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("form[action*='/cart/add'] button[type='submit']:not([name='buyNow'])")));
        jsClick(addBtn);
        wait.until(ExpectedConditions.urlContains("/cart"));

        // Bấm nút tăng (+)
        WebElement plusBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector(".qty-selector button:last-child")));
        jsClick(plusBtn);

        // Trang reload và hiển thị số lượng 2
        wait.until(ExpectedConditions.urlContains("/cart"));
        WebElement qtyInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input.qty-input[name='quantity']")));
        assertEquals("2", qtyInput.getAttribute("value"), "Số lượng sau khi bấm '+' phải tăng lên 2.");
    }

    @Test
    @DisplayName("TC_CART_06: Giảm số lượng sản phẩm bằng nút (-) trong trang giỏ hàng")
    void testDecreaseQuantity_TC_CART_06() {
        // Thêm sản phẩm với số lượng 2
        open("/products/1");
        WebElement qtyInputInit = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("qty-input")));
        qtyInputInit.clear();
        qtyInputInit.sendKeys("2");
        WebElement addBtn = driver.findElement(
                By.cssSelector("form[action*='/cart/add'] button[type='submit']:not([name='buyNow'])"));
        jsClick(addBtn);
        wait.until(ExpectedConditions.urlContains("/cart"));

        // Bấm nút giảm (-)
        WebElement minusBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector(".qty-selector button:first-child")));
        jsClick(minusBtn);

        // Trang reload và hiển thị số lượng 1
        wait.until(ExpectedConditions.urlContains("/cart"));
        WebElement qtyInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input.qty-input[name='quantity']")));
        assertEquals("1", qtyInput.getAttribute("value"), "Số lượng sau khi bấm '-' phải giảm về 1.");
    }

    @Test
    @DisplayName("TC_CART_07: Chặn giảm số lượng khi đang ở mức tối thiểu (Số lượng = 1)")
    void testMinQuantityConstraint_TC_CART_07() {
        // Thêm 1 sản phẩm
        open("/products/1");
        WebElement addBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("form[action*='/cart/add'] button[type='submit']:not([name='buyNow'])")));
        jsClick(addBtn);
        wait.until(ExpectedConditions.urlContains("/cart"));

        // Đang là 1, bấm nút '-'
        WebElement minusBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector(".qty-selector button:first-child")));
        jsClick(minusBtn);

        // Kiểm tra số lượng vẫn là 1 (JS chặn không gửi form giảm về 0)
        WebElement qtyInput = driver.findElement(By.cssSelector("input.qty-input[name='quantity']"));
        assertEquals("1", qtyInput.getAttribute("value"), "Số lượng tối thiểu phải giữ nguyên là 1.");
    }

    @Test
    @DisplayName("TC_CART_08: Cập nhật số lượng về 0 hoặc số âm qua HTTP POST trực tiếp")
    void testUpdateCartZeroOrNegativeQuantity_TC_CART_08() {
        // Thêm 1 sản phẩm trước
        open("/products/1");
        WebElement addBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("form[action*='/cart/add'] button[type='submit']:not([name='buyNow'])")));
        jsClick(addBtn);
        wait.until(ExpectedConditions.urlContains("/cart"));

        // Gửi POST /cart/update với quantity = 0
        executeJs(
                "var form = document.createElement('form');" +
                "form.method = 'POST';" +
                "form.action = '" + baseUrl() + "/cart/update';" +
                "var p = document.createElement('input'); p.name = 'productId'; p.value = '1'; form.appendChild(p);" +
                "var q = document.createElement('input'); q.name = 'quantity'; q.value = '0'; form.appendChild(q);" +
                "document.body.appendChild(form);" +
                "form.submit();"
        );

        wait.until(ExpectedConditions.urlContains("/cart"));
        assertTrue(driver.getPageSource().contains("Giỏ hàng của bạn đang trống"),
                "Cập nhật số lượng về 0 phải tự động xóa sản phẩm khỏi giỏ hàng.");
    }

    @Test
    @DisplayName("TC_CART_09: Xóa một sản phẩm cụ thể khỏi giỏ hàng")
    void testRemoveItem_TC_CART_09() {
        // Thêm sản phẩm
        open("/products/1");
        WebElement addBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("form[action*='/cart/add'] button[type='submit']:not([name='buyNow'])")));
        jsClick(addBtn);
        wait.until(ExpectedConditions.urlContains("/cart"));

        // Bấm nút xóa (icon thùng rác)
        WebElement removeBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.className("btn-remove-item")));
        jsClick(removeBtn);

        // Xác nhận alert popup
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();

        // Kiểm tra sau khi xóa
        wait.until(ExpectedConditions.urlContains("/cart"));
        assertTrue(driver.getPageSource().contains("Đã xóa sản phẩm khỏi giỏ hàng") ||
                driver.getPageSource().contains("Giỏ hàng của bạn đang trống"));
    }

    @Test
    @DisplayName("TC_CART_10: Hủy xóa sản phẩm khi bấm 'Cancel' trên hộp thoại xác nhận")
    void testCancelRemoveItem_TC_CART_10() {
        // Thêm sản phẩm
        open("/products/1");
        WebElement addBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("form[action*='/cart/add'] button[type='submit']:not([name='buyNow'])")));
        jsClick(addBtn);
        wait.until(ExpectedConditions.urlContains("/cart"));

        // Bấm nút xóa (icon thùng rác)
        WebElement removeBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.className("btn-remove-item")));
        jsClick(removeBtn);

        // Bấm Cancel (dismiss) alert popup
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.dismiss();

        // Kiểm tra sản phẩm vẫn còn nguyên trong giỏ hàng
        assertTrue(driver.getCurrentUrl().contains("/cart"));
        assertTrue(driver.getPageSource().contains("mẫu hoa"), "Sản phẩm vẫn phải còn trong giỏ hàng khi bấm Cancel.");
    }

    @Test
    @DisplayName("TC_CART_11: Xóa toàn bộ giỏ hàng (Clear Cart)")
    void testClearCart_TC_CART_11() {
        // Thêm 1 sản phẩm
        open("/products/1");
        WebElement addBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("form[action*='/cart/add'] button[type='submit']:not([name='buyNow'])")));
        jsClick(addBtn);
        wait.until(ExpectedConditions.urlContains("/cart"));

        // Bấm nút 'Xóa Toàn Bộ Giỏ'
        WebElement clearBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("a[href*='/cart/clear']")));
        jsClick(clearBtn);

        // Xác nhận alert popup
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();

        // Kiểm tra chuyển sang trạng thái trống
        wait.until(ExpectedConditions.urlContains("/cart"));
        assertTrue(driver.getPageSource().contains("Đã làm trống giỏ hàng") ||
                driver.getPageSource().contains("Giỏ hàng của bạn đang trống"));
    }

    @Test
    @DisplayName("TC_CART_12: Hiển thị giao diện giỏ hàng khi chưa có sản phẩm (Empty State)")
    void testEmptyCartState_TC_CART_12() {
        open("/cart");

        WebElement emptyHeading = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(), 'Giỏ hàng của bạn đang trống')]")));
        assertNotNull(emptyHeading, "Phải hiển thị tiêu đề thông báo giỏ hàng trống.");

        WebElement exploreBtn = driver.findElement(
                By.cssSelector("a[href*='/products']"));
        assertNotNull(exploreBtn, "Phải hiển thị nút kêu gọi khám phá mẫu hoa.");
    }

    @Test
    @DisplayName("TC_CART_13: Thêm sản phẩm với ID không tồn tại trong hệ thống")
    void testAddNonExistentProduct_TC_CART_13() {
        // Gửi POST /cart/add với productId = 999999
        executeJs(
                "var form = document.createElement('form');" +
                "form.method = 'POST';" +
                "form.action = '" + baseUrl() + "/cart/add';" +
                "var p = document.createElement('input'); p.name = 'productId'; p.value = '999999'; form.appendChild(p);" +
                "var q = document.createElement('input'); q.name = 'quantity'; q.value = '1'; form.appendChild(q);" +
                "document.body.appendChild(form);" +
                "form.submit();"
        );

        wait.until(ExpectedConditions.urlContains("/cart"));
        assertTrue(driver.getPageSource().contains("Giỏ hàng của bạn đang trống"),
                "Thêm sản phẩm ID không tồn tại sẽ không thêm item nào vào giỏ hàng và không gây lỗi 500.");
    }
}

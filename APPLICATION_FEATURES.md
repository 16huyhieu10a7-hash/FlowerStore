# TÀI LIỆU MÔ TẢ CHI TIẾT TOÀN BỘ CHỨC NĂNG HỆ THỐNG FLOWERSTORE

> **Môn học:** Java 5 - Lập trình web với Spring Boot (SOF3022) - FPT Polytechnic  
> **Dự án:** Hệ thống Website Cửa Hàng Bán Hoa Tươi Trực Tuyến - FlowerStore (Vườn Hoa Tươi)  
> **Kiến trúc:** Spring Boot Monolithic Server-Side Rendering (SSR) + Thymeleaf Layout Dialect + MS SQL Server  
> **Phiên bản hoàn thiện:** Ngày 17/10/2026  

---

## MỤC LỤC
1. [Tổng Quan Dự Án & Công Nghệ](#1-tổng-quan-dự-án--công-nghệ)
2. [Cơ Sở Dữ Liệu & Thực Thể Dữ Liệu (Entities)](#2-cơ-sở-dữ-liệu--thực-thể-dữ-liệu-entities)
3. [Phân Hệ 1: Khách Hàng & Bán Hàng (Storefront & Shopping)](#3-phân-hệ-1-khách-hàng--bán-hàng-storefront--shopping)
   - [3.1. Trang chủ cửa hàng](#31-trang-chủ-cửa-hàng-)
   - [3.2. Bộ sưu tập hoa tươi & Bộ lọc tìm kiếm](#32-bộ-sưu-tập-hoa-tươi--bộ-lọc-tìm-kiếm-products)
   - [3.3. Xem chi tiết mẫu hoa & Lời chúc thiệp](#33-xem-chi-tiết-mẫu-hoa--lời-chúc-thiệp-productsid)
   - [3.4. Giỏ hàng trong Session](#34-giỏ-hàng-trong-session-cart)
   - [3.5. Đặt hàng & Mô phỏng thanh toán VietQR](#35-đặt-hàng--mô-phỏng-thanh-toán-vietqr-checkout--order-success)
4. [Phân Hệ 2: Xác Thực, Phân Quyền & Tài Khoản Khách (Auth & Portal)](#4-phân-hệ-2-xác-thực-phân-quyền--tài-khoản-khách-auth--portal)
   - [4.1. Đăng nhập, Ghi nhớ Remember Me & Đăng xuất](#41-đăng-nhập-ghi-nhớ-remember-me--đăng-xuất-login-logout)
   - [4.2. Đăng ký tài khoản](#42-đăng-ký-tài-khoản-register)
   - [4.3. Kiểm soát phân quyền bằng Interceptor](#43-kiểm-soát-phân-quyền-bằng-interceptor)
   - [4.4. Hồ sơ thông tin cá nhân](#44-hồ-sơ-thông-tin-cá-nhân-profile)
   - [4.5. Lịch sử đơn hàng & Trạng thái giao hàng](#45-lịch-sử-đơn-hàng--trạng-thái-giao-hàng-my-orders)
   - [4.6. Đổi mật khẩu](#46-đổi-mật-khẩu-change-password)
5. [Phân Hệ 3: Quản Trị Hệ Thống (Admin Operations)](#5-phân-hệ-3-quản-trị-hệ-thống-admin-operations)
   - [5.1. Bảng điều khiển tổng quan (Dashboard)](#51-bảng-điều-khiển-tổng-quan-dashboard-admindashboard)
   - [5.2. Quản trị danh mục hoa (Admin Categories)](#52-quản-trị-danh-mục-hoa-admin-categories-admincategories)
   - [5.3. Quản trị sản phẩm hoa tươi (Admin Products)](#53-quản-trị-sản-phẩm-hoa-tươi-admin-products-adminproducts)
   - [5.4. Quản trị đơn hàng & Đổi trạng thái xử lý (Admin Orders)](#54-quản-trị-đơn-hàng--đổi-trạng-thái-xử-lý-admin-orders-adminorders)
   - [5.5. Quản trị tài khoản người dùng (Admin Accounts)](#55-quản-trị-tài-khoản-người-dùng-admin-accounts-adminaccounts)
   - [5.6. Báo cáo doanh thu & Hiệu suất bán hàng (Revenue Report)](#56-báo-cáo-doanh-thu--hiệu-suất-bán-hàng-revenue-report-adminrevenue)
   - [5.7. Xếp hạng & Ưu đãi khách hàng VIP (VIP Customers)](#57-xếp-hạng--ưu-đãi-khách-hàng-vip-vip-customers-adminvip-customers)
   - [5.8. Thanh điều hướng Header Admin (Topbar)](#58-thanh-điều-hướng-header-admin-topbar)
6. [Hệ Thống Trang Lỗi (Error Pages)](#6-hệ-thống-trang-lỗi-error-pages)
7. [Tài Khoản Thử Nghiệm & Danh Mục Endpoints](#7-tài-khoản-thử-nghiệm--danh-mục-endpoints)

---

## 1. TỔNG QUAN DỰ ÁN & CÔNG NGHỆ

Hệ thống **FlowerStore (Vườn Hoa Tươi)** là ứng dụng thương mại điện tử phục vụ đặt và giao hoa tươi cao cấp tại TP. Hồ Chí Minh. Dự án được xây dựng bám sát theo chuẩn chương trình giảng dạy **Java 5 (SOF3022)** của FPT Polytechnic:
- **Kiến trúc:** Monolithic MVC Server-Side Rendering (SSR). Không sử dụng REST API riêng biệt hay Single Page Application (SPA), giúp tối ưu SEO, tải trang nhanh và đơn giản hóa việc triển khai.
- **Backend Framework:** Spring Boot 3.x, Spring Data JPA, Hibernate ORM, Bean Validation (Jakarta Validation).
- **Template Engine:** Thymeleaf kết hợp Thymeleaf Layout Dialect (`layout:decorate`, `layout:fragment`) để tái sử dụng bố cục (Layout Decorator) cho cả Client và Admin.
- **Cơ sở dữ liệu:** Microsoft SQL Server (Local Port 1433), hỗ trợ đầy đủ `NVARCHAR` Unicode tiếng Việt có dấu.
- **Bảo mật & Phiên làm việc:** Quản lý đăng nhập thuần chuẩn Java 5 thông qua `HttpSession`, `Cookie` (Remember Me 7 ngày) và `HandlerInterceptor` (`AuthInterceptor`), không phụ thuộc thư viện Spring Security phức tạp.
- **Thanh toán:** Tích hợp mô phỏng thanh toán trực tuyến qua cổng mở **VietQR** (tự động điền số tài khoản, tên chủ thẻ, số tiền và nội dung chuyển khoản theo mã đơn).
- **Giao diện:** Thiết kế hiện đại chuẩn Senior Dev, sử dụng Vanilla HTML5/CSS3 (Design Tokens, Biến CSS HSL, Box Shadows, Micro-animations) và Vanilla JavaScript (không phụ thuộc jQuery/Bootstrap/Tailwind).

---

## 2. CƠ SỞ DỮ LIỆU & THỰC THỂ DỮ LIỆU (ENTITIES)

Hệ thống được thiết kế theo mô hình quan hệ chuẩn hóa 3NF:

```
┌──────────────┐          ┌──────────────┐          ┌──────────────────┐
│  categories  │ 1      N │   products   │ 1      N │  order_details   │
│──────────────│──────────│──────────────│──────────│──────────────────│
│ id (PK)      │          │ id (PK)      │          │ id (PK)          │
│ name         │          │ name, slug   │          │ order_id (FK)    │
│ slug (Unique)│          │ price, image │          │ product_id (FK)  │
│ is_active    │          │ category_id  │          │ price (Snapshot) │
└──────────────┘          └──────────────┘          │ quantity         │
                                                    │ card_message     │
┌──────────────┐          ┌──────────────┐          └──────────────────┘
│    users     │ 1      N │    orders    │ 1                 │ N
│──────────────│──────────│──────────────│───────────────────┘
│ id (PK)      │          │ id (PK)      │
│ full_name    │          │ order_code   │
│ email(Unique)│          │ user_id (FK) │
│ password     │          │ total_amount │
│ phone        │          │ order_status │
│ address      │          │ payment_meth │
│ role         │          │ recipient_*  │
│ total_spent  │          │ ordered_at   │
│ is_active    │          └──────────────┘
└──────────────┘
```

### Các Entity Chính:
1. **[Category](/src/main/java/com/flowerstore/entity/Category.java):** Danh mục hoa (Bó hoa tươi, Hộp hoa, Lẵng khai trương, Lan hồ điệp, Hoa sinh nhật...). Có cờ `active` để bật/tắt hiển thị trên thanh Menu.
2. **[Product](/src/main/java/com/flowerstore/entity/Product.java):** Mẫu hoa tươi gồm tên, slug thân thiện SEO, giá bán hiện tại, giá niêm yết cũ, ảnh bìa, nhãn tag (`Hot`, `Sale`, `Mới`), thành phần hoa (hoa hồng, baby, cẩm chướng...) và mô tả chi tiết.
3. **[User](/src/main/java/com/flowerstore/entity/User.java):** Người dùng hệ thống gồm thông tin cá nhân, email độc nhất, mật khẩu, quyền `Role` (`ADMIN` hoặc `USER`), tích lũy chi tiêu `totalSpent` và trạng thái `active`.
4. **[Order](/src/main/java/com/flowerstore/entity/Order.java):** Đơn hàng có mã duy nhất dạng `HD-timestamp`, thông tin người nhận hàng (họ tên, SĐT, địa chỉ, ghi chú), tổng số tiền, phương thức thanh toán (`COD`, `VNPAY`, `MOMO`) và 5 trạng thái vận chuyển:
   - `PLACED`: Chờ xác nhận
   - `CONFIRMED`: Đã xác nhận / Đang cắm hoa
   - `DELIVERING`: Đang giao hàng hỏa tốc
   - `COMPLETED`: Hoàn tất đơn hàng
   - `CANCELLED`: Đã hủy đơn
5. **[OrderDetail](/src/main/java/com/flowerstore/entity/OrderDetail.java):** Chi tiết từng mẫu hoa trong đơn. Lưu **Snapshot Giá** tại thời điểm mua (không phụ thuộc vào việc sản phẩm đổi giá trong tương lai) và lời chúc ghi trên thiệp mừng.

---

## 3. PHÂN HỆ 1: KHÁCH HÀNG & BÁN HÀNG (STOREFRONT & SHOPPING)

### 3.1. Trang chủ cửa hàng (`/`)
- **Tự động hóa thanh điều hướng:** [GlobalModelAdvice.java](/src/main/java/com/flowerstore/controller/advice/GlobalModelAdvice.java) tự động nạp danh mục `globalCategories` (đang kích hoạt) lên Header của tất cả các trang web.
- **Hero Banner:** Giới thiệu định vị thương hiệu, dịch vụ giao hoa nhanh 60-90 phút tại nội thành TP.HCM và cam kết hoàn tiền 100% nếu hoa héo.
- **Đổ động dữ liệu:** Lấy động 8 mẫu hoa mới nhất đang mở bán từ cơ sở dữ liệu hiển thị ra trang chủ kèm tag nổi bật (`Hot`, `Sale`).
- **Khối dịch vụ & Ưu đãi:** Trình bày 4 cam kết vàng: Chụp ảnh hoa trước khi giao, miễn phí thiệp chúc mừng, giao hỏa tốc 2 giờ và bảo hành hoa tươi 3 ngày.

### 3.2. Bộ sưu tập hoa tươi & Bộ lọc tìm kiếm (`/products`)
- **Tìm kiếm đa năng:** Tra cứu theo từ khóa gõ vào ô tìm kiếm (tìm kiếm theo tên hoa hoặc slug).
- **Bộ lọc danh mục:** Chọn danh mục hoa từ thanh Menu hoặc danh sách thể loại bên cột trái.
- **Bộ lọc khoảng giá:** Lọc theo các mức ngân sách định sẵn: Dưới 500k, 500k - 1 triệu, 1 triệu - 2 triệu, và trên 2 triệu đồng.
- **Sắp xếp linh hoạt:** Sắp xếp theo giá tăng dần, giá giảm dần hoặc mẫu hoa mới nhất.
- **Phân trang động:** Phân trang 12 sản phẩm mỗi trang, tự động duy trì các tham số lọc khi bấm chuyển trang.
- **Trạng thái kết quả rỗng:** Hiển thị thông báo thân thiện và gợi ý xem các mẫu hoa khác khi không tìm thấy kết quả phù hợp.

### 3.3. Xem chi tiết mẫu hoa & Lời chúc thiệp (`/products/{id}`)
- **Hỗ trợ URL thân thiện (Friendly Slug/ID):** Cho phép truy cập bằng cả ID (`/products/1`) lẫn slug (`/products/bo-hoa-tulip-white-july`). Tự động chuyển hướng sang trang lỗi 404 nếu sản phẩm không tồn tại hoặc bị ẩn.
- **Thông tin chi tiết:** Hiển thị ảnh sắc nét, giá bán hiện hành, giá gốc (tiết kiệm), nhãn khuyến mãi và phần trăm giảm giá.
- **Bóc tách thành phần hoa:** Tự động tách chuỗi thành phần hoa ngăn cách bởi dấu phẩy để tạo thành danh sách thành phần trực quan (VD: *20 cành Tulip Hà Lan, Hoa Baby trắng nhập khẩu, Giấy gói lụa cao cấp*).
- **Lời chúc thiệp mừng miễn phí:** Khách hàng có thể nhập nội dung lời chúc thiệp mừng trực tiếp trên trang chi tiết để gửi kèm theo bó hoa.
- **Chọn số lượng & Mua nhanh:**
  - Nút **"Thêm Vào Giỏ Hàng"**: Lưu vào giỏ hàng và giữ khách ở lại trang tiếp tục xem sắm.
  - Nút **"Mua Ngay"**: Tự động đưa sản phẩm vào giỏ và chuyển hướng ngay lập tức đến trang thanh toán `/checkout`.
- **Sản phẩm cùng danh mục:** Tự động đề xuất 4 mẫu hoa tươi liên quan cùng phân loại.

### 3.4. Giỏ hàng trong Session (`/cart`)
- **Quản lý trong `HttpSession`:** Không cần lưu bảng tạm trong CSDL, giỏ hàng được quản lý bởi [CartServiceImpl.java](/src/main/java/com/flowerstore/service/impl/CartServiceImpl.java) bằng `Map<Long, CartItem>`.
- **Cập nhật số lượng:** Hỗ trợ tăng/giảm hoặc cập nhật số lượng hoa bất kỳ lúc nào.
- **Xóa sản phẩm & Làm rỗng giỏ:** Cho phép xóa từng món hoa (`/cart/remove/{productId}`) hoặc xóa toàn bộ giỏ hàng (`/cart/clear`).
- **Badge số lượng Header:** Huy hiệu hiển thị tổng số lượng hoa trong giỏ (`cartCount`) luôn được cập nhật theo thời gian thực trên thanh Header toàn hệ thống.
- **Giao diện khi giỏ trống:** Hiển thị nút "Khám Phá Hoa Tươi Ngay" để khách quay lại chọn mua.

### 3.5. Đặt hàng & Mô phỏng thanh toán VietQR (`/checkout` & `/order-success`)
- **Điền thông tin nhận hoa:**
  - Họ tên người nhận, số điện thoại (validate định dạng 10-11 số bắt đầu bằng 0), địa chỉ nhận hàng chi tiết và ghi chú giao hoa (giờ giao, lời dặn shipper).
  - Tự động điền sẵn thông tin khách hàng nếu đã đăng nhập tài khoản.
- **Phương thức thanh toán:**
  - `COD`: Thanh toán tiền mặt khi nhận hoa.
  - `VNPAY`: Thanh toán quét mã QR chuẩn VNPAY.
  - `MOMO`: Thanh toán qua Ví MoMo.
- **Cơ chế lưu trữ:**
  - Tạo đơn hàng với mã duy nhất `HD-` + Timestamp.
  - Chuyển toàn bộ món hàng từ giỏ sang bảng `order_details`, chốt snapshot giá và lưu lời chúc thiệp mừng.
  - Làm rỗng giỏ hàng sau khi tạo đơn thành công.
- **Trang đặt hàng thành công (`/order-success`):**
  - Hiển thị đầy đủ thông tin tóm tắt đơn hàng và danh sách sản phẩm.
  - **Mã VietQR động:** Với đơn chọn thanh toán chuyển khoản, hệ thống sinh mã VietQR theo chuẩn Napas 24/7 với số tiền thanh toán và nội dung chuyển khoản tự động điền sẵn mã đơn hàng.

---

## 4. PHÂN HỆ 2: XÁC THỰC, PHÂN QUYỀN & TÀI KHOẢN KHÁCH (AUTH & PORTAL)

### 4.1. Đăng nhập, Ghi nhớ Remember Me & Đăng xuất (`/login`, `/logout`)
- **Đăng nhập (`POST /login`):** Xác thực email và mật khẩu trực tiếp qua [UserService.java](/src/main/java/com/flowerstore/service/UserService.java).
- **Ghi nhớ Remember Me:** Tích chọn "Ghi nhớ đăng nhập" sẽ lưu cookie mã hóa an toàn trên trình duyệt trong vòng **7 ngày** (`CookieUtils`). Khi quay lại trang đăng nhập, email sẽ được tự động điền sẵn.
- **Điều hướng thông minh sau đăng nhập (`redirectUrl`):** Khách hàng chưa đăng nhập khi bấm vào đặt hàng (`/checkout`), xem hồ sơ (`/profile`) hay xem lịch sử (`/my-orders`) sẽ được lưu URL đích vào session; sau khi đăng nhập thành công, hệ thống sẽ đưa khách quay lại đúng trang đó thay vì về trang chủ.
- **Đăng xuất (`GET /logout`):** Hủy `currentUser` trong session, xóa cookie đăng nhập và thông báo hoàn tất.

### 4.2. Đăng ký tài khoản (`/register`)
- **Validation form:** Kiểm tra họ tên, email chuẩn định dạng, mật khẩu tối thiểu 6 ký tự.
- **Chống trùng email:** Kiểm tra tức thì trong cơ sở dữ liệu và hiển thị lỗi thân thiện nếu email đã được sử dụng.
- **Xác nhận mật khẩu:** Bắt buộc nhập lại mật khẩu trùng khớp trước khi tạo tài khoản.
- Tài khoản mới tự động gán vai trò `USER` và trạng thái hoạt động `active = true`.

### 4.3. Kiểm soát phân quyền bằng Interceptor (`AuthInterceptor`)
- Được đăng ký thông qua [WebMvcConfig.java](/src/main/java/com/flowerstore/config/WebMvcConfig.java).
- **Chặn truy cập khách lẻ:** Các đường dẫn `/checkout/**`, `/profile/**`, `/my-orders/**`, `/change-password/**` yêu cầu phải đăng nhập, nếu chưa sẽ chuyển hướng về `/login?message=unauthenticated`.
- **Chặn truy cập khu vực quản trị:** Các đường dẫn `/admin/**` bắt buộc phải đăng nhập VÀ có quyền `Role.ADMIN`. Nếu khách hàng thông thường (`Role.USER`) cố tình truy cập sẽ bị điều hướng sang trang **403 Forbidden**.

### 4.4. Hồ sơ thông tin cá nhân (`/profile`)
- **Xem thông tin:** Họ tên, email đăng ký, vai trò tài khoản, tổng số tiền chi tiêu tích lũy.
- **Cập nhật hồ sơ (`POST /profile`):** Khách hàng có thể thay đổi họ tên, số điện thoại nhận hoa và địa chỉ mặc định. Thông tin được lưu vào CSDL và đồng bộ lại vào `session`.

### 4.5. Lịch sử đơn hàng & Trạng thái giao hàng (`/my-orders`)
- **Truy vấn danh sách đơn hàng thực tế:** Tải toàn bộ đơn hàng của khách bằng truy vấn tối ưu `LEFT JOIN FETCH`, không bị lỗi N+1 hay `LazyInitializationException`.
- **Lọc theo tab trạng thái:** Hỗ trợ lọc theo 5 trạng thái vận chuyển:
  - *Tất cả đơn hàng*
  - *Chờ xác nhận (`PLACED`)*
  - *Đã xác nhận (`CONFIRMED`)*
  - *Đang giao hàng (`DELIVERING`)*
  - *Hoàn thành (`COMPLETED`)*
  - *Đã hủy (`CANCELLED`)*
- **Chi tiết từng đơn:** Hiển thị mã đơn, ngày giờ đặt, danh sách ảnh hoa, số lượng, giá mua snapshot, lời chúc thiệp mừng, thông tin người nhận và nút "Thanh Toán QR" cho các đơn chưa thanh toán.

### 4.6. Đổi mật khẩu (`/change-password`)
- Kiểm tra mật khẩu hiện tại có chính xác hay không.
- Bắt buộc mật khẩu mới tối thiểu 6 ký tự và xác nhận mật khẩu mới phải khớp.
- Cập nhật mật khẩu vào CSDL và cập nhật phiên làm việc của người dùng.

---

## 5. PHÂN HỆ 3: QUẢN TRỊ HỆ THỐNG (ADMIN OPERATIONS)

Toàn bộ các chức năng thuộc `/admin/**` đều yêu cầu tài khoản có quyền `Role.ADMIN`.

### 5.1. Bảng điều khiển tổng quan (Dashboard) (`/admin/dashboard`)
- **Thống kê kinh doanh thời gian thực:**
  - *Doanh thu hôm nay:* Tổng tiền các đơn hoàn tất phát sinh từ đầu ngày đến hiện tại.
  - *Doanh thu lũy kế:* Tổng doanh thu thực tế từ tất cả đơn hàng đã hoàn tất (`COMPLETED`).
  - *Tổng số đơn hàng:* Đếm toàn bộ đơn trong hệ thống kèm số đơn đang chờ duyệt (`PLACED`).
  - *Mẫu hoa đang bán:* Số lượng mẫu hoa tươi đang ở trạng thái kích hoạt (`active = true`).
  - *Khách hàng thành viên:* Tổng số tài khoản khách hàng đã đăng ký.
- **Bảng đơn hàng mới nhất:** Liệt kê 5 đơn hàng vừa đặt gần đây nhất để quản lý duyệt và xử lý cắm hoa nhanh chóng.

### 5.2. Quản trị danh mục hoa (Admin Categories) (`/admin/categories`)
- **Phân trang danh mục:** 10 mục/trang, sắp xếp theo ID.
- **Thêm mới danh mục:** Nhập tên, slug (tự động kiểm tra chống trùng slug), trạng thái hiển thị trên menu.
- **Sửa danh mục:** Chỉnh sửa thông tin danh mục, bật/tắt hiển thị.
- **Xóa an toàn:** Tự động kiểm tra ràng buộc toàn vẹn; **chặn tuyệt đối** hành vi xóa danh mục nếu đang có hoa tươi thuộc danh mục đó.

### 5.3. Quản trị sản phẩm hoa tươi (Admin Products) (`/admin/products`)
- **Danh sách sản phẩm:** Tìm kiếm theo tên/slug, lọc theo danh mục, phân trang 10 hoa/trang.
- **Thêm & Sửa mẫu hoa:**
  - Tên hoa tươi, slug chuẩn SEO.
  - Chọn danh mục hoa tương ứng.
  - Giá bán hiện hành, giá niêm yết cũ (để tính giảm giá).
  - URL hình ảnh minh họa (hỗ trợ preview ảnh trực tiếp).
  - Chọn tag nổi bật: `Hot`, `Sale`, `Mới`.
  - Danh sách thành phần hoa tươi cấu thành.
  - Mô tả chi tiết sản phẩm.
  - Trạng thái kinh doanh (Bật/Tắt bán).
- **Xóa an toàn:** Kiểm tra bảng `order_details`; **chặn xóa** đối với bất kỳ mẫu hoa nào đã từng phát sinh trong đơn hàng của khách nhằm bảo toàn lịch sử giao dịch.

### 5.4. Quản trị đơn hàng & Đổi trạng thái xử lý (Admin Orders) (`/admin/orders`)
- **Phân loại theo Tab trạng thái:** Đếm và hiển thị số lượng đơn theo từng tab: *Chờ duyệt*, *Đang cắm hoa*, *Đang giao*, *Hoàn tất*, *Đã hủy*.
- **Tìm kiếm đơn hàng:** Tìm nhanh theo mã đơn (VD: `HD-17291...`), số điện thoại người nhận, hoặc họ tên khách hàng.
- **Đổi trạng thái tức thì:** Trên mỗi dòng đơn hàng, quản trị viên có thể chọn trạng thái mới trong dropdown list:
  - Chuyển `PLACED` $\rightarrow$ `CONFIRMED`: Đơn được duyệt, chuyển cho thợ cắm hoa.
  - Chuyển `CONFIRMED` $\rightarrow$ `DELIVERING`: Cắm hoa xong, giao cho shipper hỏa tốc.
  - Chuyển `DELIVERING` $\rightarrow$ `COMPLETED`: Giao hoa thành công. **Hệ thống tự động cộng dồn doanh số đơn hàng vào tài khoản người mua (`totalSpent`) để tính điểm VIP.**
  - Chuyển sang `CANCELLED`: Ghi nhận hủy đơn hàng.

### 5.5. Quản trị tài khoản người dùng (Admin Accounts) (`/admin/accounts`)
- **Danh sách tài khoản:** Hiển thị họ tên, email, SĐT, vai trò (`Super Admin` / `Khách Hàng`), tích lũy chi tiêu và ngày đăng ký.
- **Tìm kiếm & Bộ lọc:** Tìm kiếm theo họ tên/email/SĐT, lọc theo vai trò và trạng thái hoạt động.
- **Thêm mới / Sửa tài khoản (`/admin/accounts/form`):**
  - Cho phép tạo mới tài khoản quản trị viên hoặc khách hàng.
  - Chỉnh sửa thông tin cá nhân, phân lại quyền (`ADMIN` hoặc `USER`).
  - Đổi mật khẩu tài khoản trực tiếp từ trang quản trị.
- **Khóa & Mở khóa tài khoản (`toggle-status`):** Khóa tài khoản vi phạm hoặc mở khóa lại ngay lập tức.
- **Cơ chế chống tự hủy quản trị:** Quản trị viên đang đăng nhập **không thể tự khóa tài khoản của chính mình** và **không thể tự hạ quyền Admin** để tránh tình trạng hệ thống mất quyền kiểm soát.

### 5.6. Báo cáo doanh thu & Hiệu suất bán hàng (Revenue Report) (`/admin/revenue`)
- **Chỉ số tài chính:**
  - Tổng doanh thu thực thu từ các đơn hàng hoàn tất.
  - Giá trị đơn hàng trung bình (AOV - Average Order Value).
  - Tỷ lệ đơn hàng hoàn thành so với tổng đơn phát sinh.
  - Số lượng đơn đang chờ duyệt và đơn bị hủy.
- **Đường dẫn liên kết:** Bấm một chạm để mở danh sách các đơn hàng đã hoàn tất.

### 5.7. Xếp hạng & Ưu đãi khách hàng VIP (VIP Customers) (`/admin/vip-customers`)
- **Tự động xếp hạng thành viên** dựa trên tổng tích lũy chi tiêu `totalSpent`:
  - 💎 **Platinum VIP (≥ 20 triệu đồng):** Giảm 15% tất cả đơn hàng + Freeship trọn đời.
  - ⭐ **Gold VIP (10 triệu - 20 triệu đồng):** Giảm 10% tất cả đơn hàng.
  - 🌟 **Silver VIP (5 triệu - 10 triệu đồng):** Giảm 5% tất cả đơn hàng.
  - 🌱 **Thành viên mới (< 5 triệu đồng):** Tích lũy chi tiêu theo từng đơn.
- **Bảng Top 10 khách hàng chi tiêu nhiều nhất:** Hiển thị thứ hạng, số tiền đã chi tiêu, hạng thành viên và nút tra cứu lịch sử mua hàng của khách.

### 5.8. Thanh điều hướng Header Admin (Topbar)
- **Tiêu đề trang động (`pageTitle`):** Tự động thay đổi theo từng phân hệ quản trị.
- **Tìm kiếm nhanh:** Ô tìm kiếm kết nối trực tiếp đến danh sách đơn hàng `/admin/orders?q=...`.
- **Xem cửa hàng:** Phím tắt mở trang chủ bán hàng (`/`) trong tab mới để kiểm tra hiển thị.
- **Chuông thông báo đơn chờ duyệt:** Hiển thị số lượng đơn hàng mới (`pendingOrdersCount`) theo thời gian thực từ cơ sở dữ liệu. Bấm vào chuông sẽ tự động mở tab lọc đơn chờ duyệt `/admin/orders?status=PLACED`.
- **Thông tin quản trị viên & Nút Đăng xuất:** Hiển thị tên Admin, vai trò và nút đăng xuất có xác nhận.

---

## 6. HỆ THỐNG TRANG LỖI (ERROR PAGES)

Hệ thống có bộ điều hướng lỗi tập trung qua [AppErrorController.java](/src/main/java/com/flowerstore/controller/AppErrorController.java):
1. **Trang 401 Unauthorized (`/error/401`):** Yêu cầu đăng nhập trước khi tiếp tục.
2. **Trang 403 Forbidden (`/error/403`):** Cảnh báo từ chối truy cập khi tài khoản không đủ quyền hạn quản trị.
3. **Trang 404 Not Found (`/error/404`):** Báo lỗi khi đường dẫn hoa tươi hoặc danh mục không tồn tại.
4. **Trang 500 Server Error (`/error/500`):** Thông báo lỗi hệ thống và cung cấp nút quay về trang chủ an toàn.

---

## 7. TÀI KHOẢN THỬ NGHIỆM & DANH MỤC ENDPOINTS

### 7.1. Tài khoản mẫu có sẵn trong hệ thống:
| Vai trò | Email Đăng Nhập | Mật Khẩu | Quyền Hạn |
| :--- | :--- | :--- | :--- |
| **Quản Trị Viên (Admin)** | `admin@flowerstore.vn` | `123456` | Toàn quyền quản trị Dashboard, Danh mục, Sản phẩm, Đơn hàng, Tài khoản, Báo cáo |
| **Khách Hàng (User)** | `user@gmail.com` | `123456` | Mua hàng, Giỏ hàng, Đặt hoa, Xem lịch sử đơn hàng, Đổi mật khẩu, Cập nhật hồ sơ |

---

### 7.2. Bảng tổng hợp toàn bộ URL Endpoints:

#### Phân hệ Khách hàng (Client Endpoints):
| Phương thức | Đường dẫn (URL) | Chức năng | Phân quyền |
| :--- | :--- | :--- | :--- |
| `GET` | `/` | Trang chủ cửa hàng | Mọi người |
| `GET` | `/products` | Bộ sưu tập hoa tươi, tìm kiếm, lọc giá & danh mục | Mọi người |
| `GET` | `/products/{id}` | Chi tiết mẫu hoa tươi (theo ID hoặc Slug) | Mọi người |
| `GET` | `/cart` | Xem giỏ hàng trong Session | Mọi người |
| `POST` | `/cart/add` | Thêm hoa vào giỏ (hỗ trợ mua ngay) | Mọi người |
| `POST` | `/cart/update` | Cập nhật số lượng hoa trong giỏ | Mọi người |
| `GET` | `/cart/remove/{id}` | Xóa mẫu hoa khỏi giỏ | Mọi người |
| `GET` | `/cart/clear` | Làm rỗng toàn bộ giỏ hàng | Mọi người |
| `GET` | `/checkout` | Trang nhập thông tin đặt hàng | Yêu cầu đăng nhập |
| `POST` | `/checkout` | Xử lý tạo đơn hàng và lưu CSDL | Yêu cầu đăng nhập |
| `GET` | `/order-success` | Xác nhận đặt hàng thành công & Quét mã VietQR | Mọi người |
| `GET` | `/login` | Form đăng nhập (ghi nhớ Remember Me) | Khách chưa login |
| `POST` | `/login` | Xử lý đăng nhập tài khoản | Khách chưa login |
| `GET` | `/register` | Form đăng ký tài khoản mới | Khách chưa login |
| `POST` | `/register` | Xử lý đăng ký tài khoản | Khách chưa login |
| `GET` | `/logout` | Đăng xuất khỏi hệ thống | Đã đăng nhập |
| `GET` | `/profile` | Xem thông tin cá nhân & tích lũy chi tiêu | Khách hàng |
| `POST` | `/profile` | Cập nhật họ tên, SĐT, địa chỉ mặc định | Khách hàng |
| `GET` | `/my-orders` | Xem lịch sử đơn hàng & lọc theo trạng thái | Khách hàng |
| `GET` | `/change-password` | Form đổi mật khẩu tài khoản | Khách hàng |
| `POST` | `/change-password`| Xử lý kiểm tra và đổi mật khẩu mới | Khách hàng |

#### Phân hệ Quản trị (Admin Endpoints):
| Phương thức | Đường dẫn (URL) | Chức năng | Phân quyền |
| :--- | :--- | :--- | :--- |
| `GET` | `/admin` hoặc `/admin/dashboard` | Bảng điều khiển thống kê tổng quan | Admin |
| `GET` | `/admin/categories` | Quản lý danh mục hoa tươi | Admin |
| `GET` | `/admin/categories/edit/{id}` | Form sửa danh mục hoa | Admin |
| `POST` | `/admin/categories` | Thêm mới hoặc cập nhật danh mục | Admin |
| `GET` | `/admin/categories/delete/{id}` | Xóa an toàn danh mục hoa | Admin |
| `GET` | `/admin/products` | Danh sách sản phẩm hoa tươi | Admin |
| `GET` | `/admin/products/form` | Form thêm mới mẫu hoa | Admin |
| `GET` | `/admin/products/form/{id}` | Form chỉnh sửa mẫu hoa | Admin |
| `POST` | `/admin/products` | Lưu thêm mới hoặc sửa mẫu hoa | Admin |
| `GET` | `/admin/products/delete/{id}` | Xóa an toàn mẫu hoa | Admin |
| `GET` | `/admin/orders` | Danh sách đơn hàng & Lọc theo trạng thái | Admin |
| `POST` | `/admin/orders/update-status` | Cập nhật trạng thái xử lý đơn hàng | Admin |
| `GET` | `/admin/accounts` | Danh sách tài khoản người dùng hệ thống | Admin |
| `GET` | `/admin/accounts/form` | Form thêm/sửa tài khoản & phân quyền | Admin |
| `POST` | `/admin/accounts/save` | Lưu thông tin tài khoản | Admin |
| `POST` | `/admin/accounts/toggle-status` | Khóa hoặc mở khóa tài khoản | Admin |
| `GET` | `/admin/revenue` | Báo cáo doanh thu & chỉ số tài chính | Admin |
| `GET` | `/admin/vip-customers` | Bảng xếp hạng và ưu đãi khách hàng VIP | Admin |

---

*Tài liệu được biên soạn và bảo đảm tính đồng bộ 100% với toàn bộ mã nguồn của dự án FlowerStore.*

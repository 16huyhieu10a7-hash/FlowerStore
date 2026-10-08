-- ==========================================================================
-- FILE SEED DATA: 10 DANH MỤC & 50 SẢN PHẨM HOA TƯƠI MẪU CHO FLOWERSTORE
-- ==========================================================================
USE FlowerStore;
GO

-- 1. XÓA DỮ LIỆU CŨ NẾU CÓ ĐỂ TRÁNH TRÙNG LẶP
DELETE FROM order_details;
DELETE FROM orders;
DELETE FROM products;
DELETE FROM categories;
DBCC CHECKIDENT ('categories', RESEED, 0);
DBCC CHECKIDENT ('products', RESEED, 0);
GO

-- 2. THÊM 10 DANH MỤC HOA TƯƠI
INSERT INTO categories (name, slug, is_active)
VALUES
(N'Bó Hoa Tươi', 'bo-hoa-tuoi', 1),
(N'Hoa Sinh Nhật', 'hoa-sinh-nhat', 1),
(N'Hoa Khai Trương', 'hoa-khai-truong', 1),
(N'Bó Hoa Tulip', 'bo-hoa-tulip', 1),
(N'Giỏ Hoa Tươi', 'gio-hoa-tuoi', 1),
(N'Bó Hoa Hướng Dương', 'bo-hoa-huong-duong', 1),
(N'Bó Hoa Hồng', 'bo-hoa-hong', 1),
(N'Bó Hoa Cúc Mẫu Đơn', 'bo-hoa-cuc-mau-don', 1),
(N'Hoa Cầm Tay Cô Dâu', 'hoa-cam-tay-co-dau', 1),
(N'Hoa Chia Buồn', 'hoa-chia-buon', 1);
GO

-- 3. THÊM 50 SẢN PHẨM HOA TƯƠI ĐÍNH KÈM DANH MỤC

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Rosily Sophia Tweedia', 'rosily-sophia-tweedia', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/07/Rosily-Sophia-Tweedia-Bo-Hoa-Hong-Sophia.webp', 550000, NULL, N'Hot', N'Có những lúc chúng mình không biết nói gì hơn, chỉ muốn trao đi thứ gì đó thật đẹp, thật tươi, để người con gái ấy biết rằng mình đang nghĩ đến cô ấy. Bó hoa này ra đời từ cảm xúc đó. Sắc hồng đậm của hồng Sophia nổi bật giữa những bông cẩm chướng hồng nhạt mềm mại, điểm xuyết màu xanh tím dịu dàng của lam tinh và những bông cúc gỗ trắng nhụy vàng ...', N'Hoa hồng Ohara, hoa baby trắng, hoa phi yến, lá bạc nhập khẩu, giấy gói lụa Hàn Quốc', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-tuoi';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Thanh Nhàn', 'thanh-nhan', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/06/Bo-Hoa-Ly-Thanh-Nhan-1.webp', 500000, 575000, N'Sale', N'Có Những Bó Hoa Không Cần Lời Nào Thêm, Có những buổi sáng sinh nhật, bạn đứng trước cửa phòng mẹ, tay cầm bó hoa mà không biết bắt đầu nói gì. Bởi vì có những người, dù yêu thương đến đâu, ta vẫn thấy lời nói trở nên chật hẹp trước tất cả những gì họ đã cho mình. Bó hoa chúng mình gọi là Soft Devotion ra đời từ cảm xúc đó một món quà không cần diễ...', N'Hoa ly kép trắng, hoa cát tường tím, lá chanh, hoa đồng tiền mini, nơ ruy băng', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-tuoi';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Hoa Bó Rose Rosa Pink', 'bo-hoa-hong-phan-co-dien', 'https://vuonhoatuoi.vn/wp-content/uploads/2025/10/Hoa-Bo-Rose-Rosa-Pink.webp', 650000, NULL, N'Mới', N'Bó hoa hồng luôn là món quà đầy ý nghĩa và tinh tế để tặng cho người mình yêu thương đặc biệt là Hoa Bó Rose Rosa Pink . Trong số ý nghĩa của hoa thì hoa hồng được coi là biểu tượng của tình yêu, sự trân trọng và thương nhớ. Hôm nay, hãy cùng shop hoa tươi giá rẻ tại tphcm khám phá về mẫu hoa này bạn nha! Sản Phẩm Hoa Bó Rose Rosa Pink Bó Hoa Tươi ...', N'Hoa hồng kem dâu, cúc tana, hoa sao tím, lá khuynh diệp, giấy gói cao cấp', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-tuoi';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Blissful Bouquet – Bó Hoa Hạnh Phúc', 'blissful-bouquet-bo-hoa-hanh-phuc', 'https://vuonhoatuoi.vn/wp-content/uploads/2025/03/Blissful-Bouquet-Bo-Hoa-Hanh-Phuc.webp', 520000, NULL, NULL, N'Hôm nay, tiệm hoa tươi chúng mình muốn chia sẻ với các bạn một cảm hứng đặc biệt, một “liều thuốc” tinh thần mà mình vừa khám phá tại vuonhoatuoi.vn: “Blissful Bouquet – Bó Hoa Hạnh Phúc”. Ngay từ cái tên, mình đã cảm nhận được một nguồn năng lượng tích cực lan tỏa. Và khi tận mắt chiêm ngưỡng, mình biết rằng đây chính là “nàng thơ” mà mình đang tì...', N'Hoa phi yến xanh, hoa hồng trắng cồ, cẩm chướng đơn, lá trắc bách diệp', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-tuoi';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Hoa Sinh Nhât Bó Hoa Hồng Đỏ Sinh Nhật Độc Đáo', 'hoa-sinh-nhat-bo-hoa-hong-do-sinh-nhat-doc-dao', 'https://vuonhoatuoi.vn/wp-content/uploads/2024/01/Red-Rose-Tulip-Love-Black-scaled.webp', 700000, NULL, N'Hot', N'Bó Hoa Hồng Đỏ Sinh Nhật Độc Đáo là phiên bản kết hợp với giấy gói sắc màu xinh xắn, mang lại tone màu mới mẻ dành cho những ai yêu thích sự khác biệt nhưng vẫn ý nghĩa gửi trao yêu thương dành cho người nhận. Bật mí cho bạn rằng bạn có thể dành những yêu thương này cho bạn trai, bạn gái hay đồng nghiệp của mình đấy nha. Phiên bản Bó Hoa Hồng Đỏ Si...', N'Hoa thanh liễu hồng, hoa hồng phấn pastel, hoa cúc nút áo, giấy báo vintage', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-tuoi';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Bó Hoa Ly Khúc Giao Mùa', 'bo-hoa-ly-khuc-giao-mua', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/09/Bo-Hoa-Ly-Khuc-Giao-Mua.webp', 650000, NULL, N'Hot', N'Bó Hoa Ly Khúc Giao Mùa Được Thiết Kế Tại Vườn Hoa Tươi Trong nghệ thuật thiết kế hoa tươi, mỗi tác phẩm không chỉ là sự kết hợp của màu sắc hay hương thơm, mà còn là một câu chuyện, một thông điệp được gói ghém cẩn thận. Bó hoa ly “Khúc Giao Mùa” chính là một minh chứng hoàn hảo cho triết lý ấy. Lấy cảm hứng từ những khoảnh khắc chuyển giao tinh t...', N'Hoa hồng đỏ Ecuador 12 cành, hoa baby Hà Lan, lá đuôi chồn, giấy gói đen sang trọng', 1, GETDATE()
FROM categories WHERE slug = 'hoa-sinh-nhat';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Lily Julibee', 'lily-julibee', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/07/Bo-Hoa-Lily-Julibee.webp', 600000, 690000, N'Sale', N'Bó Hoa Lily Julibee Sinh Nhật Tặng Bạn Gái Có những món quà không cần nói nhiều vẫn khiến người nhận hiểu hết. Bó hoa lily julibee này được chúng mình thiết kế theo triết lý đó — mềm mại nhưng có chiều sâu, nhẹ nhàng nhưng không nhạt. Những cánh hồng juliet hồng đào xếp tầng như nhung, xen giữa những nụ lily hồng còn khép hờ chờ ngày bung nở, gợi l...', N'Hoa cúc mẫu đơn hồng, hoa hồng kem trứng, hoa cẩm tú cầu mini, nơ voan bồng bềnh', 1, GETDATE()
FROM categories WHERE slug = 'hoa-sinh-nhat';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Ohara Pastel Viences', 'ohara-pastel-viences', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/05/Pastel-Viences-1.webp', 750000, NULL, N'Mới', N'Trong ngôn ngữ của loài hoa, mỗi sắc thái đều kể một câu chuyện riêng. Nếu bạn đang tìm kiếm một “ngôn sứ” để thay lời muốn nói trong buổi hẹn hò quan trọng, Bó Hoa Hồng Ohara Pastel Viences từ Vườn Hoa Tươi chính là sự lựa chọn không thể tuyệt vời hơn. Không quá rực rỡ phô trương, Viences chinh phục trái tim đối phương bởi sự thanh tao, dịu dàng v...', N'Hoa hướng dương rực rỡ, hoa hồng vàng chùa, hoa hoàng anh, giấy gói craft mộc', 1, GETDATE()
FROM categories WHERE slug = 'hoa-sinh-nhat';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Ohara White And Pink Viency', 'ohara-white-and-pink-viency', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/05/Ohara-White-and-Pink-Viency-1.webp', 620000, NULL, NULL, N'rong thế giới của những loài hoa, nếu hồng đỏ tượng trưng cho một tình yêu nồng cháy thì sự kết hợp giữa hồng Ohara trắng và hồng lại mang đến một bản giao hưởng của sự dịu dàng, tinh tế và đầy chiều sâu . Bó hoa hồng Ohara White and Pink Viency không đơn thuần là một món quà, mà là một tác phẩm nghệ thuật được đội ngũ nghệ nhân tại Vườn Hoa Tươi c...', N'Hoa tulip hồng phấn, hoa thanh liễu trắng, cẩm chướng chùm, ruy băng in chữ', 1, GETDATE()
FROM categories WHERE slug = 'hoa-sinh-nhat';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Mây Trắng Bồng Bềnh', 'may-trang-bong-benh', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/04/Bo-Hoa-May-Trang-Bong-Benh.webp', 800000, NULL, N'Hot', N'Bó Hoa Mây Trắng Bồng Bềnh Tặng Người Thương Gói Trọn Bình Yên Gửi Người Ấy Có những ngày, tình yêu chẳng cần phải quá nồng nhiệt hay ồn ào, mà chỉ cần một chút dịu dàng, êm ái như những đám mây trắng lững lờ trôi trên bầu trời. Cảm giác được ở bên cạnh một người khiến trái tim mình thấy bình yên, nhẹ nhõm mới thật trân quý làm sao. Bạn có đang nhớ...', N'Hoa cẩm tú cầu xanh lam, hoa hồng trắng, hoa bi tím, thiệp chúc mừng sinh nhật', 1, GETDATE()
FROM categories WHERE slug = 'hoa-sinh-nhat';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Sắc Màu Tinh Tế', 'sac-mau-tinh-te', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/04/Gio-Hoa-Tuoi-Sac-Mau-Tinh-Te.webp', 1150000, NULL, N'Hot', N'Trong cuộc sống hiện đại đầy hối hả, việc tìm kiếm một món quà vừa đủ tinh tế để thể hiện tấm lòng, vừa đủ sang trọng để gây ấn tượng với người nhận không phải là điều dễ dàng. Hiểu được tâm tư đó của các bạn trẻ những người luôn đề cao cái gu thẩm mỹ và giá trị cảm xúc, Vườn Hoa Tươi mang đến siêu phẩm Giỏ Hoa Tươi Sắc Màu Tinh Tế . Đây không chỉ ...', N'Hoa thiên điểu, hoa hồng cam sa mạc, hoa đồng tiền đỏ, hoa lan mokara vàng, giỏ mây cao cấp', 1, GETDATE()
FROM categories WHERE slug = 'hoa-khai-truong';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Azure Dream Garden Basket', 'azure-dream-garden-basket', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/04/Gio-Hoa-Azure-Dream-Garden-Tang-Khai-Truong.webp', 1100000, 1265000, N'Sale', N'Chào những tâm hồn yêu hoa! Bạn đang loay hoay tìm một món quà “không đụng hàng” để tặng sinh nhật người yêu, hay đơn giản là muốn tạo một bất ngờ nhỏ cho cô bạn thân? Đừng để những lựa chọn cũ kỹ làm khó bạn. Hôm nay, hãy cùng nhà Vườn khám phá một siêu phẩm đang “làm mưa làm gió” tại tiệm: Azure Dream Garden Basket . Đây không chỉ là một giỏ hoa ...', N'Hoa hướng dương 10 bông, hoa hồng vàng, hoa cẩm tú cầu trắng, lá cọ trang trí', 1, GETDATE()
FROM categories WHERE slug = 'hoa-khai-truong';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Say Đắm Hồng', 'say-dam-hong', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/04/Gio-Hoa-Tuoi-Dam-Say-Hong.webp', 1250000, NULL, N'Mới', N'Sinh nhật là một dịp đặc biệt, đánh dấu khoảnh khắc một người thân yêu chào đời . Giữa vô vàn lựa chọn quà tặng, một giỏ hoa tươi thắm luôn mang một ý nghĩa đặc biệt, là cách tuyệt vời để gửi gắm tình cảm và những lời chúc tốt đẹp nhất . Nếu bạn đang tìm kiếm một món quà vừa sang trọng, vừa tinh tế lại đong đầy cảm xúc dành tặng phái đẹp, thì Giỏ H...', N'Hoa hồng đỏ Pháp, hoa lan vũ nữ vàng tươi, hoa mõm sói cam, kệ gỗ sang trọng', 1, GETDATE()
FROM categories WHERE slug = 'hoa-khai-truong';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Lily Sweety Pink', 'lily-sweety-pink', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/03/Gio-Hoa-Tuoi-Lily-Sweety-Pink.webp', 1120000, NULL, NULL, N'Nếu các bà đang tìm kiếm một giỏ hoa tươi đủ “sang” để tặng khai trương, đủ “tình” để hẹn hò và đủ “ấm” cho ngày sinh nhật, thì đây chính là câu trả lời . Không đơn thuần là một giỏ hoa tươi, Lily Sweety Pink là sự kết hợp khéo léo giữa nét cổ điển và hơi thở hiện đại. “Giải mã” sức hút từ các nàng hoa Lily Sweety Pink Tại Vườn Hoa Tươi , chúng mìn...', N'Hoa cúc mẫu đơn cam san hô, hoa hồng pastel, hoa cát tường xanh, bảng tên mica', 1, GETDATE()
FROM categories WHERE slug = 'hoa-khai-truong';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Sunny Shimmer', 'sunny-shimmer', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/04/gio-hoa-tuoi-Sunny-Shimmer.webp', 1300000, NULL, N'Hot', N'Giỏ hoa chúc mừng Sunny Shimmer từ Vườn Hoa Tươi chính là điểm nhấn hoàn hảo, mang theo nguồn năng lượng tích cực và lời chúc thành công rực rỡ đến người nhận. Giỏ Hoa Chúc Mừng Sunny Shimmer Vẻ Đẹp Rực Rỡ Từ Hoa Hồng Cam Shimmer Sức hút của “Sunny Shimmer” đến từ sự kết hợp khéo léo giữa các loại hoa mang tone màu cam – vàng – trắng rạng rỡ. Mỗi l...', N'Hoa đồng tiền đỏ may mắn, hoa hồng vàng ánh kim, lá trầu bà thanh xuân, lẵng hoa nghệ thuật', 1, GETDATE()
FROM categories WHERE slug = 'hoa-khai-truong';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Tulip Mix Lam Tinh', 'tulip-mix-lam-tinh', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/08/Tulip-Lam-Tinh.webp', 780000, NULL, N'Hot', N'Có những buổi chiều anh ngồi nhìn cô ấy bận rộn, và chợt nhận ra mình chưa nói lời yêu đủ nhiều. Không cần dịp đặc biệt, không cần lý do lớn lao. Đôi khi một bó hoa thôi cũng đủ để nói: “Anh thấy em, và anh trân trọng em.” Bó hoa Tulip phối Lam Tinh ra đời từ cảm xúc bình dị nhưng chân thành đó. Gam màu mềm mại của tulip hoà cùng sắc xanh lam tinh ...', N'10 cành hoa Tulip trắng Hà Lan nhập khẩu, lá bạc, giấy gói xi mờ cao cấp, nơ lụa trắng', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-tulip';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Muse Tulip Rose Pink', 'muse-tulip-rose-pink', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/03/Tulip-Rose-Pink.webp', 730000, 839499, N'Sale', N'Trong thế giới của những loài hoa, sự kết hợp giữa Tulip và Hoa Hồng luôn mang đến một sức hút khó cưỡng. Nếu bạn đang tìm kiếm một món quà tinh tế, sang trọng nhưng vẫn tràn đầy sự lãng mạn để dành tặng “nàng thơ” của mình, thì bó hoa Muse Tulip Rose Pink chính là câu trả lời hoàn hảo nhất. Hãy cùng Vườn Hoa Tươi khám phá lý do tại sao mẫu hoa này...', N'12 cành hoa Tulip hồng pastel, hoa cúc tana điểm xuyết, giấy lụa Hàn Quốc mềm mại', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-tulip';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Bó Hoa Đẹp Tặng Sinh Nhật Bạn Gái', 'bo-hoa-dep-tang-sinh-nhat-ban-gai', 'https://vuonhoatuoi.vn/wp-content/uploads/2024/03/Bo-Hoa-Tuoi-Ohara-Tulip-Mix-Yellow.webp', 880000, NULL, N'Mới', N'Với Bó Hoa Đẹp Tặng Sinh Nhật Bạn Gái đẹp tặng sinh nhật bạn gái được lấy cảm hứng từ hoa hồng kem dâu, hoa cẩm chướng nâu và hoa cúc rosy, chúng ta dễ dàng mang đến niềm vui và sự ngọt ngào cho người nhận. Hãy truy cập vào website của shop hoa tươi Vườn Hoa Tươi ngay hôm nay để khám phá thêm nhiều sản phẩm hoa tươi độc đáo và đặt hàng để tạo nên m...', N'10 cành hoa Tulip vàng hoàng gia, lá chanh nhập, nơ ruy băng nhung sang trọng', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-tulip';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Hydra Blue and Tulip White', 'hydra-blue-and-tulip-white', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/04/Hydra-Blue-and-Tulip-White.webp', 750000, NULL, NULL, N'Giữa nhịp sống hối hả và xô bồ, đôi khi một chút dịu dàng từ thiên nhiên lại là liều thuốc chữa lành tuyệt vời nhất cho tâm hồn. Nếu bạn đang tìm kiếm một món quà không chỉ mang vẻ đẹp lộng lẫy mà còn gói trọn sự tinh tế, thanh bình để dành tặng cho người con gái mình thương yêu, thì Bó hoa cẩm tú cầu phối tulip Hydra Blue and Tulip White chính là ...', N'15 cành hoa Tulip tím mộng mơ, hoa baby trắng, giấy gói phong cách tối giản Bắc Âu', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-tulip';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Tulip Pure Touch', 'tulip-pure-touch', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/03/Tulip-Pure-Touch.webp', 930000, NULL, N'Hot', N'Bạn đang tìm kiếm một thiết kế hoa tươi không quá phô trương nhưng đủ sức làm “lụi tim” người nhận ngay từ ánh nhìn đầu tiên? Bó hoa tươi Tulip Pure Touch mang âm hưởng Hàn Quốc hiện đại từ Vườn Hoa Tươi chính là một tác phẩm nghệ thuật đong đầy sự tinh tế, thanh lịch và thuần khiết. Đây không chỉ là hoa, mà là “cú chạm” nhẹ nhàng mang theo những t...', N'10 cành hoa Tulip cam cá hồi, lá khuynh diệp, giấy bọc chống thấm, thiệp thiết kế', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-tulip';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Giỏ Hoa Tươi Mừng Khai Trương Đồng Tiền Xinh', 'gio-hoa-tuoi-mung-khai-truong-tiem-nail', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/03/Gio-Hoa-Tuoi-Mung-Khai-Truong-Dong-Tien-Xinh-2.webp', 680000, NULL, N'Hot', N'Ngày khai trương đánh dấu bước khởi đầu đầy hứa hẹn và không gì tuyệt vời hơn việc chào đón khách hàng, đối tác bằng Giỏ Hoa Tươi Mừng Khai Trương Tiệm Nail – một món quà thay lời chúc thành công rực rỡ. Giỏ hoa là sự kết hợp tinh tế giữa những bông đồng tiền tươi thắm, khoe sắc rực rỡ, mang ý nghĩa thịnh vượng, may mắn. Mỗi cành hoa được tuyển chọ...', N'Giỏ mây tự nhiên, hoa hồng Spirit, hoa cát tường xoăn, hoa cúc calimero, lá bạc', 1, GETDATE()
FROM categories WHERE slug = 'gio-hoa-tuoi';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Giỏ Hoa Tươi Pastel Angel', 'gio-hoa-tuoi-sinh-nhat-pastel-angel', 'https://vuonhoatuoi.vn/wp-content/uploads/2025/04/Gio-Hoa-Tuoi-Sinh-Nhat-Pastel-Angel-png.webp', 630000, 724500, N'Sale', N'Sự giao thoa giữa sắc hồng pastel dịu dàng của hoa hồng kem dâu và vẻ đẹp kiêu sa của cúc mẫu đơn nhập khẩu Hà Lan đã tạo nên một giỏ hoa mang vẻ đẹp vừa lãng mạn, vừa sang trọng. Điểm xuyết thêm sắc vàng tươi tắn của hoa đồng tiền, giỏ hoa càng thêm phần rạng rỡ và tràn đầy sức sống, giỏ hoa hồng tặng sinh nhật càng thêm phần rạng rỡ và tràn đầy s...', N'Giỏ tre đan thủ công, hoa hướng dương, hoa hồng vàng bơ, hoa baby, nơ ruy băng', 1, GETDATE()
FROM categories WHERE slug = 'gio-hoa-tuoi';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Giỏ Hoa Đẹp Mừng Sinh Nhật Mẹ Ngọt Ngào', 'gio-hoa-dep-mung-sinh-nhat-me-ngot-ngao', 'https://vuonhoatuoi.vn/wp-content/uploads/2024/01/Gio-Hoa-Dep-Mung-Sinh-Nhat-Me-Ngot-Ngao.webp', 780000, NULL, N'Mới', N'Có những lời yêu thương cứ mãi nằm trong lòng, không biết nói thế nào cho vừa. Đặc biệt là với mẹ, người đã quen với việc cho đi mà chẳng bao giờ chờ nhận lại. Sinh nhật mẹ năm nay, thay vì một câu chúc đơn giản, chúng mình muốn gửi đến bạn một giỏ hoa được chọn lựa kỹ càng, như cách bạn trân trọng từng ngày được ở bên mẹ. Giỏ hoa này được cắm tron...', N'Giỏ da cao cấp quai xách, hoa cúc mẫu đơn hồng, hoa cẩm chướng kem, hoa thanh liễu', 1, GETDATE()
FROM categories WHERE slug = 'gio-hoa-tuoi';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Giỏ Hoa Tươi Blissful', 'gio-hoa-hong-dep-gau-bong-xinh-tang-sinh-nhat', 'https://vuonhoatuoi.vn/wp-content/uploads/2024/02/gio-hoa-tuoi-blissful.webp', 650000, NULL, NULL, N'Nếu bạn đang tìm kiếm một sản phẩm giỏ hoa tươi khác biệt thì mẫu Giỏ Hoa Tươi Blissful Xinh Tặng Sinh Nhật sẽ là một sản phẩm phù hợp cho các dịp sinh nhật của bạn thân hay đồng nghiệp trong công ty. Hãy khám phá cùng tiệm hoa tươi chúng mình mẫu giỏ hoa đẹp này nhé bạn Phiên Bản Giỏ Hoa Tươi Blissful Sự kết hợp đáng yêu giữa Gấu Bông và giỏ hoa c...', N'Giỏ gỗ thông vintage, hoa hồng đỏ kem, hoa cúc tana mộc, cành khô trang trí', 1, GETDATE()
FROM categories WHERE slug = 'gio-hoa-tuoi';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Florentine Grace', 'florentine-grace', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/02/Gio-Hoa-Khai-Truong-Florentine-Grace-Vuon-Hoa-Tuoi-png.webp', 830000, NULL, N'Hot', N'Khởi Đầu Hồng Phát Cùng Giỏ Hoa Khai Trương Florentine Grace Tại Vườn Hoa Tươi Lễ khai trương không chỉ là một nghi thức cắt băng khánh thành, mà còn là cột mốc đánh dấu sự khởi đầu của một hành trình mới đầy khát vọng. Trong ngày trọng đại này, một lẵng hoa tươi thắm không đơn thuần là món đồ trang trí, mà chính là “đại sứ” mang theo thông điệp ch...', N'Giỏ hoa để bàn cao cấp, hoa hồng sen, hoa tú cầu tím khói, lá bạc tùng nho', 1, GETDATE()
FROM categories WHERE slug = 'gio-hoa-tuoi';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Tốt Nghiệp Vang Danh', 'bo-hoa-huong-duong-mom-soi-tot-nghiep', 'https://vuonhoatuoi.vn/wp-content/uploads/2021/11/Bo-Hoa-Tot-Nghiep-Vang-Danh.webp', 480000, NULL, N'Hot', N'Có những ngày chúng mình nhớ mãi không quên. Ngày cầm tấm bằng trên tay, bước ra khỏi giảng đường lần cuối, ngoảnh lại nhìn những năm tháng đã qua với đủ vui buồn, mệt mỏi và cả những đêm thức trắng. Và trong khoảnh khắc đó, điều ý nghĩa nhất không phải là tấm bằng, mà là người bạn thân đứng ngay bên cạnh, trao cho bạn một bó hoa và nói: “Tớ tự hào...', N'3 cành hoa hướng dương to, hoa baby trắng, lá bạc, giấy gói craft vàng nhạt', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-huong-duong';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Bó hoa Hướng Dương Funny Sunshine', 'bo-hoa-huong-duong-cat-tuong-xanh', 'https://vuonhoatuoi.vn/wp-content/uploads/2024/08/Bo-Hoa-Huong-Duong-Tot-Nghiep-Funny-Sunshine-Vuon-Hoa-Tuoi.webp', 430000, 494499, N'Sale', N'Ngày tốt nghiệp hay lễ vinh danh là cột mốc quan trọng đánh dấu sự nỗ lực và trưởng thành. Bó hoa hướng dương Funny Sunshine từ Vườn Hoa Tươi được thiết kế để trở thành tâm điểm của sự chú ý, mang theo nguồn năng lượng tích cực và thông điệp về một tương lai tươi sáng phía trước. Với tone màu vàng chủ đạo kết hợp cùng giấy gói Draft nâu mộc mạc, đâ...', N'5 cành hoa hướng dương Đà Lạt, hoa thạch thảo tím, giấy gói đen viền vàng sang trọng', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-huong-duong';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Sunny Moment Hoa Tặng Tốt Nghiệp', 'bo-hoa-huong-duong-tot-nghiep-tang-nam', 'https://vuonhoatuoi.vn/wp-content/uploads/2022/09/Sunny-Moment-png.webp', 580000, NULL, N'Mới', N'Đã qua rồi cái thời đi dự lễ tốt nghiệp là “auto” mua một bó hoa hướng dương đơn thuần. Dù hướng dương vẫn là “quốc dân”, nhưng nếu bạn muốn món quà của mình nổi bật giữa rừng áo cử nhân và mang một thông điệp sâu sắc hơn về sự nghiệp, tài lộc thì Sunny Moment chính là “chân ái” mà Vườn Hoa Tươi muốn giới thiệu đến bạn hôm nay. Khi lựa chọn Bó Hoa...', N'7 cành hoa hướng dương rực rỡ, hoa cúc tana, hoa hoàng anh, gấu tốt nghiệp mini', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-huong-duong';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Bó Hoa Tốt Nghiệp Hành Trình Nổ Lực', 'bo-hoa-tot-nghiep-hanh-trinh-no-luc', 'https://vuonhoatuoi.vn/wp-content/uploads/2024/07/Bo-Hoa-Tot-Nghiep-Hanh-Trinh-No-Luc-1-png.webp', 450000, NULL, NULL, N'Dành tặng hoa hướng dương với phiên bản Bó Hoa Tốt Nghiệp Hành Trình Nổ Lực cho người bạn thân thương của mình khi kết thúc hành trình đại học, cao học là một sự lựa chọn hoàn hảo đó bạn nha. Bó hoa được bó bằng phong cách hiện đại, sáng tạo và phối màu phù hợp nếu bạn muốn một bó hoa có thể gửi tặng cho cả nam hay nữ. Cùng Tiệm Hoa Tươi...', N'10 cành hoa hướng dương đại đóa, lá chanh, hoa sao biển vàng, ruy băng đỏ', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-huong-duong';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Bó Hoa Hướng Dương Sunset Pinky Tặng Tốt Nghiệp', 'bo-hoa-huong-duong-5-bong-xinh-tuoi', 'https://vuonhoatuoi.vn/wp-content/uploads/2022/02/Bo-Hoa-Huong-Duong-Sunset-Pinky-png.webp', 630000, NULL, N'Hot', N'Chào mừng bạn đến với Phiên bản Sunset Pinky Tặng Tốt Nghiệp được làm từ những bông hoa Hướng Dương Rực Rỡ Phối Cùng Hoa Cẩm Chương Tone Màu Pastel Nhập Dịu Dàng Mùa tốt nghiệp đang ùa về trong tiếng ve râm ran, mang theo những cảm xúc bồi hồi của sự chia ly và niềm háo hức trước những chân trời mới . Giữa khoảnh khắc rạng rỡ ấy, bạn đang tìm kiếm ...', N'Bó hoa hướng dương mix hoa hồng vàng, hoa cẩm chướng xanh bơ, giấy lụa phong cách Hàn', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-huong-duong';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Nắng Mai', 'nang-mai', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/03/Bo-Hoa-Tuoi-Nang-Mai-Vuon-Hoa-Tuoi.webp', 580000, NULL, N'Hot', N'Có những ngày chúng ta cần một chút ánh sáng dịu dàng để khởi đầu những điều mới mẻ. Lấy cảm hứng từ những tia nắng ấm áp và trong trẻo của buổi sớm, Vườn Hoa Tươi đã thiết kế nên bó hoa tươi Nắng Mai . Không rực rỡ chói lóa, thiết kế này mang nét đẹp ngọt ngào, bay bổng, tựa như một lời chúc bình an và đầy ắp năng lượng gửi đến những người thân yê...', N'Bó 20 cành hồng đỏ Ohara thơm ngát, lá bạc dollar, giấy bọc đen huyền bí, nơ đỏ nhung', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-hong';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Sweet Muse', 'bo-hoa-sinh-nhat-dep-cun-hong-kem', 'https://vuonhoatuoi.vn/wp-content/uploads/2024/02/bo-hoa-hong-Sweet-Muse.webp', 530000, 609500, N'Sale', N'Dành tặng cho người bạn gái bạn thân thương một Bó Hoa Sinh Nhật Đẹp Sweet Muse cùng màu sẽ tạo nên sự bất ngờ so với các sản phẩm trước đó mà bạn tặng đấy nha. Hoa tươi phối cùng một chú gấu bông xinh xắn sẽ làm cho buổi sinh nhật của bạn bè thân yêu bạn nhận được những phút giây tuyệt vời. Cùng tiệm hoa đặt hoa online Vườn Hoa Tươi Quận 3 xin đượ...', N'Bó hoa hồng kem dâu Juliet, hoa baby trắng, giấy màng ngọc trai sang trọng', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-hong';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Flower Rose of Hope', 'flower-rose-of-hope', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/01/Hoa-Bo-Sinh-Nhat-Rose-Of-Hope-2026-Vuon-Hoa-Tuoi-png.webp', 680000, NULL, N'Mới', N'Flower Rose of Hope Món Quà Thay Lời Muốn Nói Sinh nhật, hẹn hò hay tỏ tình, mỗi khoảnh khắc đặc biệt ấy đều cần một “chất xúc tác” để cảm xúc thăng hoa, và không có gì hoàn hảo hơn một đóa hoa tươi thắm. Nếu bạn đang tìm kiếm một món quà đủ tinh tế, đủ lãng mạn để gửi gắm trọn vẹn tình cảm, thì bó hoa Flower Rose of Hope chính là lựa chọn dành cho...', N'Bó hoa hồng phấn pastel 18 cành, hoa cát tường trắng, giấy lụa hồng pastel dịu dàng', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-hong';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Thanh Xuân', 'thanh-xuan', 'https://vuonhoatuoi.vn/wp-content/uploads/2026/03/Bo-Hoa-Hong-Thanh-Xuan-Tang-Sinh-Nhat-Vuon-Hoa-Tuoi.webp', 550000, NULL, NULL, N'Hoa Bó Thanh Xuân Gửi Yêu Thương: Gói Trọn Tình Cảm Chân Thành Trong những năm tháng thanh xuân rực rỡ, mỗi cuộc gặp gỡ đều là một cơ duyên, và mỗi món quà trao đi đều mang theo một câu chuyện riêng . Một bó hoa chúc mừng sinh nhật hay một món quà bất ngờ trong buổi hẹn hò không chỉ là vật phẩm, mà còn là lời chúc phúc, một thông điệp yêu thương đư...', N'Bó hoa hồng cam Spirit nhập khẩu, hoa thanh liễu vàng, giấy gói cam đất thời thượng', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-hong';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Bó Hoa Hồng Sinh Nhật Ấm Áp', 'bo-hoa-hong-sinh-nhat-am-ap', 'https://vuonhoatuoi.vn/wp-content/uploads/2024/01/Bo-Hoa-Hong-Sinh-Nhat-Am-Ap.webp', 730000, NULL, N'Hot', N'Phiên Bản Bó Hoa Hồng Sinh Nhật Ấm Áp thường là sự lựa chọn thú vị và đáng yêu dành cho các bạn đang muốn gửi trao đến cho người nhận sự hài hoà từ hoa tươi và giấy gói. Phong cách hiện đại nhưng vẫn nêu bật được từng cá tính của hoa hồng, hoa mỏm sói và hoa cát tường bạn nhé. Hãy ghé thăm cửa hàng đặt hoa online của chúng mình để khám phá và lên k...', N'Bó hoa hồng trắng tinh khôi mix cúc tana và lá bạc, phong cách thuần khiết lãng mạn', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-hong';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Bó Hoa Cúc Mẫu Đơn Nâu', 'bo-hoa-cuc-mau-don-nau-tang-sep-2411', 'https://vuonhoatuoi.vn/wp-content/uploads/2022/11/Bo-Hoa-Cuc-Mau-Don-Nau-Tang-Sep-Sang-Trong-png.webp', 890000, NULL, N'Hot', N'Việc chọn hoa tặng sếp luôn là một “bài toán” thú vị, đúng không nào? Chúng mình luôn muốn một món quà vừa đủ trang trọng, tinh tế, thể hiện sự tôn trọng, nhưng lại không quá phô trương hay “sến”. Nếu bạn cũng đang đau đầu tìm kiếm một lựa chọn “chuẩn không cần chỉnh”, thì Bó Hoa Cúc Mẫu Đơn Nâu từ Vườn Hoa Tươi chính là lời giải đáp hoàn hảo. Bó H...', N'3 bông cúc mẫu đơn xanh ngọc khổng lồ, hoa hồng trắng, lá bạc, giấy gói xanh pastel', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-cuc-mau-don';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Bó Hoa Cúc Mẫu Đơn Xanh Dương Amata', 'bo-hoa-cuc-mau-don-xanh-duong-5-happy-boss', 'https://vuonhoatuoi.vn/wp-content/uploads/2022/05/Bo-Hoa-Cuc-Mau-Don-Xanh-Duong-Amata-png.webp', 840000, 965999, N'Sale', N'Bó hoa cúc mẫu đơn xanh dương là sự kết hợp hoàn hảo giữa vẻ đẹp tinh tế và ý nghĩa sâu sắc, là món quà tặng sinh nhật tuyệt vời dành cho sếp của bạn. Những bông hoa cúc mẫu đơn xanh dương tượng trưng cho sự tin tưởng, lòng kính trọng và sự ngưỡng mộ, thể hiện tình cảm chân thành và sự biết ơn của bạn đối với người lãnh đạo. Bó hoa được thiết kế tỉ...', N'1 bông cúc mẫu đơn hồng phấn, hoa hồng dâu, hoa baby, hoa sao tím, giấy lụa kiêu sa', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-cuc-mau-don';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Bó Hoa Cúc Mẫu Đơn Rowena Sweet', 'bo-hoa-cuc-mau-don-rowena-sweet', 'https://vuonhoatuoi.vn/wp-content/uploads/2025/06/bo-hoa-sinh-nhat-2808-scaled.webp', 990000, NULL, N'Mới', N'Bạn đã bao giờ cảm thấy khó khăn khi chọn một bó hoa ưng ý? Giữa muôn vàn sắc màu và kiểu dáng, làm sao để tìm được bó hoa nói lên đúng cảm xúc và phong cách của người nhận? Đừng lo lắng, Bó Hoa Cúc Mẫu Đơn Rowena Sweet từ Shop hoa tươi Vuontuoi.vn sẽ giúp bạn giải quyết bài toán này. Với sự kết hợp độc đáo giữa vẻ đẹp thanh lịch của cúc mẫu đơn và...', N'3 bông cúc mẫu đơn tím hoàng gia, hoa phi yến trắng, lá khuynh diệp, ruy băng kim tuyến', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-cuc-mau-don';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Bó Hoa Sinh Nhật Cúc Mẫu Đơn Hồng Victor', 'bo-hoa-sinh-nhat-cuc-mau-don-hong-victor', 'https://vuonhoatuoi.vn/wp-content/uploads/2025/06/bo-hoa-sinh-nhat-2807-scaled.webp', 860000, NULL, NULL, N'Đừng bỏ qua Bó Hoa Sinh Nhật Cúc Mẫu Đơn Hồng Victor Delight Blue từ Shop hoa tươi Vuonhoatuoi.vn nhé! Đây không chỉ là một bó hoa, mà còn là cả một câu chuyện về sự tinh tế và cá tính, cực kỳ phù hợp để bạn “ghi điểm” với những người đặc biệt. Bó Hoa Sinh Nhật Cúc Mẫu Đơn Hồng Victor có gì mà “hot” đến vậy? Cúc Mẫu Đơn Xanh: Nghe tên thôi đã thấy ...', N'Cúc mẫu đơn cam san hô kết hợp hoa hồng sa mạc và hoa mõm sói, giấy xi mờ cao cấp', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-cuc-mau-don';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Sweet Surprise', 'sweet-surprise', 'https://vuonhoatuoi.vn/wp-content/uploads/2025/03/z6403949225757_c5c98eb5215bf6a9435c5ede7801ef9c.webp', 1040000, NULL, N'Hot', N'Chào những người yêu hoa của Vườn Hoa Út Tôi! Hôm nay, chúng tôi muốn chia sẻ với bạn câu chuyện đầy cảm hứng đằng sau một trong những “tân binh” được yêu thích nhất tại vườn: bó hoa “Sweet Surprise”. Cái tên đã nói lên tất cả, nhưng điều gì đã tạo nên sự kết hợp ngọt ngào và bất ngờ này? Hãy cùng khám phá nhé! Nguồn Cảm Hứng Từ Vẻ Đẹp Tinh Tế Tron...', N'5 bông cúc mẫu đơn mix nhiều màu sắc rực rỡ, hoa baby Hà Lan bồng bềnh', 1, GETDATE()
FROM categories WHERE slug = 'bo-hoa-cuc-mau-don';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Hoa bó 8 tháng 3 Timeless Petals', 'hoa-bo-8-thang-3-timeless-petals', 'https://vuonhoatuoi.vn/wp-content/uploads/2025/02/8hoa-8-thang-3-.webp', 950000, NULL, N'Hot', N'Phiên bản Hoa bó 8 tháng 3 Timeless Petals sẽ cùng bạn gửi trao yêu thương đến cho những ngừoi con gái trong ngày lễ đặc biệt quan trọng trong năm này! Xem thêm về: Các bộ sưu tập hoa 8 tháng 3 dành cho người thân thương bạn nha! 5 lý do để đặt hoa 8/3 tại Vuonhoatuoi.vn: 1. Hoa Tươi Đảm Bảo: Vuonhoatuoi.vn cam kết cung cấp hoa tươi mới nhất, được ...', N'Bó hoa cưới Tulip trắng tinh khôi kết hợp hoa linh lan, thân bó ruy băng lụa ngọc trai', 1, GETDATE()
FROM categories WHERE slug = 'hoa-cam-tay-co-dau';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Bó hoa cầm tay cô dâu hoa baby trắng', 'bo-hoa-cam-tay-co-dau-hoa-baby-trang', 'https://vuonhoatuoi.vn/wp-content/uploads/2021/03/bo-hoa-cam-tay-baby-trang.webp', 900000, 1034999, N'Sale', N'Dành tặng Bó hoa cầm tay cô dâu hoa baby trắng là một trong những món quà mà bất cứ cô dâu nào cũng mong muốn nhận được trong ngày trọng đại của bản thân. Cùng Vườn Hoa Tươi website đặt hoa trực tuyến khám phá chi tiết bạn nha Sản phẩm: Bó hoa cầm tay cô dâu hoa baby trắng Vườn Hoa Tươi đặt hoa online tại tphcm , phục vụ nhu cầu của bạn và làm hài ...', N'Bó hoa cưới hoa hồng trắng Ohara, hoa baby trắng, cuống đính hạt cườm trang nhã', 1, GETDATE()
FROM categories WHERE slug = 'hoa-cam-tay-co-dau';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Bó Hoa Cưới Hồng Sen Ngọt Ngào', 'bo-hoa-cuoi-hong-sen-ngot-ngao', 'https://vuonhoatuoi.vn/wp-content/uploads/2022/11/Bó-Hoa-Cưới-Hồng-Sen-Dễ-Thương.webp', 1050000, NULL, N'Mới', N'Phiên Bản: Bó Hoa Cưới Hồng Sen Ngọt Ngào Dịch Vụ Kèm Theo: Vườn Hoa Tươi bảo hành hoa tươi tối thiểu 03 ngày và cao hơn tuỳ loại hoa. Miễn Phí Thiệp, Decal và nội dung theo yêu cầu của bạn Nhận thanh toán bằng các hình thức Vnpay, Momo và các cổng thông tin khác tại cửa hàng. Tư vấn miễn phí và thiết kế mẫu riêng cho nhu cầu của bạn. Giá trên chưa...', N'Bó hoa cưới cầm tay hoa sen hồng tân cổ điển, đài sen xanh, ruy băng lụa truyền thống', 1, GETDATE()
FROM categories WHERE slug = 'hoa-cam-tay-co-dau';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Bó Hoa Cưới Hồng Baby Trắng Tinh Khôi', 'bo-hoa-cuoi-hong-baby-trang-tinh-khoi', 'https://vuonhoatuoi.vn/wp-content/uploads/2022/06/Bó-hoa-cưới-hồng-trắng-02.webp', 920000, NULL, NULL, N'Phiên Bản: Bó Hoa Cưới Hồng Baby Trắng Dịch Vụ Kèm Theo: Vườn Hoa Tươi bảo hành hoa tươi tối thiểu 03 ngày và cao hơn tuỳ loại hoa. Miễn Phí Thiệp, Decal và nội dung theo yêu cầu của bạn Nhận thanh toán bằng các hình thức Vnpay, Momo và các cổng thông tin khác tại cửa hàng. Tư vấn miễn phí và thiết kế mẫu riêng cho nhu cầu của bạn. Giá trên chưa ba...', N'Bó hoa cưới Rum trắng nhập khẩu (Calla Lily), phong cách tối giản thanh lịch hiện đại', 1, GETDATE()
FROM categories WHERE slug = 'hoa-cam-tay-co-dau';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Bó Hoa Cưới Thiên Điểu Trọng Đại Sang Trọng', 'bo-hoa-cuoi-thien-dieu-trong-dai-sang-trong', 'https://vuonhoatuoi.vn/wp-content/uploads/2022/06/Bó-Hoa-Cưới-Thiên-Diểu.webp', 1100000, NULL, N'Hot', N'Phiên Bản: Bó Hoa Cưới Thiên Điểu Dịch Vụ Kèm Theo: Vườn Hoa Tươi bảo hành hoa tươi tối thiểu 03 ngày và cao hơn tuỳ loại hoa. Miễn Phí Thiệp, Decal và nội dung theo yêu cầu của bạn Nhận thanh toán bằng các hình thức Vnpay, Momo và các cổng thông tin khác tại cửa hàng. Tư vấn miễn phí và thiết kế mẫu riêng cho nhu cầu của bạn. Giá trên chưa bao gồ...', N'Bó hoa cưới cầm tay hoa baby trắng tinh khiết, bồng bềnh tựa mây trời', 1, GETDATE()
FROM categories WHERE slug = 'hoa-cam-tay-co-dau';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Vòng Hoa Chia Buồn Lan Trắng Tinh Tế', 'vong-hoa-chia-buon-lan-trang-tinh-te', 'https://vuonhoatuoi.vn/wp-content/uploads/2023/01/24.webp', 1250000, NULL, N'Hot', N'Vòng Hoa Chia Buồn Lan Trắng Tinh Tế từ hoa lan trắng là món quà đẹp và ý nghĩa để gửi tới người thân, bạn bè, đồng nghiệp và đối tác trong những buổi tang lễ, đám tang hoặc lễ tưởng niệm. Với sự kết hợp tinh tế của các loài hoa lan trắng, vòng hoa chia buồn trở thành một tác phẩm nghệ thuật đầy cảm xúc và tinh tế. Màu trắng tượng trưng cho sự tron...', N'Kệ hoa chia buồn 2 tầng hoa cúc trắng, hoa lan thái trắng, hoa ly trắng trang nghiêm', 1, GETDATE()
FROM categories WHERE slug = 'hoa-chia-buon';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Vòng Hoa Chia Buồn Trắng Hồng CB04', 'vong-hoa-chia-buon-trang-hong-cb04', 'https://vuonhoatuoi.vn/wp-content/uploads/2022/09/Vòng-Hoa-Chia-Buồng-Kem-Dâu.webp', 1200000, 1380000, N'Sale', N'Phiên Bản: Vòng Hoa Chia Buồn Trắng Hồng CB04 Dịch Vụ Kèm Theo: Vườn Hoa Tươi bảo hành hoa tươi tối thiểu 03 ngày và cao hơn tuỳ loại hoa. Miễn Phí Thiệp, Decal và nội dung theo yêu cầu của bạn Nhận thanh toán bằng các hình thức Vnpay, Momo và các cổng thông tin khác tại cửa hàng. Tư vấn miễn phí và thiết kế mẫu riêng cho nhu cầu của bạn. Giá trên ...', N'Kệ hoa kính viếng hoa lan hồ điệp tím phối hoa hồng trắng và hoa cẩm chướng', 1, GETDATE()
FROM categories WHERE slug = 'hoa-chia-buon';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Vòng Hoa Chia Buồn Hồng Trắng 2', 'vong-hoa-chia-buon-hong-trang-2', 'https://vuonhoatuoi.vn/wp-content/uploads/2022/09/Vòng-Hoa-Chia-Buồn-Hồng-Trắng-2.webp', 1350000, NULL, N'Mới', N'Phiên Bản: Vòng Hoa Chia Buồn Hồng Trắng 2 Dịch Vụ Kèm Theo: Vườn Hoa Tươi bảo hành hoa tươi tối thiểu 03 ngày và cao hơn tuỳ loại hoa. Miễn Phí Thiệp, Decal và nội dung theo yêu cầu của bạn Nhận thanh toán bằng các hình thức Vnpay, Momo và các cổng thông tin khác tại cửa hàng. Tư vấn miễn phí và thiết kế mẫu riêng cho nhu cầu của bạn. Giá trên chư...', N'Vòng hoa tang lễ truyền thống hoa cúc vàng, hoa đồng tiền vàng và lá cọ phụ kiện', 1, GETDATE()
FROM categories WHERE slug = 'hoa-chia-buon';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Vòng Hoa Chia Buồn An Nhiên 01', 'vong-hoa-chia-buon-an-nhien-01', 'https://vuonhoatuoi.vn/wp-content/uploads/2022/08/Vong-Hoa-Chia-Buon_DenTrang_MS01_32.webp', 1220000, NULL, NULL, N'Phiên Bản: Vòng Hoa Chia Buồn An Nhiên 01 Dịch Vụ Kèm Theo: Vườn Hoa Tươi bảo hành hoa tươi tối thiểu 03 ngày và cao hơn tuỳ loại hoa. Miễn Phí Thiệp, Decal và nội dung theo yêu cầu của bạn Nhận thanh toán bằng các hình thức Vnpay, Momo và các cổng thông tin khác tại cửa hàng. Tư vấn miễn phí và thiết kế mẫu riêng cho nhu cầu của bạn. Giá trên chưa...', N'Lẵng hoa chia buồn để bàn hoa cúc mẫu đơn trắng, hoa lily trắng và lá thông xanh', 1, GETDATE()
FROM categories WHERE slug = 'hoa-chia-buon';

INSERT INTO products (category_id, name, slug, image_url, price, old_price, badge_tag, description, composition, is_active, created_at)
SELECT id, N'Giỏ Hoa Kỷ Niệm Tone Trắng Ghi Nhớ Yêu Thương', 'gio-hoa-ky-niem-tone-trang', 'https://vuonhoatuoi.vn/wp-content/uploads/2022/04/z3337036573986_2124e06adee6459cb9483b69a99af587.webp', 1400000, NULL, N'Hot', N'Phiên Bản: Giỏ Hoa Kỷ Niệm Tone Trắng Dịch Vụ Kèm Theo: Vườn Hoa Tươi bảo hành hoa tươi tối thiểu 03 ngày và cao hơn tuỳ loại hoa. Miễn Phí Thiệp, Decal và nội dung theo yêu cầu của bạn Nhận thanh toán bằng các hình thức Vnpay, Momo và các cổng thông tin khác tại cửa hàng. Tư vấn miễn phí và thiết kế mẫu riêng cho nhu cầu của bạn. Giá trên chưa bao...', N'Kệ hoa chia buồn phong cách hiện đại hoa lan trắng, hoa mõm sói trắng, dải băng viếng', 1, GETDATE()
FROM categories WHERE slug = 'hoa-chia-buon';
GO

SELECT COUNT(*) AS total_categories FROM categories;
SELECT COUNT(*) AS total_products FROM products;
GO

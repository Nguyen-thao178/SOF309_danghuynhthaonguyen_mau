# AI_EVIDENCE.md — Test Plan (Y2) & Minh chứng 5 Giai đoạn AI (Y6)

## Phần 1: Test Plan Ngắn gọn (Y2)
- **Phạm vi kiểm thử:** Mục tiêu là phát hiện sai lệch so với BUSINESS_RULES ở `AuthService`, `ClinicService`, `BillingService` (JUnit 5); `LoginServlet`, `RegisterServlet`, `LogoutServlet`, `ServiceServlet` (TestNG + Mockito); Luồng E2E `login.jsp`, `register.jsp`, `services.jsp` (Selenium POM).
- **Môi trường:** Java 17, Maven 3.9+, Embedded Tomcat 10.1, Chrome headless trên CI. Máy cục bộ dùng JDK 27, Maven 3.10, Edge 159 headless. JUnit và TestNG reset CSV, UI tạo mã và tài khoản từ UUID.
- **Tiêu chí hoàn thành:** Đạt ≥ 28 Test Case, chạy xanh trên GitHub Actions, báo cáo đầy đủ các bug phát hiện được so với `BUSINESS_RULES.md`. Pass khi mọi kiểm tra khớp, Fail khi có sai lệch. Kết quả cục bộ 30 Pass, 3 Fail. Chưa đạt tiêu chí xanh.

---

## Phần 2: Minh chứng 5 Giai đoạn Sử dụng AI (Y6)

### Giai đoạn 1: Phân tích `BUSINESS_RULES.md` & Thiết kế Test Case
- **Prompt đã dùng:** Đọc kĩ BUSINESS_RULES và README trước khi thực hiện
- **Kết quả AI & Hiệu chỉnh của sinh viên:** Nạp đặc tả theo mã BR, đối chiếu README. Chọn phân vùng tài khoản, biên mật khẩu 5/6 và trường hợp tổng vượt ngưỡng nhưng sau giảm lại dưới ngưỡng.

### Giai đoạn 2: Sinh code JUnit 5 (Service & Biên)
- **Prompt đã dùng:** Viết Unit Test cho cả 3 class `AuthService`, `ClinicService`, `BillingService` (bao gồm case hợp lệ, không hợp lệ và giá trị biên).
- **Kết quả AI & Hiệu chỉnh của sinh viên:** 16 ca, reset DataStore trước từng ca. Tính độc lập 350000 × 3 × 0,9 = 945000 và giữ kỳ vọng khi code trả khác.

### Giai đoạn 3: Sinh code TestNG + Mockito (Servlet & `smoke`)
- **Prompt đã dùng:** Phân nhóm test rõ ràng với `groups = {"smoke", "regression"}`
- **Kết quả AI & Hiệu chỉnh của sinh viên:** 9 ca dùng Mockito. Kiểm tra cả dữ liệu sau POST khách, vì chỉ kiểm tra chuyển hướng có thể bỏ sót việc xóa trái phép. Smoke chạy riêng đạt 4/4.

### Giai đoạn 4: Sinh code Selenium POM + Screenshot/ExtentReport
- **Prompt đã dùng:** Áp dụng mô hình **Page Object Model (POM)** (`pages/` và `tests/`).
- **Kết quả AI & Hiệu chỉnh của sinh viên:** 8 ca dùng UUID và ảnh sau từng ca. Thêm chờ stalenessOf sau submit để tránh đọc DOM cũ. Chạy AppServer trong JVM kiểm thử để tải Jasper.

### Giai đoạn 5: Đối soát Bug thực tế & Hoàn thiện CI/CD
- **Các bug phát hiện được (Fail đúng theo `BUSINESS_RULES.md`):**
  1. TC_JU_13 (BR-BILL-03) trả 756.000 thay vì 945.000. BillingService xét subtotal 1.050.000 trước giảm gói. So sánh afterBulk 945.000 với ngưỡng 1.000.000 để bỏ giảm BHYT20.
  2. TC_NG_09 (BR-SVC-01) xóa được DV-001 khi chưa đăng nhập. ServiceServlet.doPost thiếu kiểm tra session. Gọi isAuthenticated trước khi đọc action, chuyển /login và return nếu chưa đăng nhập.
  3. TC_SE_06 (BR-SVC-07) giữ tên Clinic Test và báo trùng mã. Form gửi serviceId nhưng servlet đọc id nên đi vào nhánh tạo mới. Đổi name thành id, giữ DOM id service-id và kiểm tra lại đúng bản ghi. AI review đề xuất tách provider Selenium để tránh ghi đè báo cáo. Đã áp dụng. Workflow chạy độc lập từng bộ và lưu artifacts kể cả khi Fail. Xem `docs/Y6_ai_log_actions.md`.

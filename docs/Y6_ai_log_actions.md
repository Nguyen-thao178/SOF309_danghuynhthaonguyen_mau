# Y6 — Nhật ký sử dụng AI

## Yêu cầu gốc của người dùng

````markdown
Hãy ghi đè lên nội dung của các file docs mục testcase và KHÔNG THAY ĐỔI FORMAT của các file.

Lưu ý:
- Đọc kĩ BUSINESS_RULES và README trước khi thực hiện
- Đọc kĩ và làm theo yêu cầu Assignment
- Hãy lưu việc sử dụng AI theo yêu cầu
- Ghi nhận lại failure – lý do sai – cách sửa

Hãy làm tiếp các mục Y1 - Y2 - Y3 - Y4 - Y5 - Y6

Y1: ### Yêu cầu 1: Thiết kế Test Case (`testcase.md`)

* Sử dụng **Gen AI + kỹ thuật RAG** (nạp `BUSINESS_RULES.md` làm ngữ cảnh) để thiết kế Test Case (áp dụng phân vùng tương đương, giá trị biên, negative test).
* Ghi đầy đủ vào file `testcase.md`, **chia rõ từng test case thuộc phần nào**:
  1. **JUnit 5** (Unit Test tầng `Service`)
  2. **TestNG** (Servlet Test & Group `smoke`)
  3. **Selenium** (E2E UI Test)
* **Số lượng tối thiểu: 28 Test Cases** (JUnit ≥ 12 TC, TestNG ≥ 8 TC, Selenium ≥ 8 TC).
* Cập nhật kết quả `Pass` / `Fail` thực tế sau khi chạy code test.

Y2: ### Yêu cầu 2: Viết code kiểm thử cho 3 công cụ (`src/test/java/com/demo/`)

1. **JUnit 5** (`src/test/java/com/demo/junit/` — **tối thiểu 12 Test Cases**):
   * Viết Unit Test cho cả 3 class `AuthService`, `ClinicService`, `BillingService` (bao gồm case hợp lệ, không hợp lệ và giá trị biên).
   * Khuyến khích dùng `@ParameterizedTest`, `@BeforeEach` (gọi `DataStore.getInstance().reset()`), `Assertions` và Mockito khi cần.
2. **TestNG** (`src/test/java/com/demo/testng/` + `testng.xml` — **tối thiểu 8 Test Cases**):
   * Viết test cho tầng `Servlet` (`LoginServlet`, `RegisterServlet`, `LogoutServlet`, `ServiceServlet`) bằng cách mock `HttpServletRequest`, `HttpServletResponse`, `HttpSession`, `RequestDispatcher`.
   * Phân nhóm test rõ ràng với `groups = {"smoke", "regression"}` (ít nhất **3 Test Cases** thuộc group `smoke`) và cấu hình `testng.xml` để chạy được riêng group `smoke`.
3. **Selenium WebDriver** (`src/test/java/com/demo/selenium/` — **tối thiểu 8 Test Cases**):
   * Áp dụng mô hình **Page Object Model (POM)** (`pages/` và `tests/`).
   * Kiểm thử tự động đầy đủ 3 luồng giao diện: **Đăng ký** (`/register` — ≥ 2 TC), **Đăng nhập** (`/login` — ≥ 2 TC), và **CRUD + Tìm kiếm Dịch vụ khám** (`/services` — ≥ 4 TC).



Y3: ### Yêu cầu 3: Xuất Test Report (Báo cáo kiểm thử)

Sinh viên phải cấu hình và xuất đầy đủ **Test Report** cho các bộ test đã chạy:

* **JUnit 5:** Báo cáo Maven Surefire (`target/surefire-reports/`).
* **TestNG:** Xuất **TestNG HTML Report** (`target/surefire-reports/emailable-report.html` hoặc `index.html`) và/hoặc **Extent Report** (thư viện `extentreports` đã được khai báo sẵn trong `pom.xml`).
* **Selenium:** Xuất báo cáo kết quả chạy UI (Extent Report / Surefire Report) kèm **ảnh chụp màn hình (screenshot)** cho các bước/case kiểm thử quan trọng hoặc khi test thất bại.
  * *Lưu ý:* Thiết kế dữ liệu test độc lập/động (ví dụ gắn timestamp cho `username` hoặc mã dịch vụ mới như `DV-<6 số cuối timestamp>` đúng chuẩn `^[A-Z0-9-]{3,15}$`) để có thể chạy lại bộ test Selenium nhiều lần liên tiếp khi bảo vệ mà không lỗi trùng dữ liệu trên RAM của `AppServer`.

### Yêu cầu 4: Tích hợp CI/CD với GitHub Actions (Y5)

Sinh viên đẩy toàn bộ source code lên GitHub và tạo workflow trong `.github/workflows/` để:

* Tự động chạy test khi `push` / `pull_request`.
* Hỗ trợ chạy riêng group `smoke` (`mvn test -Ptestng -Dgroups=smoke`).
* Tự động upload các file Test Report (`target/surefire-reports/`, Extent Report, screenshot) lên **GitHub Actions Artifacts**.
* *(Gợi ý: Trên CI cần khởi chạy nền `AppServer` trước khi chạy Selenium và cấu hình Chrome ở chế độ `--headless=new`.)*

### Yêu cầu 5: Test Plan & Minh chứng ứng dụng AI (`AI_EVIDENCE.md` — Y2 & Y6)

Sinh viên điền đầy đủ nội dung vào file `AI_EVIDENCE.md`:

* **Test Plan ngắn gọn (Y2):** Mục tiêu, phạm vi, công cụ, chiến lược dữ liệu test và tiêu chí Pass/Fail.
* **Minh chứng 5 giai đoạn sử dụng AI (Y6):** (1) Gen AI + RAG thiết kế Test Case, (2) Sinh Page Object & Test Script, (3) Debug stack trace / lỗi, (4) Sinh & giải thích file YAML GitHub Actions, (5) AI Code Review & quyết định tiếp thu.
Lưu tất cả lịch sử chat vào trong 1 file mới tự tạo trong docs tên là Y6_ai_log_actions.md

### Yêu cầu 6: Chuẩn bị bảng trình bày / bảo vệ

Khi bảo vệ trước giảng viên, sinh viên trình bày kết quả theo cấu trúc bảng sau:

| Báo cáo / Trình bày        | JUnit                                                  | TestNG                                                                   | Selenium                                                      |
| :----------------------------- | :----------------------------------------------------- | :----------------------------------------------------------------------- | :------------------------------------------------------------ |
| **Testcase**             | Danh sách/số lượng TC trong `testcase.md`        | Danh sách/số lượng TC (có tag `smoke`)                            | Danh sách/số lượng TC UI (Register, Login, CRUD)          |
| **Các class đã code** | `*ServiceTest.java`                                  | `*ServletTestNG.java` + `testng.xml`                                 | `*Page.java` + `*SeleniumTest.java`                       |
| **Kết quả & Report**   | Kết quả chạy `mvn test -Pjunit` + Surefire Report | Kết quả chạy `mvn test -Ptestng` (`smoke`) + TestNG/Extent Report | Kết quả chạy `mvn test -Pselenium` + Report & Screenshot |

## 3. Tài khoản & Dữ liệu mẫu (trong `src/main/resources/data/`)

* **Tài khoản active:** `admin` / `Admin123` (`ADMIN`) và `staff` / `Staff123` (`USER`)
* **Tài khoản bị khóa:** `locked` / `Locked123`
* **Dịch vụ khám mẫu:** 5 dịch vụ (`DV-001` – `DV-005`, trong đó `DV-005` có `quota = 0`)

## 6. Tài liệu đi kèm
* `BUSINESS_RULES.md`: Đặc tả quy tắc nghiệp vụ chuẩn (dùng cho Gen AI + RAG).
* `testcase.md`: Khung ghi Test Case chia rõ 3 phần (**JUnit | TestNG | Selenium**).
* `AI_EVIDENCE.md`: Khung ghi Test Plan ngắn gọn (Y2) & Minh chứng 5 giai đoạn ứng dụng AI (Y6).
````

## Trao đổi với Codex trong phiên làm bài

1. Mình sẽ đọc yêu cầu và dùng kỹ năng xử lý tài liệu để kiểm tra cấu trúc các file trước khi ghi đè.
2. Mình đã đọc README và BUSINESS_RULES. Hai mẫu là Markdown ở thư mục gốc dự án. Mình sẽ giữ nguyên tiêu đề và cột bảng, đồng thời kiểm tra ba điểm có dấu hiệu sai lệch ở ngưỡng BHYT, quyền POST và thao tác sửa dịch vụ.
3. Lệnh khởi động trong README trả HTTP 503 vì Tomcat không tải được `JspServlet`. Mình sẽ chạy `AppServer` trực tiếp trong bộ Selenium trên cổng tự cấp, giữ nguyên `src/main`. Máy có Edge và EdgeDriver nên mình dùng Edge headless tại máy và Chrome headless trên CI.
4. Ảnh chụp cho thấy vài ca Selenium đọc trang quá sớm. Mình sẽ cho test chờ trang cũ được thay thế rồi chạy lại. Mình cũng phát hiện TestNG ghi đè báo cáo Selenium bằng kết quả 0 ca, nên sẽ chỉnh riêng cấu hình chạy Selenium để giữ đúng báo cáo.
5. Kết quả sau khi chạy lại là 30/33 ca đạt, riêng smoke đạt 4/4. Ba ca thất bại đều khớp với sai lệch nghiệp vụ đã xác định. Mình sẽ ghi kết quả, nguyên nhân và hướng sửa vào tài liệu, rồi kiểm tra bản đẩy lên GitHub.

## Năm giai đoạn và quyết định kỹ thuật

1. Gen AI + RAG. Truy xuất BR-AUTH-01–04 cho đăng nhập và đăng ký, BR-SVC-01–07 cho quyền và CRUD, BR-BILL-01–04 cho phép tính. Dùng đặc tả làm chuẩn. Chọn số lượt 2, 3, 6, 51 và quota 0, 200, 201.
2. Sinh script. Mỗi phương thức mang ID trong testcase.md. BasePage dùng chung thao tác nhập và chờ. LoginPage, RegisterPage và ServicesPage đóng gói từng luồng. SE05–08 tạo riêng mã DV- kèm 8 ký tự hex, tên Clinic Test, phí 10000, quota 10, khoa Test.
3. Debug. Sau ClassNotFoundException org.apache.jasper.servlet.JspServlet, chuyển sang AppServer.createAndStart(0). Lần đầu SE02 gặp NoSuchElementException với #error-msg, SE05 và SE07 đọc 0 dòng dù ảnh đã có dữ liệu. Chờ nút cũ rời DOM giúp cả ba đạt khi chạy lại. Trên JDK 27 dùng JAVA_TOOL_OPTIONS=-Dnet.bytebuddy.experimental=true cho Mockito. Với Edge dùng thêm -Dbrowser=edge và -Dwebdriver.edge.driver trỏ đến msedgedriver.exe.
4. YAML. Push và pull_request chạy bốn job theo matrix. workflow_dispatch với smoke_only chỉ chạy nhóm smoke. fail-fast false giữ các job còn lại khi một bộ lỗi. always() giữ báo cáo từng job, không che lỗi Maven.
5. AI review. Chấp nhận tách provider vì Surefire bị ghi đè thành 0 ca sau khi JUnit chạy đủ 8 ca. Giữ TestNG trong profile servlet. Không hạ kỳ vọng để làm xanh CI. Các hướng sửa DEV dưới đây chưa áp dụng theo README. Chưa có phản hồi hiệu chỉnh riêng của sinh viên.

## Failure, nguyên nhân và hướng sửa

- TC_JU_13 (BR-BILL-03) trả 756.000 thay vì 945.000. BillingService xét subtotal 1.050.000 trước giảm gói. So sánh afterBulk 945.000 với ngưỡng 1.000.000 để bỏ giảm BHYT20.
- TC_NG_09 (BR-SVC-01) xóa được DV-001 khi chưa đăng nhập. ServiceServlet.doPost thiếu kiểm tra session. Gọi isAuthenticated trước khi đọc action, chuyển /login và return nếu chưa đăng nhập.
- TC_SE_06 (BR-SVC-07) giữ tên Clinic Test và báo trùng mã. Form gửi serviceId nhưng servlet đọc id nên đi vào nhánh tạo mới. Đổi name thành id, giữ DOM id service-id và kiểm tra lại đúng bản ghi.

## Bảng bảo vệ

| Báo cáo / Trình bày | JUnit | TestNG | Selenium |
| :--- | :--- | :--- | :--- |
| **Testcase** | JU01–16 | NG01–09, smoke NG01–04 | SE01–02 login, 03–04 register, 05–08 CRUD và tìm kiếm |
| **Các class đã code** | AuthServiceTest, ClinicServiceTest, BillingServiceTest | ClinicServletTestNG, testng.xml | BasePage, LoginPage, RegisterPage, ServicesPage, ClinicSeleniumTest |
| **Kết quả & Report** | `mvn test -Pjunit` 15/16, target/surefire-reports | `mvn test -Ptestng` 8/9, thêm `-Dgroups=smoke` 4/4, target/surefire-reports/emailable-report.html | `mvn test -Pselenium` 7/8, target/surefire-reports và target/screenshots |

Smoke là tập con của TestNG. Tổng cộng 33 ca độc lập, 30 Pass và 3 Fail.

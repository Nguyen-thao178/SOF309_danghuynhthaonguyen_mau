# Danh sách Test Case — Clinic Schedule Mini (SOF309)

## 1. Bảng tổng hợp
| Bộ kiểm thử | Số lượng yêu cầu | Số lượng thực hiện | Ghi chú |
| :--- | :---: | :---: | :--- |
| JUnit 5 (`com.demo.junit`) | ≥ 12 | 16 | Service & Phân vùng/Giá trị biên |
| TestNG (`com.demo.testng`) | ≥ 8 (≥ 3 `smoke`) | 9 | Servlet + Mockito |
| Selenium POM (`com.demo.selenium`) | ≥ 8 | 8 | E2E UI + Screenshot |
| **Tổng cộng** | **≥ 28** | **33** | |

---

## 2. JUnit 5 Test Cases (`AuthService`, `ClinicService`, `BillingService`)
| ID | Tên Test Case | Điều kiện / Input | Expected Result | Actual Result | Trạng thái |
| :--- | :--- | :--- | :--- | :--- | :--- |
| TC_JU_01 | Đăng nhập | admin / Admin123 | ADMIN | ADMIN | Pass |
| TC_JU_02 | Tài khoản khóa | locked / Locked123 | IllegalStateException | IllegalStateException | Pass |
| TC_JU_03 | Mật khẩu tối thiểu | abcde1 | true | true | Pass |
| TC_JU_04 | Mật khẩu ngắn | abcd1 | false | false | Pass |
| TC_JU_05 | Đăng ký trùng | admin, a@b.vn, abcde1 | IllegalArgumentException | IllegalArgumentException | Pass |
| TC_JU_06 | Chuẩn hóa mã |  dv-x , tên AB, phí 1, quota 0, khoa CD | DV-X | DV-X | Pass |
| TC_JU_07 | Biên trên | ABC, AB, 50000000, 200, CD | 200 lượt | 200 lượt | Pass |
| TC_JU_08 | Phí bằng 0 | ABC, AB, 0, 1, CD | IllegalArgumentException | IllegalArgumentException | Pass |
| TC_JU_09 | Vượt quota | ABC, AB, 1, 201, CD | IllegalArgumentException | IllegalArgumentException | Pass |
| TC_JU_10 | Tính viện phí | 100, 2, null | 200 | 200 | Pass |
| TC_JU_11 | Tính viện phí | 100, 3, null | 270 | 270 | Pass |
| TC_JU_12 | Tính viện phí | 100, 6, null | 510 | 510 | Pass |
| TC_JU_13 | Tính viện phí | 350000, 3, "BHYT20" | 945000 | 756000 | Fail |
| TC_JU_14 | Tính viện phí | 1000000, 1, "BHYT20" | 800000 | 800000 | Pass |
| TC_JU_15 | Tính viện phí | 5000000, 1, "VIPCARE" | 3800000 | 3800000 | Pass |
| TC_JU_16 | Tính viện phí | 100, 51, null | IllegalArgumentException | IllegalArgumentException | Pass |

---

## 3. TestNG Test Cases (`LoginServlet`, `RegisterServlet`, `LogoutServlet`, `ServiceServlet`)
| ID | Group | Tên Test Case | Điều kiện / Mock | Expected Result | Actual Result | Trạng thái |
| :--- | :--- | :--- | :--- | :--- | :--- | :--- |
| TC_NG_01 | `smoke`, `regression` | Login GET | Không session | Forward login.jsp | Forward login.jsp | Pass |
| TC_NG_02 | `smoke`, `regression` | Login POST | admin / Admin123 | Lưu currentUser và chuyển /services | Lưu currentUser và chuyển /services | Pass |
| TC_NG_03 | `smoke`, `regression` | Register GET | Khách | Forward register.jsp | Forward register.jsp | Pass |
| TC_NG_04 | `smoke`, `regression` | Logout GET | Có session | Hủy session và chuyển /login | Hủy session và chuyển /login | Pass |
| TC_NG_05 | `regression` | Login POST | admin / wrong | Báo lỗi và forward login.jsp | Báo lỗi và forward login.jsp | Pass |
| TC_NG_06 | `regression` | Register POST | newuser, new@test.vn, Admin123 khớp | Chuyển /login?registered=true | Chuyển /login?registered=true | Pass |
| TC_NG_07 | `regression` | Register POST | Như NG06, xác nhận sai | Báo lỗi và forward register.jsp | Báo lỗi và forward register.jsp | Pass |
| TC_NG_08 | `regression` | Service GET | Không session | Chuyển /login | Chuyển /login | Pass |
| TC_NG_09 | `regression` | Service POST | Không session, delete id=1 | Giữ DV-001 và chuyển /login | DV-001 đã bị xóa | Fail |

---

## 4. Selenium POM Test Cases (`login.jsp`, `register.jsp`, `services.jsp`)
| ID | Tên Test Case | Các bước thực hiện | Expected Result | Actual Result | Trạng thái |
| :--- | :--- | :--- | :--- | :--- | :--- |
| TC_SE_01 | Đăng nhập | Gửi admin / Admin123 | /services chào admin | /services chào admin | Pass |
| TC_SE_02 | Sai mật khẩu | Gửi admin / wrong | Hiện lỗi | Hiện lỗi | Pass |
| TC_SE_03 | Đăng ký hợp lệ | Mở /register, user ngẫu nhiên, email theo user, Admin123, xác nhận Admin123 | /login?registered=true | /login?registered=true | Pass |
| TC_SE_04 | Đăng ký sai xác nhận | Mở /register, user ngẫu nhiên, email theo user, Admin123, xác nhận wrong | Hiện lỗi | Hiện lỗi | Pass |
| TC_SE_05 | Thêm | Đăng nhập admin, Lưu mã mới | Một dòng đúng mã | Một dòng đúng mã | Pass |
| TC_SE_06 | Sửa | Đăng nhập admin, Tạo, bấm Sửa, đổi tên và lưu | Cùng ID, tên Clinic Updated, một dòng | Báo trùng mã, tên vẫn là Clinic Test | Fail |
| TC_SE_07 | Xóa | Đăng nhập admin, Tạo, xóa rồi tải lại danh sách | Không còn mã | Không còn mã | Pass |
| TC_SE_08 | Tìm kiếm | Đăng nhập admin, Tạo, tìm mã chữ thường | Có mã mới, loại DV-001 | Có mã mới, loại DV-001 | Pass |

# Báo cáo lỗi — Clinic Schedule Mini

Ba lỗi dưới đây tương ứng với ba ca Fail trong [testcase.md](../testcase.md) tại commit `4dac677`. Các đoạn sửa là đề xuất, chưa áp dụng vào mã nguồn và chưa chạy kiểm thử lại sau sửa.

| Bug ID  | Test case | Quy tắc   | Hiện tượng                                         |
| ------- | --------- | ---------- | ----------------------------------------------------- |
| BUG-001 | TC_JU_13  | BR-BILL-03 | Giảm BHYT20 khi chưa đủ ngưỡng                  |
| BUG-002 | TC_NG_09  | BR-SVC-01  | Khách chưa đăng nhập vẫn xóa được dịch vụ |
| BUG-003 | TC_SE_06  | BR-SVC-07  | Sửa dịch vụ báo trùng mã và giữ tên cũ      |

## BUG-001 — Áp dụng sai ngưỡng BHYT20

**Địa chỉ file** — [src/main/java/com/demo/service/BillingService.java](../src/main/java/com/demo/service/BillingService.java#L48), dòng 48, hàm `calculateBill`.

**Kết quả kiểm thử** — Với 3 lượt × 350.000 đồng, tổng ban đầu là 1.050.000 đồng. Sau giảm 10% theo số lượt, khách cần trả 945.000 đồng. Hệ thống tiếp tục giảm 20% và chỉ thu 756.000 đồng, thiếu 189.000 đồng.

**Lý do lỗi** — Điều kiện dùng `subtotal` để xét ngưỡng 1.000.000 đồng. Theo [BR-BILL-03](../BUSINESS_RULES.md), số tiền dùng để xét ngưỡng là `afterBulk` sau khi giảm theo số lượt.

**Code sửa đề xuất** — Thay điều kiện ở dòng 48 và giữ nguyên trần giảm giá.

```java
if (afterBulk >= MIN_AFTER_BULK_FOR_BHYT20) {
    insuranceDiscount = Math.min(afterBulk * 0.20, MAX_BHYT20_DISCOUNT);
}
```

**Kiểm tra sau sửa** — TC_JU_13 phải trả 945.000 đồng. TC_JU_14 ở đúng ngưỡng 1.000.000 đồng vẫn phải trả 800.000 đồng.

## BUG-002 — Khách chưa đăng nhập vẫn xóa được dịch vụ

**Địa chỉ file** — [src/main/java/com/demo/servlet/ServiceServlet.java](../src/main/java/com/demo/servlet/ServiceServlet.java#L46), dòng 46–55, hàm `doPost`.

**Kết quả kiểm thử** — TC_NG_09 mô phỏng yêu cầu xóa dịch vụ ID 1 khi không có session. Sau yêu cầu, DV-001 không còn trong kho dữ liệu. Theo [BR-SVC-01](../BUSINESS_RULES.md), hệ thống phải giữ nguyên dữ liệu và chuyển khách về `/login`.

**Lý do lỗi** — `doGet` kiểm tra đăng nhập nhưng `doPost` xử lý thao tác trước khi xác thực. Vì vậy, yêu cầu của khách vẫn đi đến lệnh `clinicService.delete(id)`.

**Code sửa đề xuất** — Chèn đoạn sau ngay đầu `doPost`, trước khi đọc tham số hoặc gọi dịch vụ. Lệnh `return` kết thúc xử lý sau khi chuyển hướng.

```java
if (!isAuthenticated(req)) {
    resp.sendRedirect(req.getContextPath() + "/login");
    return;
}
```

**Kiểm tra sau sửa** — Chạy lại TC_NG_09 để xác nhận DV-001 còn nguyên và phản hồi chuyển về `/login`. Kiểm tra thêm thao tác tạo và sửa khi không có session hoặc session thiếu `currentUser`.

## BUG-003 — Lưu thay đổi dịch vụ bị báo trùng mã

**Địa chỉ file** — [src/main/webapp/WEB-INF/views/services.jsp](../src/main/webapp/WEB-INF/views/services.jsp#L53), dòng 53. Đối chiếu [ServiceServlet.java](../src/main/java/com/demo/servlet/ServiceServlet.java#L58), dòng 58 và 72–76.

**Kết quả kiểm thử** — TC_SE_06 tạo dịch vụ tên `Clinic Test`, bấm **Sửa**, đổi tên thành `Clinic Updated` và lưu. Giao diện báo trùng mã, tên cũ vẫn còn. Theo [BR-SVC-07](../BUSINESS_RULES.md), bản ghi phải giữ nguyên ID và nhận tên mới.

**Lý do lỗi** — JavaScript đã điền đúng ID vào trường ẩn `#service-id`. Khi gửi form, trình duyệt dùng tên `serviceId`, còn servlet đọc `req.getParameter("id")`. Vì không nhận được ID, servlet gọi `create` và gặp mã đã tồn tại.

**Code sửa đề xuất** — Thay trường ẩn ở dòng 53. Đổi thuộc tính `name` thành `id` và giữ `id="service-id"` để JavaScript tiếp tục tìm đúng phần tử.

```html
<input type="hidden" id="service-id" name="id" value=""/>
```

**Kiểm tra sau sửa** — Chạy lại TC_SE_06. Xác nhận chỉ có một dòng mang mã đã tạo, tên mới là `Clinic Updated` và ID không đổi. Chạy TC_SE_05 để kiểm tra thao tác thêm mới khi ID trống.

Phần 1 - Phân tích logic

(1) Lọt khoảng trắng vào Database
Do sử dụng @NotNull chỉ kiểm tra khác null.
Chuỗi chứa toàn khoảng trắng (" ") vẫn hợp lệ nên không bị chặn → dữ liệu sai được lưu vào database.

(2) Không chặn request từ Postman gây lỗi 500
Controller thiếu @Valid nên không kích hoạt Bean Validation.
Dữ liệu không hợp lệ vẫn được xử lý → có thể gây lỗi hệ thống và trả về HTTP 500.

Kết luận
Dùng @NotBlank thay @NotNull để chặn null, rỗng và khoảng trắng
Thêm @Valid để kích hoạt validation tại Controller
# Phân tích cấp độ log phù hợp
- INFO:
    - Dùng cho các luồng xử lý thành công bình thường của hệ thống.
    - Ví dụ: Áp dụng mã giảm giá thành công cho người dùng.

- WARN:
    - Dùng cho các lỗi nghiệp vụ hoặc dữ liệu đầu vào không hợp lệ từ phía người dùng.
    - Không làm hệ thống sập và không cần Dev xử lý khẩn cấp.
    - Ví dụ: Người dùng nhập mã giảm giá hết hạn hoặc sai mã.

- ERROR:
    - Dùng cho lỗi hệ thống nghiêm trọng cần Dev kiểm tra ngay.
    - Thường liên quan đến database, network, service hoặc bug logic.
    - Ví dụ: Mất kết nối database khi kiểm tra mã giảm giá.
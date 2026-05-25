# Phân tích lý do Parameterized Logging tối ưu hơn dấu +
- Khi dùng dấu + để nối chuỗi:
    - Java sẽ tạo chuỗi hoàn chỉnh ngay cả khi level log hiện tại không được bật.
    - Điều này làm tốn CPU và bộ nhớ không cần thiết.

- Khi dùng Parameterized Logging với {}:
    - SLF4J chỉ thực hiện format chuỗi nếu level log thực sự được ghi.
    - Giảm việc tạo object String tạm thời.
    - Tối ưu hiệu năng trong hệ thống lớn có nhiều log.

- Ngoài ra:
    - Code ngắn gọn hơn.
    - Dễ đọc và dễ bảo trì hơn so với nối chuỗi thủ công.
# Phân tích sự khác biệt giữa môi trường Dev và Prod
## Môi trường Dev
- Mục tiêu:
    - Hỗ trợ lập trình viên debug nhanh trong quá trình phát triển.
- Đặc điểm cấu hình:
    - In log trực tiếp ra Console để dễ quan sát realtime.
    - Sử dụng mức DEBUG để hiển thị nhiều thông tin chi tiết.
    - Không cần lưu log lâu dài.
- Lợi ích:
    - Dev dễ theo dõi luồng chạy chương trình.
    - Tăng tốc độ tìm lỗi khi coding và test local.

## Môi trường Production (Prod)
- Mục tiêu:
    - Đảm bảo ổn định hệ thống và lưu vết lỗi thực tế.
- Đặc điểm cấu hình:
    - Log phải được lưu ra file để phục vụ monitoring và điều tra lỗi.
    - Chỉ ghi mức INFO trở lên để tránh log rác.
    - Dùng RollingFileAppender để tự động cắt file log khi vượt dung lượng giới hạn.
    - Giữ log tối đa 30 ngày để tránh đầy ổ cứng server.
- Lợi ích:
    - Có thể truy vết lỗi sau khi ứng dụng restart.
    - Giảm nguy cơ đầy disk trên Production.
    - Tối ưu hiệu năng và dễ tích hợp ELK/Grafana/Splunk.
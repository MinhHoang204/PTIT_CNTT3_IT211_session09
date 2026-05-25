# Vì sao JSON Log vượt trội hơn Text Log trong ELK/Datadog
- Dễ parse và phân tích tự động:
    - JSON log có cấu trúc key-value rõ ràng như:
        - timestamp
        - level
        - requestId
        - serviceName
        - errorMessage
    - ELK/Datadog có thể tự động đọc và index từng field mà không cần regex phức tạp.
    - Giúp filter, search và thống kê nhanh chóng.

- Hỗ trợ monitoring và visualization mạnh hơn:
    - Có thể dễ dàng vẽ biểu đồ:
        - số lượng ERROR theo thời gian
        - top exception phổ biến
        - request thất bại theo service
    - Hỗ trợ alert realtime khi số lượng lỗi tăng đột biến.
    - Truy vết request xuyên nhiều microservices thông qua requestId.
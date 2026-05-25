# Phân tích lý do không dùng System.out.println() trên Production
- Không lưu trữ log lâu dài:
    - System.out.println() chỉ in ra console. Khi server restart hoặc container bị recreate thì toàn bộ log 
cũ có thể mất, gây khó khăn cho việc debug lỗi Production.

- Không hỗ trợ phân loại và quản lý log:
    - Không có level log như INFO, WARN, ERROR nên rất khó lọc dữ liệu quan trọng.
    - Không thể tích hợp hiệu quả với ELK, Grafana, Splunk hoặc hệ thống monitoring.

- Hiệu năng và bảo mật kém:
    - In console liên tục làm giảm hiệu năng hệ thống.
    - e.printStackTrace() có thể làm lộ thông tin nội bộ như package, class, stack trace, gây rủi ro bảo mật.
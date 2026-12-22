# Lab A9 – Thực đơn quán ăn

**Trịnh Thanh Toàn – MSSV 221A010953 – Lớp INT421104**

ListView dùng BaseAdapter và ViewHolder để hiển thị ảnh, tên, mô tả và giá. Thêm món qua form, chạm để xem tên và giữ lâu để xóa. NC1 lọc tên khi gõ. NC4 thống kê số món và tổng giá của toàn bộ thực đơn, kể cả khi đang lọc.

| Thao tác | Kết quả dự kiến |
|---|---|
| Mở ứng dụng | Năm món mẫu hiện đủ ảnh, tên, mô tả và giá |
| Cuộn sau khi thêm đủ nhiều món | Các dòng tái sử dụng, số lần inflate xem trong Logcat |
| Chạm một dòng | Toast hiện đúng tên món |
| Giữ lâu một dòng | Xóa đúng món, kể cả khi lọc |
| Để trống tên rồi bấm Thêm | Báo lỗi tại ô tên |
| Dán giá sai định dạng rồi bấm Thêm | Báo lỗi tại ô giá |
| Xóa hết món | Hiện trạng thái thực đơn trống |

Lọc Logcat bằng `tag:A9_221A010953`. ViewHolder giảm số lần tìm view con. Số lần inflate phụ thuộc vào lúc ListView không có convertView tái sử dụng. Dữ liệu phải được gán lại ở mỗi lần getView, nếu chỉ gán lúc inflate thì dòng tái sử dụng có thể hiện nội dung cũ. Giá sai định dạng hoặc vượt phạm vi int gây NumberFormatException, được bắt để báo lỗi tại ô nhập.

Kiểm tra thêm bộ lọc, thao tác xóa khi đang lọc và tổng giá. Bảng hiện ghi kết quả dự kiến. Khi chạy máy ảo, bổ sung kết quả thật, ảnh Logcat không có con trỏ và video demo tối đa hai phút.

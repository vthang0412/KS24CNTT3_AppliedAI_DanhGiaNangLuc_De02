# Bài làm Applied AI

Họ tên: (điền họ tên)
Mã sinh viên: (điền mã sinh viên)
Lớp: (điền lớp)
Repository: (điền link repository đã đăng ký)
Công cụ AI đã dùng: opencode (AI coding agent) kết hợp đọc mã, chạy Gradle/Test và kiểm chứng thủ công.

## 1. Nhật ký dùng AI (Mục 4.4 – tối thiểu 5 dòng, mỗi dòng đủ 4 cột)

| # | Bạn hỏi / giao việc gì cho AI | AI trả lời / sinh ra gì (tóm tắt) | Bạn giữ, sửa hay bỏ – vì sao | Bạn kiểm chứng bằng cách nào (lệnh, test, kết quả) |
|---|---|---|---|---|
| 1 | Đọc cấu trúc dự án Spring Boot LibraHub, tóm tắt luồng xử lý của `Book`, `Loan` và các lỗi đang có. | AI liệt kê các gói `book`, `loan`, `common`; chỉ ra API có sẵn và các điểm nghi vấn ở repository/service. | Giữ phần tóm tắt để định hướng; tự đọc lại mã trước khi sửa. | Đọc trực tiếp `BookRepository`, `LoanService`, `GlobalExceptionHandler`; chạy `gradlew test` xác nhận môi trường. |
| 2 | Tìm nguyên nhân lỗi B1: tìm `keyword=holmes` hoặc `keyword=hawking` không ra sách. | AI chỉ ra JPQL trong `BookRepository.search` chỉ so khớp `title`, thiếu `author`; gợi ý thêm `lower(...)` để không phân biệt hoa thường. | Giữ hướng sửa, tự viết lại điều kiện tìm cả `title` và `author`. | `GET /api/books?keyword=holmes` ra sách id 2; `keyword=HAWKING` ra 2 sách; test `timKiemTheoTenSachVaTacGiaKhongPhanBietHoaThuong` xanh. |
| 3 | Tìm nguyên nhân lỗi B2: mượn sách hôm nay nhưng hạn trả hiển thị sau mấy tháng. | AI chỉ ra `today.plusWeeks(14)` đang cộng 98 ngày thay vì 14 ngày. | Giữ cách sửa tối thiểu: đổi sang `today.plusDays(LOAN_DAYS)` với `LOAN_DAYS = 14`. | Test `muonSachDungHan14NgayVaTraSachTangSoBan` kiểm tra `dueDate = hôm nay + 14`. |
| 4 | Tìm nguyên nhân lỗi B3: trả sách xong số bản còn lại bị giảm. | AI chỉ ra `returnBook` đang trừ `availableCopies` thay vì cộng. | Giữ cách sửa tối thiểu: đổi thành `availableCopies + 1`, không đổi cấu trúc API. | Sau khi trả sách, gọi `GET /api/books/3` thấy `availableCopies` tăng từ 2 lên 3. |
| 5 | Viết test hồi quy cho B1, B2, B3 và rà lại ảnh hưởng tới API mượn/trả sách. | AI sinh khung test MockMvc cho tìm kiếm và mượn/trả sách. | Giữ khung, tự chỉnh dữ liệu và kỳ vọng theo `data.sql`; dùng `@Transactional` để test không ảnh hưởng nhau. | Chạy `.\gradlew.bat test`, các test Intern và `TuKiemTraTest` đều xanh. |
| 6 | Rà soát lại toàn bộ thay đổi của mục 4.1 trước khi commit. | AI nhắc kiểm tra diff, không sửa `TuKiemTraTest`, không đổi tên trường JSON hay mã lỗi có sẵn. | Giữ; tự kiểm tra lại diff và chạy build. | `.\gradlew.bat test` xanh; `.\gradlew.bat bootJar` build thành công. |

## 2. Lỗi đã sửa (Mục 4.1)

| Lỗi | Nguyên nhân (tệp, dòng) | Cách sửa | Test chứng minh |
|---|---|---|---|
| B1 | `src/main/java/vn/rikkei/libra/book/BookRepository.java:13-15`: câu JPQL chỉ tìm trong `b.title`, không tìm `b.author`; không chuẩn hoá hoa thường. | Đổi điều kiện keyword thành `lower(title) like lower(...) or lower(author) like lower(...)`, giữ nguyên `genre` và phân trang. | `InternApiTest.timKiemTheoTenSachVaTacGiaKhongPhanBietHoaThuong`. |
| B2 | `src/main/java/vn/rikkei/libra/loan/LoanService.java:39`: dùng `plusWeeks(14)` nên hạn trả thành 98 ngày. | Đổi thành `today.plusDays(LOAN_DAYS)` với `LOAN_DAYS = 14`. | `InternApiTest.muonSachDungHan14NgayVaTraSachTangSoBan` kiểm tra `dueDate = hôm nay + 14`. |
| B3 | `src/main/java/vn/rikkei/libra/loan/LoanService.java:51`: `returnBook` trừ `availableCopies` thay vì cộng. | Đổi thành `book.getAvailableCopies() + 1`. | `InternApiTest.muonSachDungHan14NgayVaTraSachTangSoBan` kiểm tra số bản tăng lại sau khi trả. |

## 3. Tính năng AI POST /api/ai/recommendations (Mục 4.3)

### Prompt hệ thống bạn dùng (dán nguyên văn)

### Bạn xử lý thế nào khi mô hình trả sai định dạng, bịa dữ liệu, hoặc dịch vụ lỗi

### Một lần AI (trợ lý lập trình) gợi ý sai và bạn phát hiện ra

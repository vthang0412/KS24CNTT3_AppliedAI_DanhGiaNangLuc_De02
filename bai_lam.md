# Bài làm Applied AI

Họ tên: Đặng Văn Thắng
Mã sinh viên: PTIT-HN-183
Lớp: K24-CNTT3
Repository: [(điền link repository đã đăng ký)](https://github.com/vthang0412/KS24CNTT3_AppliedAI_DanhGiaNangLuc_De02)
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
| 7 | Triển khai API gia hạn `POST /api/loans/{id}/renew` cho tầng Fresher: cộng 7 ngày, tối đa 2 lần, chặn quá hạn và đã trả. | AI gợi ý thêm `renewCount` trong `Loan`, method `renew` trong `LoanService`, endpoint trong `LoanController` và các `BusinessException` tương ứng. | Giữ hướng đi, tự rà lại thứ tự kiểm tra để trả đúng mã lỗi `ALREADY_RETURNED`, `OVERDUE`, `RENEW_LIMIT`, `NOT_FOUND`. | Test `giaHanThanhCongVaCacLoiNghiepVu`: renew 1 → +7 ngày, renew 2 → +7 ngày, renew 3 → 409 `RENEW_LIMIT`; loan 2 → 409 `OVERDUE`; loan 3 → 409 `ALREADY_RETURNED`; id 9999 → 404. |
| 8 | Triển khai `GET /api/readers/{email}/loans`: danh sách lượt mượn có sắp xếp, trạng thái, số ngày quá hạn và phí trễ. | AI sinh `ReaderLoanResponse`, `ReaderLoanService`, `ReaderLoanController` với logic tính `ACTIVE`/`OVERDUE`/`RETURNED`, phí `5_000` đồng/ngày và lọc theo `status`. | Giữ cấu trúc DTO/service/controller; tự chỉnh cách tính ngày quá hạn cho sách đã trả và chuẩn hoá email thường/hoa. | Test `luotMuonCuaBanDocDungThuTuStatusVaPhiTre`: An có 2 lượt đúng thứ tự `OVERDUE` (6 ngày, 30000) rồi `ACTIVE`; Bình có `RETURNED` (4 ngày, 20000) rồi `ACTIVE`. |
| 9 | Viết test hồi quy cho Mục 4.2 và kiểm tra các ca biên: lọc `status`, status sai, bạn đọc không có lượn mượn. | AI sinh khung test MockMvc cho renew, danh sách bạn đọc và lọc theo `status`. | Giữ khung, tách riêng `FresherApiTest.java` để commit tầng Fresher không làm mất test Intern. | Test `locTheoStatusVaBanDocKhongCoLuotMuon`: `status=OVERDUE` ra đúng 1 lượt, `status=UNKNOWN` → 400 `BAD_REQUEST`, email lạ → mảng rỗng. |
| 10 | Rà soát toàn bộ tầng Fresher trước khi commit. | AI nhắc kiểm tra diff, không đụng vào phần AI Mục 4.3, đảm bảo các thay đổi chỉ nằm ở `loan` và test Fresher. | Giữ; tự chạy lại toàn bộ test để chắc chắn các test Intern không bị hỏng. | `.\gradlew.bat test --tests "vn.rikkei.libra.InternApiTest" --tests "vn.rikkei.libra.FresherApiTest" --tests "vn.rikkei.libra.TuKiemTraTest" --no-daemon` → BUILD SUCCESSFUL. |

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

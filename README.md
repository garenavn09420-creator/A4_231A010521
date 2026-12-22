# A4_231A010521 — Lab A4: TextView, Button, EditText & Xử lý sự kiện

- **Học phần:** INT4211 – Lập trình trên các thiết bị di động
- **Sinh viên:** Lê Hoàng Thiện Nhân
- **MSSV:** 231A010521
- **Package:** `vn.edu.vhu.ltdd.a4events`
- **Ngôn ngữ / SDK:** Java / Minimum SDK API 24

## Chức năng đã hoàn thành
1. **Máy tính bốn phép toán (`+`, `-`, `×`, `÷`)** và nút **Xóa trắng**:
   - Minh họa 2 cách gắn listener: Lambda (Cách 1 cho `+`, `-`) và Listener dùng chung với `if/else if` (Cách 2 cho `×`, `÷`).
   - Quy trình kiểm tra dữ liệu 4 lớp: Rỗng (`setError` + `requestFocus`) → Định dạng (`try-catch NumberFormatException` + `Double.isFinite` + `Toast`) → Miền giá trị (chia cho 0, tràn số) → Nghiệp vụ.
   - Định dạng kết quả bằng `String.format(Locale.getDefault(), ...)`.
2. **Tính chỉ số BMI**:
   - Tự động nhận diện chiều cao nhập theo mét (`1.70`) hoặc centimet (`170`).
   - Phân loại theo **khuyến nghị của WHO cho khu vực châu Á** (`< 18.5` Thiếu cân, `18.5–22.9` Bình thường, `23–24.9` Thừa cân, `≥ 25` Béo phì).
3. **Bài nâng cao đã chọn (2/4 bài)**:
   - **NC2:** Lưu **lịch sử 5 phép tính gần nhất**, hiển thị bên dưới phần Máy tính và bảo toàn dữ liệu khi xoay màn hình bằng `onSaveInstanceState` (`outState.putStringArrayList(...)`).
   - **NC3:** **Đổi màu dòng kết quả phân loại BMI theo mức** bằng `ContextCompat.getColor(...)` (xanh dương: Thiếu cân, xanh lá: Bình thường, vàng đậm: Thừa cân, đỏ: Béo phì).

## Hướng dẫn mở và chạy
1. Mở thư mục `A4_231A010521` bằng **Android Studio**.
2. Chờ Gradle Sync hoàn tất.
3. Chọn máy ảo (AVD API 24+) hoặc thiết bị thật và bấm **Run**.
4. Chạy Unit Test cho logic thuần: `./gradlew testDebugUnitTest`.

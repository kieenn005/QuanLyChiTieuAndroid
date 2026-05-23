# Ứng Dụng Quản Lý Chi Tiêu (Expense Tracker)

Dự án này được chia thành 2 phần chính: **FE (Front-End - Giao diện)** và **BE (Back-End - Xử lý dữ liệu nội bộ)**, được viết hoàn toàn bằng **Kotlin** dành cho nền tảng Android.

## Cấu trúc thư mục

Để giúp bạn dễ dàng copy vào Android Studio, tôi đã tổ chức mã nguồn trong thư mục này như sau:

*   `be/` (Back-End): Chứa mã nguồn tương tác với cơ sở dữ liệu trên máy (Room Database).
    *   `data/`: Chứa các Model (Bảng dữ liệu: Transaction, Category).
    *   `dao/`: Chứa các Interface truy vấn CSDL.
    *   `database/`: Cấu hình Room Database.
    *   `viewmodel/`: Xử lý logic và cầu nối giữa CSDL với giao diện.
*   `fe/` (Front-End): Chứa toàn bộ giao diện bằng Jetpack Compose.
    *   `ui/screens/`: Các màn hình chính (Hồ sơ, Báo cáo, Biểu đồ...).
    *   `ui/components/`: Các thành phần dùng chung (Bàn phím, danh sách, thanh điều hướng).

## Hướng dẫn cài đặt vào Android Studio
1. Mở **Android Studio** và tạo một dự án mới (chọn **Empty Activity** và ngôn ngữ **Kotlin**).
2. Mở file `build.gradle.kts (Module :app)` trong dự án của bạn và thêm các thư viện cần thiết (Room, Compose Navigation) - *Tôi sẽ cung cấp script Gradle sau*.
3. Copy toàn bộ các file bên trong thư mục `be/` và `fe/` của thư mục này vào đường dẫn `app/src/main/java/com/your_package_name/` trong Android Studio.
4. Chạy ứng dụng trên máy ảo (Emulator) hoặc điện thoại thật.
# QuanLyChiTieuAndroid

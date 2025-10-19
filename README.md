# Hệ Thống Quản Lý Học Sinh - Spring MVC

## Tổng Quan
Hệ thống Spring MVC đơn giản để quản lý học sinh với 20 câu truy vấn động.

## Cấu Trúc File
- **Student.java**: Chứa tất cả (Entity, Enums, Repository, Service, Controller, DataInitializer)
- **Main.java**: Entry point của ứng dụng

## Entity Student
- **Thuộc tính**: id, studentCode, fullName, dateOfBirth, gender, address, className, grade, gpa, status
- **Enums**: Gender (MALE, FEMALE, OTHER), StudentStatus (ACTIVE, GRADUATED, SUSPENDED, TRANSFERRED, DROPPED_OUT)

## 20 Câu Truy Vấn Động
1. Tìm theo mã số học sinh
2. Tìm theo họ tên (tìm kiếm mờ)
3. Tìm theo giới tính
4. Tìm theo trạng thái
5. Tìm theo lớp học
6. Tìm theo khối lớp
7. Tìm theo khoảng điểm GPA
8. Tìm theo khoảng ngày sinh
9. Tìm theo GPA lớn hơn
10. Tìm theo GPA nhỏ hơn
11. Tìm theo năm sinh
12. Tìm theo tên bắt đầu bằng ký tự
13. Tìm theo địa chỉ chứa từ khóa
14. Tìm học sinh có GPA cao nhất
15. Thống kê theo giới tính
16. Thống kê theo lớp học
17. Tìm học sinh có GPA trên trung bình
18. Tìm theo nhiều điều kiện kết hợp
19. Tìm theo khoảng tuổi
20. Tìm theo khoảng GPA và giới tính

## API Endpoints
- `GET /api/students` - Lấy tất cả học sinh
- `POST /api/students` - Tạo học sinh mới
- `GET /api/students/{id}` - Lấy học sinh theo ID
- `PUT /api/students/{id}` - Cập nhật học sinh
- `DELETE /api/students/{id}` - Xóa học sinh
- `GET /api/students/code/{studentCode}` - Tìm theo mã số
- `GET /api/students/search/name?fullName={name}` - Tìm theo tên
- `GET /api/students/gender/{gender}` - Tìm theo giới tính
- `GET /api/students/status/{status}` - Tìm theo trạng thái
- `GET /api/students/class/{className}` - Tìm theo lớp
- `GET /api/students/grade/{grade}` - Tìm theo khối
- `GET /api/students/gpa-range?minGpa={min}&maxGpa={max}` - Tìm theo khoảng GPA
- `GET /api/students/birth-date-range?startDate={start}&endDate={end}` - Tìm theo khoảng ngày sinh
- `GET /api/students/gpa-greater-than?gpa={gpa}` - Tìm theo GPA lớn hơn
- `GET /api/students/gpa-less-than?gpa={gpa}` - Tìm theo GPA nhỏ hơn
- `GET /api/students/birth-year/{year}` - Tìm theo năm sinh
- `GET /api/students/name-starting-with?pattern={pattern}` - Tìm theo pattern tên
- `GET /api/students/search/address?keyword={keyword}` - Tìm theo địa chỉ
- `GET /api/students/top-gpa` - Học sinh có GPA cao nhất
- `GET /api/students/statistics/gender` - Thống kê theo giới tính
- `GET /api/students/statistics/class` - Thống kê theo lớp
- `GET /api/students/above-average-gpa` - GPA trên trung bình
- `GET /api/students/multiple-conditions?gender={gender}&status={status}&grade={grade}` - Nhiều điều kiện
- `GET /api/students/age-range?minAge={min}&maxAge={max}` - Tìm theo khoảng tuổi
- `GET /api/students/gpa-range-and-gender?minGpa={min}&maxGpa={max}&gender={gender}` - GPA và giới tính

## Cách Chạy
1. `mvn spring-boot:run`
2. Truy cập H2 Console: `http://localhost:8080/h2-console`
3. Test API endpoints

## Dữ Liệu Mẫu
Hệ thống tự động tạo 20 học sinh mẫu khi khởi động.
# Mini API Tuyển Dụng (Spring Boot)

Hệ thống RESTful API quản lý công ty, tin tuyển dụng và hồ sơ ứng tuyển được xây dựng bằng **Java 17** và **Spring Boot 3**.

## 🛠 Công nghệ sử dụng
* **Ngôn ngữ & Framework:** Java 17, Spring Boot 3.x
* **Cơ sở dữ liệu:** MySQL / PostgreSQL
* **Database Migration:** Flyway (`src/main/resources/db/migration`)
* **Truy xuất dữ liệu:** Spring Data JPA, Hibernate
* **Validation & Tiện ích:** Jakarta Validation, Lombok
* **Testing:** JUnit 5, Mockito

---

## ⚙️ Hướng dẫn cài đặt và chạy dự án

### 1. Chuẩn bị môi trường
* Cài đặt **JDK 17+** và **Maven 3.8+** (hoặc dùng `./mvnw` có sẵn trong project).
* Cài đặt **MySQL** (hoặc **PostgreSQL**) và tạo sẵn một database trống, ví dụ: `minijobs_db`.

### 2. Cấu hình kết nối Database
Tạo file `.env` và cập nhật thông tin kết nối. Sau đây là ví dụ:

```properties
DB_URL=jdbc:postgresql://localhost:5432/minijobs
DB_USERNAME=postgres
DB_PASSWORD=abc123
```

### 3. Chạy ứng dụng & Unit Test
Mở terminal tại thư mục gốc của dự án và chạy các lệnh sau:

* **Khởi chạy server:**
  ```bash
  # Trên macOS / Linux
  ./gradlew bootRun

  # Trên Windows (CMD / PowerShell)
  gradlew.bat bootRun
  ```
  Ứng dụng sẽ chạy mặc định tại địa chỉ: `http://localhost:8080`. Khi khởi động, **Flyway** sẽ tự động thực thi các file migration trong `src/main/resources/db/migration` để tạo các bảng `companies`, `jobs`, và `applications`.

* **Chạy bộ kiểm thử (Unit Tests):**
  ```bash
  # Trên macOS / Linux
  ./gradlew test

  # Trên Windows (CMD / PowerShell)
  gradlew.bat test
  ```

---

## 📌 Tài liệu API & Ví dụ Request

### 1. Quản lý Công ty (Companies)
* **Tạo mới công ty:** `POST /companies`
  ```bash
  curl -X POST http://localhost:8080/companies \
    -H "Content-Type: application/json" \
    -d '{
      "name": "TechCorp Vietnam",
      "address": "Phường Sài Gòn, Quận 1, TP. Hồ Chí Minh",
      "website": "https://techcorp.vn"
    }'
  ```
* **Lấy danh sách / chi tiết / cập nhật / xóa:**
    * `GET /companies`
    * `GET /companies/{id}`
    * `PUT /companies/{id}`
    * `DELETE /companies/{id}`

---

### 2. Quản lý Tin tuyển dụng (Jobs)
* **Tạo mới tin tuyển dụng:** `POST /jobs`
  ```bash
  curl -X POST http://localhost:8080/jobs \
    -H "Content-Type: application/json" \
    -d '{
      "title": "Senior Java Backend Developer",
      "description": "Phát triển hệ thống microservices với Spring Boot",
      "salaryFrom": 2000,
      "salaryTo": 3500,
      "location": "Ha Noi",
      "status": "OPEN",
      "companyId": 1
    }'
  ```

* **Tìm kiếm, lọc, phân trang và sắp xếp:** `GET /jobs`
    * **Query Params hỗ trợ:**
        * `keyword`: Tìm theo từ khóa trong tiêu đề/mô tả
        * `location`: Lọc theo địa điểm
        * `status`: Lọc theo trạng thái (`OPEN` hoặc `CLOSED`)
        * `page`: Số trang (mặc định `0`)
        * `size`: Số bản ghi mỗi trang (mặc định `10`)
        * `sort`: Sắp xếp (ví dụ: `salaryTo,desc` hoặc `id,asc`)
    * **Ví dụ Request:**
      ```bash
      curl -X GET "http://localhost:8080/jobs?keyword=Java&location=Ha%20Noi&status=OPEN&page=0&size=5&sort=salaryTo,desc"
      ```

* **Chi tiết / Cập nhật / Xóa Job:**
    * `GET /jobs/{id}`
    * `PUT /jobs/{id}`
    * `DELETE /jobs/{id}`

---

### 3. Nộp hồ sơ ứng tuyển (Applications)
* **Ứng tuyển vào một công việc:** `POST /jobs/{id}/applications`
    * **Điều kiện nghiệp vụ:**
        * Từ chối nếu `Job` không tồn tại (`404 Not Found`).
        * Từ chối nếu `Job` đang ở trạng thái `CLOSED` (`400 Bad Request`).
        * Từ chối nếu `email` đã từng nộp vào `Job` này trước đó (`409 Conflict`).

    * **Ví dụ Request thành công (`201 Created`):**
      ```bash
      curl -X POST http://localhost:8080/jobs/1/applications \
        -H "Content-Type: application/json" \
        -d '{
          "fullName": "Nguyen Van A",
          "email": "nguyenvana@example.com",
          "cvUrl": "https://google.com"
        }'
      ```

    * **Ví dụ Response lỗi chuẩn hóa (`409 Conflict` khi trùng email):**
      ```json
      {
        "status": 409,
        "error": "Conflict",
        "message": "Email này đã ứng tuyển vào vị trí này trước đó.",
        "timestamp": "2026-12-15T11:18:00",
        "validationErrors": null
      }
      ```
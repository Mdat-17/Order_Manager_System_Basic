# Order Manager System

Ứng dụng REST API quản lý đơn hàng, xây dựng bằng Java và Spring Boot. API hỗ trợ tạo, xem, tìm kiếm, cập nhật và xóa đơn hàng.

## Công nghệ

- Java 21
- Spring Boot 4.2
- Spring MVC
- Spring Data JPA
- Bean Validation
- Spring OAuth2 Resource Server (đã thêm dependency, JWT chưa kích hoạt)
- Spring RestClient (thử nghiệm gọi REST API)
- H2 mặc định; có cấu hình profile MySQL
- Flyway cho migration cơ sở dữ liệu MySQL
- Postman để kiểm thử REST API
- Maven Wrapper

## Yêu cầu

- JDK 21
- Không cần cài Maven riêng; dự án có Maven Wrapper
- MySQL chỉ cần thiết nếu chạy với profile `local-mysql`

## Chạy ứng dụng

## Cấu hình và khởi chạy

Dự án hiện sử dụng **MySQL làm cơ sở dữ liệu chính**, được cấu hình thông qua profile `local-mysql`. Flyway được tích hợp để quản lý và cập nhật schema database.

H2 in-memory được giữ lại nhằm phục vụ thử nghiệm và so sánh với MySQL.

Từ thư mục chứa `pom.xml`, khởi chạy ứng dụng bằng lệnh:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=local-mysql"
```

Ứng dụng mặc định chạy tại `http://localhost:8080`.

**Lưu ý:** Cập nhật thông tin kết nối MySQL trong `application-local-mysql.properties` trước khi chạy. Không commit mật khẩu hoặc thông tin kết nối riêng tư lên Git.


## REST API

Các endpoint hiện được cấu hình cho phép truy cập mà không cần xác thực.

| Phương thức | Endpoint | Mô tả |
|---|---|---|
| `GET` | `/api/orders` | Lấy danh sách đơn hàng; có thể truyền `paymentMethod` |
| `GET` | `/api/orders/search` | Tìm kiếm và phân trang |
| `GET` | `/api/orders/{id}` | Lấy đơn hàng theo ID |
| `POST` | `/api/orders` | Tạo đơn hàng |
| `PUT` | `/api/orders/{id}` | Cập nhật đơn hàng |
| `DELETE` | `/api/orders/{id}` | Xóa đơn hàng |

### Tạo đơn hàng

```http
POST /api/orders
Content-Type: application/json
```

```json
{
  "customerName": "Nguyen Van A",
  "productName": "Dien thoai",
  "amount": 12000000,
  "paymentMethod": "Momo"
}
```

Các trường `customerName` (2–50 ký tự), `productName` (2–100 ký tự), `amount` (số dương) và `paymentMethod` là bắt buộc. Thành công trả về `201 Created` cùng đơn hàng vừa tạo.

### Liệt kê và tìm kiếm

```http
GET /api/orders?paymentMethod=Momo
GET /api/orders/search?pageNumber=0&pageSize=25&productName=dien%20thoai&paymentMethod=Momo
```

`pageNumber` bắt đầu từ `0`; kích thước trang mặc định là `25` và tối đa `100`. Kết quả tìm kiếm được sắp xếp theo `amount` tăng dần.

### Cập nhật và xóa

`PUT /api/orders/{id}` nhận JSON với các trường đơn hàng như ví dụ tạo mới. Xóa thành công trả về `204 No Content`.

Nếu không tìm thấy đơn hàng, API trả về `404 Not Found`. Lỗi kiểm tra dữ liệu đầu vào trả về `400 Bad Request`.

## Tìm hiểu và triển khai thử nghiệm Spring RestClient

Triển khai phương thức GET

Dự án đã sử dụng Spring RestClient gọi GET /api/orders tại backend với base URL http://localhost:8080 để lấy danh sách đơn hàng. Response được nhận và đọc dưới dạng chuỗi (String). Việc kiểm thử được thực hiện thông qua lớp OrderClientTest và kiểm tra kết quả trả về trên console.

## OAuth2 / JWT

Dự án đã bổ sung Spring OAuth2 Resource Server và cấu hình issuer-uri. Nhưng Authorization Server chưa được triển khai, JWT chưa được cấp và cơ chế xác thực chưa kích hoạt. Hiện tại, API sử dụng permitAll(), chưa yêu cầu Bearer Token. Việc tích hợp JWT sẽ được thực hiện trong giai đoạn tiếp theo.

# Order Manager System

Ứng dụng quản lý đơn hàng được phát triển bằng Java và Spring Boot trong quá trình học tập, thực hành và xây dựng kỹ năng Backend Development.

Dự án được phát triển theo hướng vừa học kiến thức mới, vừa áp dụng trực tiếp vào một hệ thống thực tế. Qua đó, từng bước mở rộng từ CRUD cơ bản đến REST API, cơ sở dữ liệu, giao diện web, kiểm thử tự động và các thành phần Backend nâng cao.

## Trạng thái dự án

**Đang phát triển và hoàn thiện dần.**

Dự án hiện đã có các chức năng quản lý đơn hàng cơ bản, REST API, giao diện Thymeleaf và tích hợp PostgreSQL. Đồng thời, đang tiếp tục mở rộng các chức năng tìm kiếm, phân trang, kiểm thử tự động và cải thiện kiến trúc ứng dụng.

Một số thành phần như xác thực JWT, tích hợp cổng thanh toán thực tế và cấu hình production an toàn vẫn chưa hoàn thiện.

Đây là dự án học tập và thực hành, không phải hệ thống đã sẵn sàng triển khai production.

## Mục lục

- [Mục tiêu dự án](#mục-tiêu-dự-án)
- [Chức năng](#chức-năng)
- [Công nghệ](#công-nghệ)
- [Cấu trúc dự án](#cấu-trúc-dự-án)
- [Cấu hình và khởi chạy](#cấu-hình-và-khởi-chạy)
- [Sử dụng ứng dụng](#sử-dụng-ứng-dụng)
- [REST API](#rest-api)
- [Cơ sở dữ liệu và migration](#cơ-sở-dữ-liệu-và-migration)
- [Các thành phần mở rộng](#các-thành-phần-mở-rộng)
- [Kiểm thử](#kiểm-thử)
- [Hướng phát triển](#hướng-phát-triển)
- [Giới hạn và lưu ý bảo mật](#giới-hạn-và-lưu-ý-bảo-mật)

## Mục tiêu dự án

- Thực hành xây dựng Backend bằng Java và Spring Boot.
- Áp dụng kiến trúc Controller – Service – Repository.
- Hiểu và thực hành Dependency Injection, Spring Bean và Spring MVC.
- Xây dựng REST API theo các phương thức HTTP và chuẩn hóa phản hồi.
- Làm việc với PostgreSQL, Spring Data JPA và quản lý schema bằng Liquibase.
- Xây dựng giao diện web bằng Thymeleaf và tích hợp với Backend.
- Thực hành kiểm thử API, kiểm thử tích hợp và kiểm thử giao diện tự động.
- Từng bước mở rộng hệ thống theo hướng có thể áp dụng vào các dự án thực tế.

## Chức năng

### Quản lý đơn hàng

- Tạo đơn hàng.
- Xem danh sách đơn hàng.
- Xem chi tiết đơn hàng.
- Cập nhật đơn hàng.
- Xóa đơn hàng.
- Lọc đơn hàng theo phương thức thanh toán.

### Tìm kiếm và xử lý dữ liệu

- Tìm kiếm đơn hàng theo tên sản phẩm.
- Phân trang kết quả.
- Sắp xếp theo số tiền tăng dần.

Các chức năng tìm kiếm và xử lý dữ liệu tiếp tục được mở rộng và kiểm thử trong quá trình phát triển.

### Giao diện web

- Sử dụng Thymeleaf để xây dựng giao diện quản lý đơn hàng.
- Thực hiện các thao tác CRUD thông qua form và bảng dữ liệu.
- Tích hợp giao diện với các chức năng xử lý của Backend.

### Cơ sở dữ liệu

- Lưu trữ dữ liệu đơn hàng bằng PostgreSQL.
- Sử dụng Spring Data JPA để thao tác với database.
- Quản lý thay đổi schema bằng Liquibase.
- Thực hành quan hệ entity và optimistic locking.

## Công nghệ

### Backend

- Java 21
- Spring Boot 4.2.0
- Spring MVC
- Spring Data JPA
- Bean Validation
- Spring Security
- Spring Mail
- Spring RestClient

### Frontend

- Thymeleaf
- Thymeleaf Layout Dialect
- HTML
- CSS

### Database và DevOps

- PostgreSQL 17
- PostgreSQL JDBC Driver
- Liquibase
- Docker
- Docker Compose
- Maven Wrapper

### Testing

- JUnit
- Spring Boot Test
- Testcontainers
- TestNG
- Playwright Java

Các công nghệ được tích hợp và thực hành theo từng giai đoạn phát triển của dự án.

## Cấu trúc dự án

```text
.
├── database/
│   └── migration/                 # Liquibase changelog và changesets
├── src/
│   ├── main/
│   │   ├── java/com/example/order_manager_system/
│   │   │   ├── config/            # Security và RestClient config
│   │   │   ├── controller/        # REST API và Web controllers
│   │   │   ├── dto/               # Data Transfer Objects
│   │   │   ├── entity/            # JPA entities
│   │   │   ├── exception/         # Xử lý lỗi
│   │   │   ├── repository/        # Spring Data repositories
│   │   │   ├── service/           # Business logic và payment services
│   │   │   └── utils/             # Tiện ích xử lý dữ liệu
│   │   └── resources/
│   │       ├── templates/         # Thymeleaf templates
│   │       ├── static/            # CSS và static resources
│   │       └── application*.properties
│   └── test/                      # Unit, integration và UI tests
├── .env.example
├── docker-compose.yml
├── docker-compose.prod.yml
└── pom.xml
```

## Cấu hình và khởi chạy

### Yêu cầu

- JDK 21
- Docker Desktop và Docker Compose
- PowerShell trên Windows
- Chrome nếu chạy Playwright UI tests

Không cần cài Maven riêng vì dự án sử dụng Maven Wrapper.

### 1. Cấu hình PostgreSQL

Từ thư mục chứa `pom.xml`:

```powershell
Copy-Item .env.example .env
notepad .env
```

Cấu hình các biến trong `.env`:

```dotenv
DB_NAME=order_manager
DB_USER=your_local_database_user
DB_PASSWORD=your_local_database_password
```

### 2. Khởi động database

```powershell
docker compose up -d postgres
```

PostgreSQL được mở tại cổng `5432` và dữ liệu được lưu trong Docker named volume.

### 3. Chạy ứng dụng

```powershell
$env:SPRING_DATASOURCE_URL = "jdbc:postgresql://localhost:5432/order_manager"
$env:SPRING_DATASOURCE_USERNAME = "your_local_database_user"
$env:SPRING_DATASOURCE_PASSWORD = "your_local_database_password"

.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=local-postgres"
```

Thay các giá trị mẫu bằng thông tin database thực tế.

Ứng dụng sử dụng Liquibase để quản lý migration và Hibernate để kiểm tra schema theo cấu hình hiện tại.

### Địa chỉ ứng dụng

- Web: http://localhost:8080/
- Danh sách đơn hàng: http://localhost:8080/orders
- REST API: http://localhost:8080/api/orders

## Sử dụng ứng dụng

### Giao diện web

| Endpoint | Chức năng |
|---|---|
| `/` | Trang chủ |
| `/orders` | Danh sách đơn hàng |
| `/orders/add` | Form tạo đơn hàng |
| `/orders/detail/{id}` | Xem chi tiết |
| `/orders/edit/{id}` | Form cập nhật |
| `/orders/delete/{id}` | Xóa đơn hàng qua POST |
| `/orders/search` | Tìm kiếm và phân trang dữ liệu |
| `/users/feedback` | Form phản hồi |

## REST API

Các endpoint hiện tại:

| Method | Endpoint | Chức năng |
|---|---|---|
| GET | `/api/orders` | Lấy danh sách đơn hàng |
| GET | `/api/orders/search` | Tìm kiếm và phân trang |
| GET | `/api/orders/{id}` | Lấy đơn hàng theo ID |
| POST | `/api/orders` | Tạo đơn hàng |
| PUT | `/api/orders/{id}` | Cập nhật đơn hàng |
| DELETE | `/api/orders/{id}` | Xóa đơn hàng |

API tạo đơn hàng sử dụng Bean Validation để kiểm tra dữ liệu đầu vào.

## Cơ sở dữ liệu và migration

Dự án sử dụng PostgreSQL và Spring Data JPA để lưu trữ, truy xuất dữ liệu.

Liquibase được sử dụng để quản lý lịch sử thay đổi schema thông qua các changeset.

Các thành phần dữ liệu chính:

- `CustomerOrder`: Thông tin đơn hàng.
- `OrderShipment`: Thông tin giao hàng và quan hệ với đơn hàng.

Entity có sử dụng `@Version` để thực hành optimistic locking, hỗ trợ phát hiện xung đột khi nhiều transaction cập nhật dữ liệu đồng thời.

## Các thành phần mở rộng

### Payment Service

Thực hành Dependency Injection và nhiều implementation thông qua interface `PaymentService`.

Các implementation mẫu:

- `MomoPayment`
- `BankPayment`
- `CashPayment`

Các service hiện được sử dụng để minh họa cách Spring quản lý bean, lựa chọn implementation và tổ chức business logic.

Chưa tích hợp cổng thanh toán thực tế.

### RestClient

Thực hành sử dụng Spring `RestClient` để gọi REST API và xử lý response từ Backend.

### Email

Thực hành Spring Mail với các chức năng:

- Gửi email văn bản.
- Gửi email HTML.
- Gửi email có tệp đính kèm.
- Xử lý form phản hồi và gửi email.

Các chức năng email hiện mang tính minh họa và thực hành tích hợp.

## Kiểm thử

Dự án đang trong quá trình học tập và mở rộng hệ thống kiểm thử theo từng giai đoạn.

### Các hướng kiểm thử

- Unit Testing: Kiểm thử logic của từng thành phần.
- Integration Testing: Kiểm thử tương tác giữa các thành phần Spring và database.
- API Testing: Kiểm thử các endpoint REST.
- UI Automation Testing: Sử dụng Playwright Java và TestNG để tự động thao tác giao diện web.

### UI Automation Testing với Playwright

Hiện tại, dự án đang tìm hiểu và áp dụng Playwright Java để tự động kiểm thử giao diện web Order Manager.

Các kiến thức đã thực hành:

- Khởi tạo Playwright và mở trình duyệt Chromium.
- Sử dụng Chrome trên máy local để kiểm thử.
- Điều hướng trang web bằng `page.navigate()`.
- Tìm kiếm phần tử HTML bằng `getByLabel()`, `getByRole()`, `getByText()` và CSS Selector thông qua `locator()`.
- Tự động nhập dữ liệu bằng `fill()` và lựa chọn dropdown bằng `selectOption()`.
- Sử dụng `Locator` để tìm dòng đơn hàng trong bảng và thao tác trên các phần tử thuộc dòng đó.
- Kiểm tra kết quả bằng Playwright Assertions.
- Sử dụng TestNG với `@Test`, `@BeforeMethod` và `@AfterMethod` để quản lý quá trình kiểm thử.

### CRUD UI Test

Đã xây dựng bài kiểm thử tự động cho quy trình CRUD đơn hàng trên giao diện web:

| Chức năng | Mô tả |
|---|---|
| Create | Tự động nhập thông tin và tạo đơn hàng |
| Read | Mở và kiểm tra chi tiết đơn hàng |
| Update | Chỉnh sửa thông tin đơn hàng |
| Delete | Xóa đơn hàng và kiểm tra trạng thái sau khi xóa |

Các bài test hiện được tổ chức thành một luồng CRUD liên tiếp, giúp thực hành tự động hóa các thao tác quản lý đơn hàng trên trình duyệt.

### Công nghệ sử dụng

- Java
- Playwright Java
- TestNG
- Chromium / Google Chrome

### Hướng phát triển kiểm thử

- Tiếp tục tìm hiểu Playwright và mở rộng các kịch bản UI Automation.
- Từng bước xây dựng các bài test độc lập cho từng chức năng.
- Bổ sung kiểm tra dữ liệu và kết quả sau mỗi thao tác.
- Mở rộng kiểm thử các luồng nghiệp vụ quan trọng của hệ thống.

## Giới hạn và lưu ý bảo mật

- Dự án đang trong quá trình học tập và phát triển, chưa được harden cho production.
- JWT authentication chưa hoàn thiện.
- Các endpoint hiện chưa được bảo vệ bằng xác thực phù hợp.
- Payment services chưa kết nối cổng thanh toán thực tế.
- Các route email demo cần được bảo vệ và kiểm soát trước khi sử dụng công khai.
- Cấu hình database và SMTP cần được quản lý bằng biến môi trường hoặc secret manager.
- Không commit `.env` hoặc thông tin xác thực thật lên repository.
- Docker Compose production hiện chỉ phục vụ database, chưa phải cấu hình triển khai toàn bộ ứng dụng.
- Một số test cần database hoặc dịch vụ ngoài; cần chuẩn bị môi trường tương ứng trước khi chạy toàn bộ suite.

Dự án sẽ tiếp tục được cập nhật khi các chức năng và kiến thức mới được áp dụng vào hệ thống.

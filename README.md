# LapTrinhWeb - Mục 4 & 5

Dự án Spring Boot với đầy đủ tính năng CRUD, phân trang, tìm kiếm cho Product và Category.

## Tính năng

### Mục 2 (Trang Home)
- Hiển thị tất cả sản phẩm sắp xếp theo giá từ thấp đến cao
- Hiển thị danh sách danh mục
- Xem sản phẩm theo từng danh mục

### Mục 4 (REST API CRUD)
- REST API CRUD cho Category
- REST API CRUD cho Product
- Phân trang cho cả Category và Product
- Tìm kiếm theo tên và mô tả
- Swagger/Springdoc documentation

### Mục 5 (Trang Quản trị Admin)
- Trang quản trị CRUD Category với phân trang và tìm kiếm
- Trang quản trị CRUD Product với phân trang và tìm kiếm
- Form tạo/sửa Category và Product

## Công nghệ sử dụng

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- Spring Web MVC
- Thymeleaf
- PostgreSQL
- Lombok
- Springdoc OpenAPI (Swagger)
- Maven

## Cấu trúc dự án

```
src/main/java/com/example/demo/
├── entity/
│   ├── Category.java       # Entity Category
│   └── Product.java        # Entity Product
├── dto/
│   ├── CategoryDTO.java    # DTO cho Category
│   └── ProductDTO.java     # DTO cho Product
├── repository/
│   ├── CategoryRepository.java  # Repository với pagination/search
│   └── ProductRepository.java   # Repository với pagination/search
├── controller/
│   ├── HomeController.java      # Web controller cho trang home
│   ├── AdminController.java     # Web controller cho trang admin
│   ├── CategoryRestController.java  # REST API cho Category
│   └── ProductRestController.java   # REST API cho Product
├── config/
│   └── SwaggerConfig.java     # Cấu hình Swagger
└── DemoApplication.java

src/main/resources/
├── application.properties  # Cấu hình database
└── templates/
    ├── home.html                  # Trang home
    ├── category-products.html     # Trang sản phẩm theo category
    └── admin/
        ├── categories.html        # Trang quản trị category
        ├── category-form.html     # Form tạo/sửa category
        ├── products.html          # Trang quản trị product
        └── product-form.html      # Form tạo/sửa product
```

## Cài đặt

### Yêu cầu

- JDK 21 trở lên
- PostgreSQL
- Maven

### Cấu hình Database

Đảm bảo PostgreSQL đang chạy và tạo database:

```sql
CREATE DATABASE LapTrinhWeb_Ngay_07_12_2026;
```

Cấu hình trong `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/LapTrinhWeb_Ngay_07_12_2026
spring.datasource.username=postgres
spring.datasource.password=Trieuphupro2006@
```

## Chạy ứng dụng

```bash
# Sử dụng Maven wrapper
./mvnw.cmd spring-boot:run

# Hoặc sử dụng Maven
mvn spring-boot:run
```

## Truy cập ứng dụng

### Web Pages
- Trang Home: http://localhost:8080/
- Sản phẩm theo Category: http://localhost:8080/category/{id}
- Admin Categories: http://localhost:8080/admin/categories
- Admin Products: http://localhost:8080/admin/products

### REST API Documentation
- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/api-docs

## REST API Endpoints

### Category API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/categories` | Get all categories with pagination and search |
| GET | `/api/categories/{id}` | Get category by ID |
| POST | `/api/categories` | Create new category |
| PUT | `/api/categories/{id}` | Update category |
| DELETE | `/api/categories/{id}` | Delete category |

### Product API

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/products` | Get all products with pagination and search |
| GET | `/api/products/sorted-by-price` | Get products sorted by price ascending |
| GET | `/api/products/category/{categoryId}` | Get products by category with pagination and search |
| GET | `/api/products/{id}` | Get product by ID |
| POST | `/api/products` | Create new product |
| PUT | `/api/products/{id}` | Update product |
| DELETE | `/api/products/{id}` | Delete product |

### Query Parameters

- `page`: Page number (default: 0)
- `size`: Page size (default: 10)
- `sortBy`: Sort field (default: id)
- `keyword`: Search keyword for name and description

## Database Schema

### Category
- id (Long, Primary Key)
- name (String, unique, not null)
- description (String)
- created_at (LocalDateTime)
- updated_at (LocalDateTime)

### Product
- id (Long, Primary Key)
- name (String, not null)
- description (String)
- price (Double, not null)
- category_id (Long, Foreign Key, not null)
- created_at (LocalDateTime)
- updated_at (LocalDateTime)

## Sử dụng Swagger

1. Truy cập http://localhost:8080/swagger-ui.html
2. Xem tất cả API endpoints
3. Thử nghiệm API trực tiếp từ giao diện Swagger UI
4. Xem request/response schema cho từng endpoint

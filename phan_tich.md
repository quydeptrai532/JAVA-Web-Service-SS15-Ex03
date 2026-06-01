Phần 1 - Phân tích logic
Nguyên nhân gốc rễ khiến bạn có thể truy cập /products và xem danh sách sản phẩm mà không cần đăng nhập hoàn toàn nằm ở cơ chế Auto-configuration (Cấu hình tự động) của Spring Boot.

Thiếu "Người gác cổng": Spring Boot hoạt động dựa trên các thư viện (dependencies) mà bạn khai báo. Khi project chưa có spring-boot-starter-security, Spring Boot sẽ thiết lập luồng đi của một request HTTP đi thẳng từ Client qua DispatcherServlet và đến thẳng ProductController.

Không có bộ lọc (Filter) bảo mật: Không có thư viện Security đồng nghĩa với việc không có chuỗi bộ lọc SecurityFilterChain nào được tạo ra để đứng ra chặn (intercept) request lại, kiểm tra danh tính (Authentication) hay quyền hạn (Authorization) của người dùng. Mọi URL đều được mặc định coi là công khai (Public).
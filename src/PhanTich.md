1. Vì sao spring-boot-starter-web được gọi là “Starter”?

“Starter” là gói dependency tổng hợp (dependency bundle)
→ Nó gom sẵn nhiều thư viện cần thiết cho một chức năng cụ thể.
spring-boot-starter-web = Starter dành cho xây dựng ứng dụng Web

2. Nó giúp khỏi phải khai báo gì?
 Spring Boot sẽ tự:

Cấu hình Spring MVC
Cấu hình REST API
Tích hợp Jackson (JSON)
Tích hợp Validation
Tự chạy server Tomcat
→ Auto Configuration + Starter = giảm 80–90% cấu hình thủ công



So sánh và Lý do lựa chọn: 
@Secured:

Rất hạn chế, chỉ kiểm tra được danh sách các Role (ví dụ: @Secured("ROLE_ADMIN")).

Không thể tham chiếu đến các tham số của phương thức (như taskId).

Không thể viết các biểu thức logic phức tạp hoặc gọi các service bổ trợ.

@PreAuthorize:

Sử dụng SpEL, cho phép truy cập vào tham số truyền vào phương thức.

Có thể gọi các Spring Beans (Service) để kiểm tra dữ liệu trong cơ sở dữ liệu trước khi thực thi phương thức.

Hỗ trợ các biểu thức logic (hasRole, hasAnyRole, principal, &&, ||).

Kết luận: Ta chọn @PreAuthorize vì nó cho phép thực hiện kiểm tra quyền sở hữu (Ownership check) bằng cách gọi taskService.isTaskOwner(...) ngay tại tầng Controller/Service.
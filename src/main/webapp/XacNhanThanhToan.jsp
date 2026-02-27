<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Xác Nhận Thanh Toán</title>
  <link rel="stylesheet" href="thanhtoan.css">
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>
<body>
  <div class="payment-container">
    <div class="success-box">
      <i class="fa-solid fa-circle-check icon-success"></i>
      <h2><%= request.getAttribute("message") != null ? request.getAttribute("message") : "Thanh Toán Thành Công!" %></h2>
      <p>Cảm ơn bạn đã đặt vé tại <strong>LUXCINE</strong>.</p>
    </div>

    <!-- Tóm tắt đơn hàng -->
    <div class="order-summary">
      <h3>Chi Tiết Hóa Đơn</h3>
      <ul>
        <li><strong>Mã hóa đơn:</strong> <%= request.getAttribute("soHoaDon") %></li>
        <li><strong>Tên phim:</strong> <%= request.getAttribute("tenPhim") %></li>
        <li><strong>Ngày chiếu:</strong> <%= request.getAttribute("ngayChieu") %></li>
        <li><strong>Thời gian:</strong> <%= request.getAttribute("thoiGian") %></li>
        <li><strong>Phòng:</strong> <%= request.getAttribute("phong") %></li>
        <li><strong>Ghế:</strong> <%= request.getAttribute("dsGhe") %></li>
        <li><strong>Loại vé:</strong> <%= request.getAttribute("dsLoaiVe") %></li>
        <li><strong>Bắp nước:</strong> <%= request.getAttribute("dsBapNuoc") %></li>
      </ul>
      <div class="total-box">
        <span>Tổng cộng:</span> 
        <span>
          <%= request.getParameter("tongTien") != null 
                ? String.format("%,d VND", Long.parseLong(request.getParameter("tongTien").replaceAll("[^\\d]", "")))
                : "0 VND" %>
        </span>
      </div>
    </div>

    <div class="btn-group">
      <a href="TrangChuController" class="btn btn-confirm"><i class="fa-solid fa-house"></i> Trang Chủ</a>
      <a href="#" class="btn btn-cancel"><i class="fa-solid fa-ticket"></i> Xem Vé Của Tôi</a>
    </div>
  </div>
</body>
</html>

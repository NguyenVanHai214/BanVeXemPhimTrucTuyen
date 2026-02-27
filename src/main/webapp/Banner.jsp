<%@page import="TaiKhoanModal.taikhoan"%>
<%@page import="java.util.ArrayList"%>
<%@page import="BannerModal.bannerbo"%>
<%@page import="BannerModal.banner"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Quản lý Banner - Luxcine</title>
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Anton&display=swap" rel="stylesheet">
  <script src="https://code.iconify.design/2/2.2.1/iconify.min.js"></script>
  <link rel="stylesheet" href="trangchuAdmin.css">
  <link rel="stylesheet" href="banner.css">
  <script src="https://code.iconify.design/2/2.2.1/iconify.min.js"></script>
</head>
<body>
<%
    request.setCharacterEncoding("utf-8");
    response.setCharacterEncoding("utf-8");

    bannerbo bnbo = new bannerbo();
    ArrayList<banner> ds = null;
    try {
        ds = bnbo.getBanner();
    } catch (Exception e) {
        e.printStackTrace();
    }
%>

  <div class="main">
    <!-- HEADER -->
    <header class="header">
      <nav class="header__navbar">
        <ul class="header_navbar-list">
          <li class="header_navbar-item"><a href="TrangChuAdminController"><img src="image/logo.png"alt=""></a></li>
          <li class="header_navbar-item"><a href="TrangChuAdminController" class="nav-link">TRANG CHỦ</a></li>
          <li class="header_navbar-item has-dropdown">
            THỂ LOẠI
            <ul class="dropdown-menu">
              <li><a href="#">Hành động</a></li>
              <li><a href="#">Kinh dị</a></li>
              <li><a href="#">Tình cảm</a></li>
              <li><a href="#">Hài hước</a></li>
              <li><a href="#">Hoạt hình</a></li>
            </ul>
          </li>
          <li class="header_navbar-item">ĐẶT VÉ NGAY</li>
          <li class="header_navbar-item">DỊCH VỤ</li>
        </ul>
        <ul class="header_navbar-list">
          <li class="header_navbar-item">
            <div class="search-box">
              <input class="header_search-input" type="search" placeholder="Tìm phim...">
              <i class="fa-solid fa-magnifying-glass search-icon"></i>
            </div>
          </li>
          <%
			if (session.getAttribute("dn") != null) {
		   %>
			<li class="header_navbar-item has-dropdown">
				<%taikhoan tk = (taikhoan)session.getAttribute("dn"); %>
				<button type="button" class="input-output"><i class="fa-solid fa-user"></i> <%=tk.getHoTen() %>
					<ul class="dropdown-menu">
	                     <li><a href="DangXuatController"><i class="fas fa-sign-out-alt"></i> Đăng Xuất</a></li>
	                </ul>
				</button>
			</li>
			<%
				} else {
			%>
		    <li class="header_navbar-item">
				<form method="post" action="DangNhapController">
					<button type="submit" class="input-output">
						<i class="fa-solid fa-user"></i> Đăng Nhập
					</button>
				</form>
			</li>
			<% } %>
        </ul>
      </nav>
    </header>

    <div class="container">
      <!-- SIDEBAR -->
      <aside class="sidebar">
        <nav class="nav">
          <a href="QuanLiPhimController"><i class="fas fa-clapperboard"></i> Quản lý Phim</a>
          <a href="HoaDonController"><i class="fas fa-receipt"></i> Quản lý Hóa Đơn</a>
          <a href="LichChieuController"><i class="fas fa-calendar-alt"></i> Lịch Chiếu</a>
          <a href="PhongChieuController"><i class="fas fa-tv"></i> Phòng Chiếu</a>
          <a href="BapNuocController"><span class="iconify" data-icon="mdi:popcorn" data-width="24"></span> Bắp Và Nước</a>
          <a href="BannerController"><i class="fa-solid fa-film"></i> Banner</a>
          <a href="TaiKhoanController"><i class="fas fa-users"></i> Tài Khoản</a>
          <a href="KhuyenMaiController"><i class="fas fa-tags"></i> Khuyến Mãi</a>
          <a href="GheController"><i class="fas fa-couch"></i> Quản Lí Ghế</a>
          <a href="LoaiVeController"><i class="fas fa-ticket-alt"></i> Loại Vé</a>
          <a href="#"><i class="fas fa-chart-line"></i> Thống Kê</a>
        </nav>
      </aside>

      <!-- CONTENT -->
      <main class="content">
        <h2>Quản Lý Banner</h2>

        <!-- FORM THÊM BANNER -->
        <form action="BannerController" method="post" enctype="multipart/form-data">
          <div class="form-group">
            <label>Tải Ảnh:</label>
            <input type="file" name="txtanh" required>
          </div>
          <button type="submit" class="btn-add">Thêm Banner</button>
        </form>

        <!-- DANH SÁCH BANNER -->
        <h2>Danh Sách Banner</h2>
        <table class="suatchieu-table">
          <thead>
            <tr>
              <th>Hình Ảnh</th>
              <th>Đường Dẫn Ảnh</th>
              <th>Chức Năng</th>
            </tr>
          </thead>
          <tbody>
          <%
            if (ds != null && !ds.isEmpty()) {
              for (banner b : ds) {
          %>
            <tr>
              <td class="img_banner"><img src="<%= b.getAnh() %>" alt="Banner" width="200"></td>
              <td><%= b.getAnh() %></td>
              <td>
                <a href="BannerController?putXoa=<%= b.getId() %>">
				    <button class="btn-delete">Xoá</button>
				</a>

              </td>
            </tr>
          <%
              }
            } else {
          %>
            <tr>
              <td colspan="3">Chưa có banner nào</td>
            </tr>
          <%
            }
          %>
          </tbody>
        </table>
      </main>
    </div>
  </div>
</body>
</html>

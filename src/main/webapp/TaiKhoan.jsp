<%@page import="TaiKhoanModal.taikhoan"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Quản lý Suất Chiếu - Luxcine</title>
  <meta name="viewport" content="width=device-width, initial-scale=1.0">

  <!-- Font & Icon -->
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Anton&display=swap" rel="stylesheet">
  <script src="https://code.iconify.design/2/2.2.1/iconify.min.js"></script>
  <!-- CSS -->
  <link rel="stylesheet" href="trangchuAdmin.css">
  <link rel="stylesheet" href="taikhoan.css">
</head>
<body>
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
              <form action="TaiKhoanController" method="get">
			  		<input class="header_search-input" type="search" name="keyTimkiem" placeholder="Tìm tài khoản...">
					<button type="submit" class="search-icon">
					    <i class="fa-solid fa-magnifying-glass"></i>
					</button>
				</form>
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
        <h2>Danh sách Tài Khoản</h2>
        <%
		    String thongbao = (String) request.getAttribute("thongbao");
		    if (thongbao != null) {
		%>
		  <div id="thongbao" class="alert-box">
		    <%= thongbao %>
		  </div>
		<%
		    }
		%>
        <table class="suatchieu-table">
          <thead>
            <tr>
              <th>Họ Và Tên</th>
              <th>Tên Đăng Nhập</th>
              <th>Email</th>
              <th>Mật Khẩu</th>
              <th>Vai Trò</th>
              <th>Ngày Đăng Kí</th>
              <th>Chức Năng</th>
            </tr>
          </thead>
          <tbody>
          <%
          	ArrayList<taikhoan> dsTaiKhoan = (ArrayList<taikhoan>) request.getAttribute("dsTaiKhoan");
          	for(taikhoan tk : dsTaiKhoan){
          %>
            <tr>
              <td><%=tk.getHoTen() %></td>
              <td><%=tk.getTenDangNhap() %></td>
              <td><%=tk.getEmail() %></td>
              <td><%=tk.getMatKhau() %></td>
              <td><%=tk.getVaiTro() %></td>
              <td><%=tk.getNgayDangKy() %></td>
              <td>
                <form action="TaiKhoanController" method="post">
                	<button type="button" class="btn-edit" onclick="hienFormSua('<%=tk.getHoTen()%>', '<%=tk.getTenDangNhap()%>', '<%=tk.getEmail()%>', '<%=tk.getMatKhau()%>','<%=tk.getNgayDangKy()%>')">
  						Sửa
					</button>
                	<button class="btn-delete" name="putXoa" value="<%=tk.getTenDangNhap()%>">Xoá</button>
                </form>
              </td>
            </tr>
            <%} %>
          </tbody>
        </table>
      </main>
      <!-- FORM SỬA SUẤT CHIẾU -->
		<div id="form_sua">
		  <div class="form-box" id="form-sua">
		    <form action="TaiKhoanController" method="post">
		      <h3>Sửa Tài Khoản</h3>
		      <div class="form-group">
		        <label>Họ Và Tên:</label>
		        <input type="text" name="hoten" id="sua-hoten" readonly>
		      </div>
		      <div class="form-group">
		        <label>Tên Đăng Nhập:</label>
		        <input type="text" name="tendangnhap" id="sua-tendangnhap">
		      </div>
		      <div class="form-group">
		        <label>Email:</label>
		        <input type="email" name="email" id="sua-email">
		      </div>
		      <div class="form-group">
		        <label>Mật Khẩu:</label>
		        <input type="text" name="matkhau" id="sua-matkhau">
		      </div>
		      <div class="form-group">
		        <label>Vai Trò:</label>
		        <input type="text" name="vaitro" id="sua-vaitro">
		      </div>
		      <div class="form-group">
		        <label>Ngày Đăng Kí:</label>
		        <input type="text" name="ngaydangki" id="sua-ngaydangki">
		      </div>
		      <div class="form-buttons">
		        <button type="submit" class="btn-edit" name="putCapNhat">Cập nhật</button>
		        <button type="button" class="btn-cancel" onclick="closeFormSua()">Hủy</button>
		      </div>
		    </form>
		  </div>
	</div>
    </div>
  </div>
  <script>
	 setTimeout(function() {
		  var tb = document.getElementById("thongbao");
		  if (tb) {
		  tb.style.display = "none";
	  }
	 }, 3000);
	</script>
	<script>
	  function openFormSua(row) {
	    const cells = row.querySelectorAll("td");
	    document.getElementById("sua-hoten").value = cells[0].innerText;
	    document.getElementById("sua-tendangnhap").value = cells[1].innerText;
	    document.getElementById("sua-email").value = cells[2].innerText;
	    document.getElementById("sua-matkhau").value = cells[3].innerText;
	    document.getElementById("sua-vaitro").value = cells[4].innerText;
	    document.getElementById("sua-ngaydangki").value = cells[5].innerText;
	    document.getElementById("form_sua").style.display = "flex";
	  }
	
	  function closeFormSua() {
	    document.getElementById("form_sua").style.display = "none";
	  }
	
	  document.querySelectorAll(".btn-edit").forEach(button => {
	    button.addEventListener("click", function () {
	      const row = this.closest("tr");
	      openFormSua(row);
	    });
	  });
	</script>
  
</body>
</html>

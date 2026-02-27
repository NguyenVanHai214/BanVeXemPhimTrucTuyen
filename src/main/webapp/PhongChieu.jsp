<%@page import="TaiKhoanModal.taikhoan"%>
<%@page import="PhongChieuModel.phongchieu"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Quản lý Phòng Chiếu - Luxcine</title>
  <meta name="viewport" content="width=device-width, initial-scale=1.0">

  <!-- Font & Icon -->
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Anton&display=swap" rel="stylesheet">
  <script src="https://code.iconify.design/2/2.2.1/iconify.min.js"></script>

  <!-- CSS -->
  <link rel="stylesheet" href="trangchuAdmin.css">
  <link rel="stylesheet" href="phongchieu.css">
</head>
<body>
  <div class="main">
    <!-- HEADER -->
    <header class="header">
      <nav class="header__navbar">
        <ul class="header_navbar-list">
          <li class="header_navbar-item"><img src="image/logo.png" alt="Logo Luxcine"></li>
          <li class="header_navbar-item">TRANG CHỦ</li>
          <li class="header_navbar-item">ĐẶT VÉ NGAY</li>
          <li class="header_navbar-item">DỊCH VỤ</li>
        </ul>
        <ul class="header_navbar-list">
          <li class="header_navbar-item">
            <div class="search-box">
              <input class="header_search-input" type="search" placeholder="Tìm phòng...">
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
        <h2>Quản Lý Phòng Chiếu</h2>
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
        <!-- FORM nhập phòng chiếu -->
        <div class="form-box">
          <form action="PhongChieuController" method="post">
          	<div class="form-group">
            	<label>Mã Phòng:</label>
            	<input type="text" name="maphong" placeholder="Nhập mã phòng">
          	</div>
          	<div class="form-group">
            	<label>Tên Phòng:</label>
            	<input type="text" name="tenphong" placeholder="Nhập tên phòng">
          	</div>
          	<div class="form-group">
            	<label>Số Lượng Ghế:</label>
            	<input type="number" name="soluongghe" placeholder="Nhập số lượng ghế">
          	</div>
          	<button class="btn-add" name="putThem">Thêm</button>
          </form>
        </div>
        <!-- BẢNG phòng chiếu -->
        <h2>Danh sách Phòng Chiếu</h2>
        <table class="suatchieu-table">
          <thead>
            <tr>
              <th>Mã Phòng</th>
              <th>Tên Phòng</th>
              <th>Số Lượng Ghế</th>
              <th>Chức Năng</th>
            </tr>
          </thead>
          <tbody>
          <%
          	ArrayList<phongchieu> dsPhongChieu = (ArrayList<phongchieu>)request.getAttribute("dsPhongChieu");
          	for(phongchieu pc : dsPhongChieu){
          %>
            <tr>
              <td><%=pc.getMaPhong()%></td>
              <td><%=pc.getTenPhong() %></td>
              <td><%=pc.getSoLuongGhe() %></td>
              <td>
                <form action="PhongChieuController" method="post">
                	<input type="hidden" name="maphong" value="<%=pc.getMaPhong()%>">
                	<button type="button" class="btn-edit" onclick="hienFormSua('<%=pc.getMaPhong()%>', '<%=pc.getTenPhong()%>', '<%=pc.getSoLuongGhe()%>')">
  						Sửa
					</button>
                	<button class="btn-delete" name="putXoa">Xoá</button>
                </form>
              </td>
            </tr>
            <%
          	}
            %>
          </tbody>
        </table>
      </main>

      <!-- FORM SỬA phòng chiếu -->
      <div class="edit-form-overlay" id="editForm">
        <form action="PhongChieuController" method="post">
        	<div class="edit-form">
	          <h3>Sửa Phòng Chiếu</h3>
	          <div class="form-group">
	            <label>Mã Phòng:</label>
	            <input type="text" name="maphong" id="editMaPhong" readonly>
	          </div>
	          <div class="form-group">
	            <label>Tên Phòng:</label>
	            <input type="text" name="tenphong" id="editTenPhong">
	          </div>
	          <div class="form-group">
	            <label>Số Lượng Ghế:</label>
	            <input type="number" name="soluongghe" id="editSoLuongGhe">
	          </div>
	          <div class="edit-form-buttons">
	            <button class="btn-save" name="putCapNhat">Cập Nhật</button>
	            <button class="btn-cancel" onclick="closeEditForm()">Hủy</button>
	          </div>
	        </div>
        </form>
      </div>

    </div>
  </div>

<script>
  const editForm = document.getElementById("editForm");
  const editInputs = {
    maPhong: document.getElementById("editMaPhong"),
    tenPhong: document.getElementById("editTenPhong"),
    soLuongGhe: document.getElementById("editSoLuongGhe")
  };

  function openEditForm(row) {
    const cells = row.querySelectorAll("td");
    editInputs.maPhong.value = cells[0].innerText;
    editInputs.tenPhong.value = cells[1].innerText;
    editInputs.soLuongGhe.value = cells[2].innerText;

    editForm.style.display = "flex";
  }

  function closeEditForm() {
    editForm.style.display = "none";
  }

  // Gắn sự kiện cho nút "Sửa"
  document.querySelectorAll(".btn-edit").forEach(button => {
    button.addEventListener("click", function () {
      const row = this.closest("tr");
      openEditForm(row);
    });
  });
</script>
</body>
</html>

<%@page import="TaiKhoanModal.taikhoan"%>
<%@page import="BapNuocModal.bapnuoc"%>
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
  <link rel="stylesheet" href="bapnuoc.css">
</head>
<body>
  <div class="main">
    <!-- HEADER -->
    <header class="header">
      <nav class="header__navbar">
        <ul class="header_navbar-list">
          <li class="header_navbar-item"><img src="image/logo.png" alt="Logo Luxcine"></li>
          <li class="header_navbar-item">TRANG CHỦ</li>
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
            <h2>Quản Lý Combo Bắp & Nước</h2>
            <!-- FORM thêm combo -->
            <form action="BapNuocController" method="post" enctype="multipart/form-data">
            	<div class="form-box">
	                <div class="form-group">
		                <label>Mã Combo:</label>
		                <input type="text" name="macombo" placeholder="Nhập mã combo">
	                </div>
	                <div class="form-group">
		                <label>Tên Combo:</label>
		                <input type="text" name="tencombo" placeholder="Nhập tên combo">
	                </div>
	                <div class="form-group">
		                <label>Mô Tả:</label>
		                <input type="text" name="mota" placeholder="Nhập mô tả combo">
	                </div>
	                <div class="form-group">
		                <label>Giá:</label>
		                <input type="number" name="gia" placeholder="Nhập giá combo">
	                </div>
	                <div class="form-group">
		                <label>Hình Ảnh:</label>
		                <input name="hinhanh" type="file">
	                </div>
	                <button class="btn-save">Lưu</button>
            	</div>
            </form>

            <!-- Bảng danh sách combo -->
            <h2>Danh Sách Combo</h2>
            <table class="suatchieu-table">
                <thead>
                <tr>
                    <th>Hình Ảnh</th>
                    <th>Mã Combo</th>
                    <th>Tên Combo</th>
                    <th>Mô Tả</th>
                    <th>Giá</th>
                    <th>Chức Năng</th>
                </tr>
                </thead>
                <tbody>
                <%
                ArrayList<bapnuoc> ds = (ArrayList<bapnuoc>) request.getAttribute("dsBapNuoc");
                for(bapnuoc bn : ds) {
                %>
                <tr>
                    <td><img src="<%=bn.getHinhAnh() %>" style="width:80px; border-radius:6px;"></td>
                    <td><%=bn.getMaCombo() %></td>
                    <td><%=bn.getTenCombo() %></td>
                    <td><%=bn.getMoTa() %></td>
                    <td><%=bn.getGia() %></td>
                    <td>
                    	<form action="BapNuocController" method="post">
	                    	<button type="button" class="btn-edit" onclick="openEditForm('<%= bn.getMaCombo() %>')">Sửa</button>
	                    	<input type="hidden" name="macombo" value="<%=bn.getMaCombo()%>">
	                    	<button class="btn-delete" name="putXoa">Xoá</button>
	                    </form>
                    </td>
                </tr>
                <%}%>
                </tbody>
            </table>
        </main>
        <!-- FORM SỬA combo-->
        <div class="edit-form-overlay" id="editForm">
          <div class="edit-form">
            <form action="BapNuocController" method="post"  enctype="multipart/form-data">
			    <h3>Sửa Combo Bắp & Nước</h3>
			    <div class="form-group">
			        <label>Hình Ảnh:</label>
			        <input type="file" id="editHinhAnh" name="hinhanh">
			        <input type="hidden" id="anhcu" name="anhcu">
			    </div>
			    <div class="form-group">
			        <label>Mã Combo:</label>
			        <input type="text" id="editMaCombo" name="macombo" readonly>
			    </div>
			    <div class="form-group">
			        <label>Tên Combo:</label>
			        <input type="text" id="editTenCombo" name="tencombo">
			    </div>
			    <div class="form-group">
			        <label>Mô Tả:</label>
			        <input type="text" id="editMoTa" name="mota">
			    </div>
			    <div class="form-group">
			        <label>Giá:</label>
			        <input type="number" id="editGia" name="gia">
			    </div>
			    <div class="edit-form-buttons">
			        <button  type="submit" name="putCapNhat" value="1" class="btn-save">Lưu</button>
			        <button type="button" class="btn-cancel" onclick="closeEditForm()">Hủy</button>
			    </div>
			</form>
          </div>
        </div>
    </div>
  </div>
  <script>
    const editForm = document.getElementById("editForm");
    const editInputs = {
      maCombo: document.getElementById("editMaCombo"),
      tenCombo: document.getElementById("editTenCombo"),
      moTa: document.getElementById("editMoTa"),
      gia: document.getElementById("editGia"),
      hinhAnh: document.getElementById("editHinhAnh")
    };

    function openEditForm(row) {
        const cells = row.querySelectorAll("td");
        document.getElementById("editMaCombo").value = cells[1].innerText;
        document.getElementById("editTenCombo").value = cells[2].innerText;
        document.getElementById("editMoTa").value = cells[3].innerText;
        document.getElementById("editGia").value = cells[4].innerText;

        const imgTag = cells[0].querySelector("img");
        document.getElementById("anhcu").value = imgTag.getAttribute("src"); // lưu ảnh cũ

        editForm.style.display = "flex";
    }
    function closeEditForm() {
      editForm.style.display = "none";
    }

    document.querySelectorAll(".btn-edit").forEach(button => {
      button.addEventListener("click", function () {
        const row = this.closest("tr");
        openEditForm(row);
      });
    });
  </script>
</body>
</html>

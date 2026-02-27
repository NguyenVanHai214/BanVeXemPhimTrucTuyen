<%@page import="TaiKhoanModal.taikhoan"%>
<%@page import="GheModal.ghe"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Quản lý Ghế - Luxcine</title>
  <meta name="viewport" content="width=device-width, initial-scale=1.0">

  <!-- Font & Icon -->
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Anton&display=swap" rel="stylesheet">
  <script src="https://code.iconify.design/2/2.2.1/iconify.min.js"></script>

  <!-- CSS -->
  <link rel="stylesheet" href="trangchuAdmin.css">
  <link rel="stylesheet" href="phongchieu.css">
  <link rel="stylesheet" href="quanlighe.css">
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
              <form action="GheController" method="post">
              	<input class="header_search-input" name="keyTimkiem" type="search" placeholder="Tìm ghế...">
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
        <h2>Quản Lý Ghế</h2>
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
        
        <!-- FORM nhập ghế -->
        <div class="form-box">
          <form action="GheController" method="post">
          	<div class="form-group">
            	<label>Mã Ghế:</label>
            	<input type="text" name="maghe" placeholder="Nhập mã ghế">
          	</div>
          	<div class="form-group">
            	<label>Mã Phòng:</label>
            	<input type="text" name="maphong" placeholder="Nhập mã phòng">
          	</div>
          	<div class="form-group">
            	<label>Loại Ghế:</label>
            	<select name="loaighe">
              		<option value="Ghế đơn">Ghế đơn</option>
              		<option value="Ghế đôi">Ghế đôi</option>
            	</select>
         	</div>
          	<div class="form-group">
            	<label>Trạng Thái:</label>
            	<select name="trangthai">
              		<option value="Trống">Trống</option>
              		<option value="Đã đặt">Đã đặt</option>
            	</select>
          	</div>
          	<button class="btn-add" name="putThem">Thêm</button>
          </form>
        </div>

        <!-- BẢNG ghế -->
        <h2>Danh sách Ghế</h2>
        <table class="suatchieu-table">
          <thead>
            <tr>
              <th>Mã Ghế</th>
              <th>Mã Phòng</th>
              <th>Loại Ghế</th>
              <th>Trạng Thái</th>
              <th>Chức Năng</th>
            </tr>
          </thead>
          <tbody>
          <%
          ArrayList<ghe> dsGhe = (ArrayList<ghe>)request.getAttribute("dsGhe");
          for(ghe g : dsGhe){
          %>
            <tr>
              <td><%=g.getMaGhe()%></td>
              <td><%=g.getMaPhong()%></td>
              <td><%=g.getLoaiGhe() %></td>
              <td><%=g.getTrangThai() %></td>
              <td>
                <form action="GheController" method="post">
                	<input type="hidden" name="maghe" value="<%=g.getMaGhe()%>">
                	<button type="button" class="btn-edit" onclick="hienFormSua('<%=g.getMaGhe()%>', '<%=g.getMaPhong()%>', '<%=g.getLoaiGhe()%>', '<%=g.getTrangThai()%>')">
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

      <!-- FORM SỬA ghế -->
      <div class="edit-form-overlay" id="editForm">
        <form action="GheController" method="post">
        	<div class="edit-form">
	          <h3>Sửa Ghế</h3>
	          <div class="form-group">
	            <label>Mã Ghế:</label>
	            <input type="text" name="maghe" id="editMaGhe" readonly>
	          </div>
	          <div class="form-group">
	            <label>Mã Phòng:</label>
	            <input type="text" name="maphong" id="editMaPhong">
	          </div>
	          <div class="form-group">
	            <label>Loại Ghế:</label>
	            <select id="editLoaiGhe" name="loaighe">
	              <option value="Ghế đơn">Ghế đơn</option>
	              <option value="Ghế đôi">Ghế đôi</option>
	            </select>
	          </div>
	          <div class="form-group">
	            <label>Trạng Thái:</label>
	            <select id="editTrangThai" name="trangthai">
	              <option value="Trống">Trống</option>
	              <option value="Đã đặt">Đã đặt</option>
	            </select>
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
    maGhe: document.getElementById("editMaGhe"),
    maPhong: document.getElementById("editMaPhong"),
    loaiGhe: document.getElementById("editLoaiGhe"),
    trangThai: document.getElementById("editTrangThai")
  };

  function openEditForm(row) {
    const cells = row.querySelectorAll("td");
    editInputs.maGhe.value = cells[0].innerText;
    editInputs.maPhong.value = cells[1].innerText;
    editInputs.loaiGhe.value = cells[2].innerText;
    editInputs.trangThai.value = cells[3].innerText;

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

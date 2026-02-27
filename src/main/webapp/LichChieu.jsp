<%@page import="TaiKhoanModal.taikhoan"%>
<%@page import="LichChieuModal.lichchieu"%>
<%@page import="LoaiModal.loai"%>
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
  <link rel="stylesheet" href="lichchieu.css">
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
			<%
				ArrayList<loai> dsloai = (ArrayList<loai>) request.getAttribute("dsloai");
				for(loai l : dsloai){
				%>
					<li><a href="TrangChuController?ml=<%=l.getMaTheLoai()%>"><%=l.getTenTheLoai()%></a></li>
				<%}%>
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
        <h2>Quản Lý Suất Chiếu</h2>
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
        <!-- FORM nhập suất chiếu -->
        <div class="form-box">
         <form action="LichChieuController" method="post">
         	  <div class="form-group">
	            <label>Mã Lịch Chiếu:</label>
	            <input  type="text" name="malichchieu" placeholder="Nhập mã lịch chiếu">
	          </div>
	          <div class="form-group">
	            <label>Mã Phim:</label>
	            <input type="text" name="maphim" placeholder="Nhập mã phim">
	          </div>
	          <div class="form-group">
	            <label>Ngày Chiếu:</label>
	            <input type="text" name="ngaychieu" placeholder="Nhập ngày chiếu">
	          </div>
	          <div class="form-group">
	            <label>Giờ Chiếu:</label>
	            <input type="text" name="giochieu" placeholder="Nhập giờ chiếu">
	          </div>
	          <div class="form-group">
	            <label>Mã Phòng:</label>
	            <input type="text" name="maphong" placeholder="Nhập mã phòng">
	          </div>
	          <button type="submit" class="btn-add" name="putThem">Thêm</button>
         </form>
        </div>

        <!-- BẢNG suất chiếu -->
        <h2>Danh sách Suất Chiếu</h2>
        <table class="suatchieu-table">
          <thead>
            <tr>
              <th>Mã Lịch Chiếu</th>
              <th>Mã Phim</th>
              <th>Ngày Chiếu</th>
              <th>Giờ Chiếu</th>
              <th>Phòng Chiếu</th>
              <th>Chức Năng</th>
            </tr>
          </thead>
          <tbody>
          <%
          ArrayList<lichchieu> dsLichChieu = (ArrayList<lichchieu>) request.getAttribute("dsLichChieu");
          for(lichchieu lc : dsLichChieu){
          %>
            <tr>
              <td><%=lc.getMaLichChieu() %></td>
              <td><%=lc.getMaPhim() %></td>
              <td><%=lc.getNgayChieu() %></td>
              <td><%=lc.getGioChieu() %></td>
              <td><%=lc.getMaPhong() %></td>
              <td>
                <form action="LichChieuController" method="post">
                	<input type="hidden" name="malichchieu" value="<%=lc.getMaLichChieu()%>">
                	<input type="hidden" name="action" value="editForm">
                	<button type="button" class="btn-edit" onclick="hienFormSua('<%=lc.getMaLichChieu()%>', '<%=lc.getMaPhim()%>', '<%=lc.getNgayChieu()%>', '<%=lc.getGioChieu()%>'), '<%=lc.getMaPhong()%>')">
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
      <!-- FORM SỬA SUẤT CHIẾU -->
	<div id="form_sua">
	  <div class="form-box" id="form-sua">
	    <form action="LichChieuController" method="post">
	      <h3>Sửa Suất Chiếu</h3>
	      <div class="form-group">
	        <label>Mã Lịch Chiếu:</label>
	        <input type="text" name="malichchieu" id="sua-malichchieu" readonly>
	      </div>
	      <div class="form-group">
	        <label>Mã Phim:</label>
	        <input type="text" name="maphim" id="sua-maphim">
	      </div>
	      <div class="form-group">
	        <label>Ngày Chiếu:</label>
	        <input type="text" name="ngaychieu" id="sua-ngaychieu">
	      </div>
	      <div class="form-group">
	        <label>Giờ Chiếu:</label>
	        <input type="text" name="giochieu" id="sua-giochieu">
	      </div>
	      <div class="form-group">
	        <label>Mã Phòng:</label>
	        <input type="text" name="maphong" id="sua-maphong">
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
	    document.getElementById("sua-malichchieu").value = cells[0].innerText;
	    document.getElementById("sua-maphim").value = cells[1].innerText;
	    document.getElementById("sua-ngaychieu").value = cells[2].innerText;
	    document.getElementById("sua-giochieu").value = cells[3].innerText;
	    document.getElementById("sua-maphong").value = cells[4].innerText;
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

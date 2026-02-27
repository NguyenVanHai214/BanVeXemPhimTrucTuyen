<%@page import="LoaiVeModal.loaive"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Quản lý Loại Vé - Luxcine</title>
  <meta name="viewport" content="width=device-width, initial-scale=1.0">

  <!-- Font & Icon -->
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Anton&display=swap" rel="stylesheet">
  <script src="https://code.iconify.design/2/2.2.1/iconify.min.js"></script>
  <!-- CSS -->
  <link rel="stylesheet" href="trangchuAdmin.css">
  <link rel="stylesheet" href="quanliphim.css">
  <link rel="stylesheet" href="loaive.css">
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
              <input class="header_search-input" type="search" placeholder="Tìm loại vé...">
              <i class="fa-solid fa-magnifying-glass search-icon"></i>
            </div>
          </li>
          <li class="header_navbar-item"><button><i class="fa-solid fa-user"></i> Đăng Nhập</button></li>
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
        <h2>Quản Lý Loại Vé</h2>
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
        <!-- FORM nhập loại vé -->
        <form action="LoaiVeController" method="post">
        	<div class="form-box">
	          <div class="form-group">
	            <label>Mã Loại Vé:</label>
	            <input type="text" name="maloaive" placeholder="Nhập mã loại vé">
	          </div>
	          <div class="form-group">
	            <label>Mã Phim:</label>
	            <input type="text" name="maphim" placeholder="Nhập mã phim">
	          </div>
	          <div class="form-group">
	            <label>Tên Loại Vé:</label>
	            <input type="text" name="tenloaive" placeholder="Nhập tên loại vé">
	          </div>
	          <div class="form-group">
	            <label>Giá:</label>
	            <input type="text" name="gia" placeholder="Nhập giá vé">
	          </div>
	          <button class="btn-add" name="putThem">Thêm Vé</button>
	        </div>
        </form>
        <!-- BẢNG loại vé -->
        <h2>Danh sách Loại Vé</h2>
        <table class="love-table">
          <thead>
            <tr>
              <th>Mã Loại Vé</th>
              <th>Mã Phim</th>
              <th>Tên Loại Vé</th>
              <th>Giá</th>
              <th>Chức Năng</th>
            </tr>
          </thead>
          <tbody>
          <%
          ArrayList<loaive> ds = (ArrayList<loaive>) request.getAttribute("dsloaiVe");
          for(loaive lv : ds){
          %>
            <tr>
              <td><%=lv.getMaLoaiVe() %></td>
              <td><%=lv.getMaPhim() %></td>
              <td><%=lv.getTenLoaiVe() %></td>
              <td><%=lv.getGia()%></td>
              <td>
                <form action="LoaiVeController" method="post">
                	<input type="hidden" name="maloaive" value="<%=lv.getMaLoaiVe()%>">
                	<button type="button" class="btn-edit">Sửa</button>
                	<button class="btn-delete" name="putXoa">Xoá</button>
                </form>
              </td>
            </tr>
           	<%
          	}
           	%>
          </tbody>
        </table>
        <!-- FORM SỬA Loại Vé (ẩn ban đầu) -->
		<div class="edit-form-overlay" id="editForm">
		  <form action="LoaiVeController" method="post">
		  	<div class="edit-form">
			    <h3>Sửa Loại Vé</h3>
			    <div class="form-group">
			      <label>Mã Loại Vé:</label>
			      <input type="text" name="maloaive" id="editMaLoaiVe">
			    </div>
			    <div class="form-group">
			      <label>Mã Phim:</label>
			      <input type="text" name="maphim" id="editMaPhim">
			    </div>
			    <div class="form-group">
			      <label>Tên Loại Vé:</label>
			      <input type="text" name="tenloaive" id="editTenLoaiVe">
			    </div>
			    <div class="form-group">
			      <label>Giá:</label>
			      <input type="number" name="gia" id="editGia">
			    </div>
			    <div class="edit-form-buttons">
			      <button class="btn-save" name="putSua">Lưu</button>
			      <button class="btn-cancel" onclick="closeEditForm()">Hủy</button>
			    </div>
			  </div>
		  </form>
		</div>
      </main>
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
	  const editForm = document.getElementById("editForm");
	  const editInputs = {
	    maLoaiVe: document.getElementById("editMaLoaiVe"),
	    maPhim: document.getElementById("editMaPhim"),
	    tenLoaiVe: document.getElementById("editTenLoaiVe"),
	    gia: document.getElementById("editGia")
	  };
	
	  function openEditForm(row) {
	    const cells = row.querySelectorAll("td");
	    editInputs.maLoaiVe.value = cells[0].innerText;
	    editInputs.maPhim.value = cells[1].innerText;
	    editInputs.tenLoaiVe.value = cells[2].innerText;
	    editInputs.gia.value = cells[3].innerText;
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

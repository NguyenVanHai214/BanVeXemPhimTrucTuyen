<%@page import="TaiKhoanModal.taikhoan"%>
<%@page import="PhimModal.phim"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Quản lý Phim - Luxcine</title>
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <!-- Font & Icon -->
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Anton&display=swap" rel="stylesheet">
   <!-- CSS -->
  <link rel="stylesheet" href="trangchuAdmin.css">
  <link rel="stylesheet" href="lichchieu.css">
  <link rel="stylesheet" href="quanliphim.css">
</head>
<body>
  <div class="main">
    <!-- HEADER -->
    <header class="header">
      <nav class="header__navbar">
        <ul class="header_navbar-list">
          <li class="header_navbar-item"><a href="TrangChuAdminController"><img src="image/logo.png"alt=""></a></li>
          <li class="header_navbar-item"><a href="TrangChuAdminController" class="nav-link">TRANG CHỦ</a></li>
          <li class="header_navbar-item">THỂ LOẠI</li>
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
      <!-- CONTENT -->
      <main class="content">
        <h2>Quản Lý Phim</h2>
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
        <!-- FORM nhập phim -->
        <form action="QuanLiPhimController" method="post"  enctype="multipart/form-data">
        	<div class="form-box">
        		<div class="form-group">
            		<label>Mã Phim:</label>
            		<input type="text" placeholder="Nhập mã phim" name="maphim">
          		</div>
	            <div class="form-group">
	                <label>Tên Phim:</label>
	            	<input type="text" placeholder="Nhập tên phim" name="tenphim">
	            </div>
	          	<div class="form-group">
	            	<label>Thời Lượng (phút):</label>
	            	<input type="number" placeholder="Nhập thời lượng" name="thoiluong">
	          	</div>
	          	<div class="form-group">
	            	<label>Đạo Diễn:</label>
	            	<input type="text" placeholder="Nhập tên đạo diễn" name="daodien">
	          	</div>
          		<div class="form-group">
            		<label>Diễn Viên:</label>
            		<input type="text" placeholder="Nhập diễn viên" name="dienvien">
          		</div>
          		<div class="form-group">
            		<label>Ngày Khởi Chiếu:</label>
            		<input type="date" name="ngaykhoichieu">
          		</div>
          		<div class="form-group">
            		<label>Ngôn Ngữ:</label>
            		<select name="ngonngu">
              			<option>VN</option>
              			<option>Phụ Đề</option>
              			<option>Lồng Tiếng</option>
            		</select>
          		</div>
          		<div class="form-group">
            		<label>Mã Thể Loại:</label>
            		<select name=matheloai>
              			<option>GiaDinh</option>
              			<option>Hai</option>
              			<option>HanhDong</option>
              			<option>HoatHinh</option>
              			<option>KinhDi</option>
              			<option>TamLy</option>
              			<option>TinhCam</option>
            		</select>
          		</div>
          		<div class="form-group">
            		<label>Quốc Gia:</label>
            		<input type="text" placeholder="Việt Nam / Khác" name="quocgia">
          		</div>
          		<div class="form-group">
            		<label>Nội Dung:</label>
            		<textarea placeholder="Nhập mô tả phim" name="noidung"></textarea>
          		</div>
          		<div class="form-group">
            		<label>Trạng Thái:</label>
            		<select name="trangthai">
              			<option>Đang Chiếu</option>
              			<option>Sắp Chiếu</option>
            		</select>
          		</div>
          		<div class="form-group">
            		<label>Ảnh:</label>
            		<input type="file" name="anh">
          		</div>
          		<button type="submit" class="btn-add">Thêm</button>
        	</div>
        </form>
        <!-- BẢNG phim -->
        <h2>Danh sách Phim</h2>
        <table class="phim-table">
          <thead>
            <tr>
              <th>Ảnh</th> <!-- Thêm cột mới -->
              <th>Mã Phim</th>
              <th>Tên Phim</th>
              <th>Thời Lượng</th>
              <th>Đạo Diễn</th>
              <th>Diễn Viên</th>
              <th>Ngày Khởi Chiếu</th>
              <th>Ngôn Ngữ</th>
              <th>Mã Thể Loại</th>
              <th>Quốc Gia</th>
              <th>Nội Dung</th>
              <th>Trạng Thái</th>
              <th>Chức Năng</th>
            </tr>
          </thead>
          <tbody>
          <% 
          ArrayList<phim> ds = (ArrayList<phim>)request.getAttribute("dsPhim");
          for(phim p : ds){
          %>
            <tr>
              <td>
                <img src="<%=p.getAnh()%>"class="movie-img">
              </td>
              <td><%=p.getMaPhim() %></td>
              <td><%=p.getTenPhim() %></td>
              <td><%=p.getThoiLuong()%></td>
              <td><%=p.getDaoDien() %></td>
              <td><%=p.getDienVien() %></td>
              <td><%=p.getNgayKhoiChieu() %></td>
              <td><%=p.getNgonNgu() %></td>
              <td><%=p.getMaTheLoai() %></td>
              <td><%=p.getQuocGia() %></td>
              <td class="movie-desc" data-fulltext="<%=p.getNoiDung()%>"></td>
              <td><%=p.getTrangThai() %></td>
              <td>
              	<form action="QuanLiPhimController" method="post">
              		<input type="hidden" name="maphim" value="<%=p.getMaPhim()%>">
              		<button type="button" class="btn-edit">Sửa</button>
                	<button class="btn-delete" name="putXoa">Xoá</button>
              	</form>
              </td>
            </tr>
            <%} %>
          </tbody>
        </table>
        <div id="popup-overlay">
            <div class="popup-box">
                <h3>Nội dung phim</h3>
                <p id="popup-text"></p>
                <button id="popup-close" class="popup-close-btn" aria-label="Đóng">Đóng</button>
            </div>
        </div>
      </main>
      <!-- FORM SỬA PHIM (ẩn ban đầu) -->
      <div class="edit-form-overlay" id="editForm">
        <div class="edit-form">
          <form action="QuanLiPhimController" method="post" enctype="multipart/form-data">
          	<h3>Sửa Thông Tin Phim</h3>
	          <div class="form-group">
	            <label>Ảnh Phim:</label>
	            <input type="file" id="editHinhAnh" name="anh">
	            <input type="hidden" id="anhcu" name="anhcu">
	          </div>
	          <div class="form-group">
	            <label>Mã Phim:</label>
	            <input type="text" id="editMaPhim" readonly name="maphim">
	          </div>
	          <div class="form-group">
	            <label>Tên Phim:</label>
	            <input type="text" id="editTenPhim" name="tenphim">
	          </div>
	          <div class="form-group">
	            <label>Thời Lượng (phút):</label>
	            <input type="number" id="editThoiLuong" name="thoiluong">
	          </div>
	          <div class="form-group">
	            <label>Đạo Diễn:</label>
	            <input type="text" id="editDaoDien" name="daodien">
	          </div>
	          <div class="form-group">
	            <label>Diễn Viên:</label>
	            <input type="text" id="editDienVien" name="dienvien">
	          </div>
	          <div class="form-group">
	            <label>Ngày Khởi Chiếu:</label>
	            <input type="date" id="editNgayKC" name="ngaykhoichieu">
	          </div>
	          <div class="form-group">
				  <label>Ngôn Ngữ:</label>
				  <select id="editNgonNgu" name="ngonngu">
				    <option>VN</option>
				    <option>Phụ Đề</option>
				    <option>Lồng Tiếng</option>
				  </select>
			  </div>
	          <div class="form-group">
				  <label>Mã Thể Loại:</label>
				  <select id="editMaTL" name="matheloai">
				    <option>GiaDinh</option>
				    <option>Hai</option>
				    <option>HanhDong</option>
				    <option>HoatHinh</option>
				    <option>KinhDi</option>
				    <option>TamLy</option>
				    <option>TinhCam</option>
				  </select>
			  </div>
	          <div class="form-group">
	            <label>Quốc Gia:</label>
	            <input type="text" id="editQuocGia" name="quocgia">
	          </div>
	          <div class="form-group">
	            <label>Nội Dung:</label>
	            <textarea id="editNoiDung" name="noidung"></textarea>
	          </div>
	          <div class="form-group">
	            <label>Trạng Thái:</label>
	            <select id="editTrangThai" name="trangthai">
	              <option>Đang Chiếu</option>
	              <option>Sắp Chiếu</option>
	            </select>
	          </div>
	          <div class="edit-form-buttons">
	            <button class="btn-save">Lưu</button>
	            <button class="btn-cancel" onclick="closeEditForm()">Hủy</button>
	          </div>
          </form>
        </div>
      </div>
    </div>
  </div>
  <script>
  	document.addEventListener("DOMContentLoaded", function () {
	  const editForm = document.getElementById("editForm");
	  const editInputs = {
	    maPhim: document.getElementById("editMaPhim"),
	    tenPhim: document.getElementById("editTenPhim"),
	    thoiLuong: document.getElementById("editThoiLuong"),
	    daoDien: document.getElementById("editDaoDien"),
	    dienVien: document.getElementById("editDienVien"),
	    ngayKC: document.getElementById("editNgayKC"),
	    ngonNgu: document.getElementById("editNgonNgu"),
	    maTL: document.getElementById("editMaTL"),
	    quocGia: document.getElementById("editQuocGia"),
	    noiDung: document.getElementById("editNoiDung"),
	    trangThai: document.getElementById("editTrangThai"),
	    hinhAnh: document.getElementById("editHinhAnh")
	  };

	  function openEditForm(row) {
	    const cells = row.querySelectorAll("td");
	    document.getElementById("editMaPhim").value      = cells[1].innerText.trim();
	    document.getElementById("editTenPhim").value     = cells[2].innerText.trim();
	    document.getElementById("editThoiLuong").value   = cells[3].innerText.trim();
	    document.getElementById("editDaoDien").value     = cells[4].innerText.trim();
	    document.getElementById("editDienVien").value    = cells[5].innerText.trim();
	    document.getElementById("editNgayKC").value      = cells[6].innerText.trim();
	    document.getElementById("editNgonNgu").value     = cells[7].innerText.trim();
	    document.getElementById("editMaTL").value        = cells[8].innerText.trim();
	    document.getElementById("editQuocGia").value     = cells[9].innerText.trim();
	    document.getElementById("editNoiDung").value     = cells[10].dataset.fulltext || cells[10].innerText.trim();
	    document.getElementById("editTrangThai").value   = cells[11].innerText.trim();
	    
	    const imgTag = cells[0].querySelector("img");
        document.getElementById("anhcu").value = imgTag.getAttribute("src"); // lưu ảnh cũ

	    editForm.style.display = "flex";
	  }
	  

	  function closeEditForm() {
	    editForm.style.display = "none";
	  }
	  window.closeEditForm = closeEditForm;

	  // Gắn sự kiện cho nút "Sửa"
	  document.querySelectorAll(".btn-edit").forEach(button => {
	    button.addEventListener("click", function () {
	      const row = this.closest("tr");
	      openEditForm(row);
	    });
	  });
	});
  	//Thông báo
	 setTimeout(function() {
		  var tb = document.getElementById("thongbao");
		  if (tb) {
		  tb.style.display = "none";
	  }
	 }, 3000);
  	
	  
    document.addEventListener("DOMContentLoaded", function() {
    const limit = 50; // số ký tự hiển thị rút gọn
    const popupOverlay = document.getElementById("popup-overlay");
    const popupText = document.getElementById("popup-text");
    const popupClose = document.getElementById("popup-close");
    // Rút gọn text + thêm nút "Xem thêm"
    document.querySelectorAll(".movie-desc").forEach(td => {
        const fullText = td.dataset.fulltext;
        const shortText = fullText.length > limit ? fullText.substring(0, limit) + "..." : fullText;
        td.innerHTML = `${shortText} <button class="btn-more">Xem thêm</button>`;
    });
    // Khi nhấn nút Xem thêm
    document.addEventListener("click", e => {
        if (e.target.classList.contains("btn-more")) {
        const fullText = e.target.closest(".movie-desc").dataset.fulltext;
        popupText.textContent = fullText;
        popupOverlay.style.display = "flex";
        }
    });
    // Đóng popup
    popupClose.addEventListener("click", () => {
        popupOverlay.style.display = "none";
    });
    popupOverlay.addEventListener("click", e => {
        if (e.target === popupOverlay) popupOverlay.style.display = "none";
    });
    });
</script>
</body>
</html>

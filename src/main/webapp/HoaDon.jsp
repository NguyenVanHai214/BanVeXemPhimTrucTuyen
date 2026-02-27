<%@page import="TaiKhoanModal.taikhoan"%>
<%@page import="ChiTietHoaDonModal.ChiTietHoaDon"%>
<%@page import="java.text.DecimalFormat"%>
<%@page import="HoaDonModal.hoadon"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Quản lý Hóa Đơn - Luxcine</title>
  <meta name="viewport" content="width=device-width, initial-scale=1.0">

  <!-- Font & Icon -->
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
  <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Anton&display=swap" rel="stylesheet">
  <script src="https://code.iconify.design/2/2.2.1/iconify.min.js"></script>
  <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
  
  <!-- CSS -->
  <link rel="stylesheet" href="trangchuAdmin.css">
  <link rel="stylesheet" href="hoadon.css">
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
              <form action="HoaDonController" method="get">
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
						<form method="" action="DangKiController">
							<button type="submit" class="input-output">
								<i class="fa-solid fa-user-plus"></i> Đăng Kí
							</button>
						</form>
					</li>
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
        <% 
        	DecimalFormat df = new DecimalFormat("#,###");
        	String view = (String) request.getAttribute("view");
        	
        	// === TRƯỜNG HỢP 1: XEM CHI TIẾT ===
        	if ("detail".equals(view)) {
        		String maHD = (String) request.getAttribute("maHD");
        		double tongCong = 0;
        %>
        	<div class="header-action">
        		<h2>Chi Tiết Hóa Đơn #<%=maHD%></h2>
        		<button type="button" class="btn-delete" style="background-color: #6c757d;" onclick="window.location.href='HoaDonController'">
        			<i class="fa-solid fa-arrow-left"></i> Quay lại
        		</button>
        	</div>

	        <table class="suatchieu-table">
	          <thead>
	            <tr>
	              <th>Mã CTHD</th>
	              <th>Khách Hàng</th>
	              <th>Tên Dịch Vụ (Phim/Combo)</th>
	              <th>Số Lượng</th>
	              <th>Đơn Giá</th>
	              <th>Thành Tiền</th>
	              <th>Ngày lập</th>
	              <th>Chức Năng</th>
	            </tr>
	          </thead>
	          <tbody>
	          <%
	          	ArrayList<ChiTietHoaDon> dsCT = (ArrayList<ChiTietHoaDon>) request.getAttribute("dsCTHD");
	          	if(dsCT != null) {
	          		for(ChiTietHoaDon ct : dsCT) {
	          			tongCong += ct.getGiaTien();
	          %>
	            <tr>
	              <td><%=ct.getMaCTHD()%></td>
	              <td><%=ct.getHoTen()%></td>
	              <td><%=ct.getTenDichVu()%></td>
	              <td><%=ct.getSoLuong() %></td>
	              <td><%=df.format(ct.getGiaTien()) %> đ</td>
	              <td><%=df.format(ct.getThanhTien()) %> đ</td>
	              <td><%=ct.getNgayLap() %></td>
	              <td class="action-col">
				    <form action="HoaDonController" method="get">
				    	<input type="hidden" name="action" value="putXacNhanChiTiet">
				        <input type="hidden" name="mahd" value="<%=maHD%>">
				        <input type="hidden" name="MaChiTietHoaDon" value="<%=ct.getMaCTHD()%>">
				        <button type="submit" class="btn-action btn-view">
				            <i class="fa-solid fa-eye"></i> <span>Xác Nhận</span>
				        </button>
				    </form>
				
				    <form action="HoaDonController" method="get">
				    	<input type="hidden" name="action" value="putXoaChiTiet">
						<input type="hidden" name="MaChiTietHoaDon" value="<%=ct.getMaCTHD()%>">
				        <input type="hidden" name="mahd" value="<%=maHD%>">
				        <button type="submit" class="btn-action btn-verify">
				            <i class="fa-solid fa-check"></i> <span>Xóa</span>
				        </button>
				    </form>
				</td>
	            </tr>
	          <% 
	          		} 
	          	}
	          %>
	          	<tr class="total-row">
				    <td colspan="7" class="total-label">TỔNG CỘNG:</td>
				
				    <td colspan="3" class="total-amount"><%=df.format(tongCong) %> đ</td>
				</tr>
	          </tbody>
	        </table>
        <% 
        	} 
        	// === TRƯỜNG HỢP 2: DANH SÁCH HÓA ĐƠN (MẶC ĐỊNH) ===
        	else { 
        %>
	        <h2>Danh sách chờ Xác Thực</h2>
	        <table class="suatchieu-table">
	          <thead>
	            <tr>
	              <th>Mã HĐ</th>
	              <th>Khách Hàng</th>
	              <th>Số Lượng</th>
	              <th>Tổng Tiền</th>
	              <th>Ngày Lập</th>
	              <th>Trạng Thái</th>
	              <th>Chức Năng</th>
	            </tr>
	          </thead>
	          <tbody>
	          <%
	          ArrayList<hoadon> dsHD = (ArrayList<hoadon>) request.getAttribute("dsHD");
	          if(dsHD != null && !dsHD.isEmpty()){
		          for(hoadon hd : dsHD){
		        	  String statusClass = (hd.getTrangThai() != null && hd.getTrangThai().contains("Chưa")) ? "unpaid" : "paid";
	          %>
	            <tr>
	              <td><%=hd.getMaHoaDon() %></td>
	              <td><%=hd.getTenKhachHang()%></td>
	              <td><%=hd.getSoLuong()%></td>
	              <td style="font-weight: bold; color: #f3ea28;"><%=df.format(hd.getTongTien()) %> đ</td>
	              <td><%=hd.getNgayLap()%></td>
	              <td>
		            <span class="status <%=statusClass%>"><%=hd.getTrangThai()%></span>
		          </td>
	              <td class="action-col">
				    <form action="HoaDonController" method="get">
				    	<input type="hidden" name="action" value="putChiTiet">
				        <input type="hidden" name="mahd" value="<%=hd.getMaHoaDon()%>">
				        <button type="submit" class="btn-action btn-view">
				            <i class="fa-solid fa-eye"></i> <span>Xem</span>
				        </button>
				    </form>
				
				    <form action="HoaDonController" method="post">
				        <input type="hidden" name="action" value="putXacnhan">
				        <input type="hidden" name="mahd" value="<%=hd.getMaHoaDon()%>">
				        
				        <button type="submit" class="btn-action btn-verify">
				            <i class="fa-solid fa-check"></i> <span>Duyệt</span>
				        </button>
				    </form>
				</td>
	            </tr>
	            <% 
		          }
	          } else {
	            %>
	            <tr>
	            	<td colspan="6" style="text-align: center; padding: 20px;">Không có hóa đơn nào cần xác thực.</td>
	            </tr>
	            <% } %>
	          </tbody>
	        </table>
        <% } %>
        
      </main>
    </div>
  </div>

  <script>
  	// Hàm Javascript xác nhận thanh toán
	function xacNhanDon(maHoaDon) {
	  Swal.fire({
	    title: 'Xác nhận thanh toán?',
	    text: "Bạn xác nhận khách hàng đã thanh toán cho hóa đơn #" + maHoaDon + "?",
	    icon: 'question',
	    showCancelButton: true,
	    confirmButtonColor: '#28a745', // Màu xanh lá
	    cancelButtonColor: '#d33',
	    confirmButtonText: 'Đúng, Xác nhận!',
	    cancelButtonText: 'Hủy'
	  }).then((result) => {
	    if (result.isConfirmed) {
	      // Gọi controller với tham số action=xacthuc
	      window.location.href = "XacThucHoaDonController?action=xacthuc&mahd=" + maHoaDon;
	    }
	  })
	}
  </script>
</body>
</html>
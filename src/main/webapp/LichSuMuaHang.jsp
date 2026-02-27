
<%@page import="HoaDonModal.hoadon"%>
<%@page import="TaiKhoanModal.taikhoan"%>
<%@page import="LoaiModal.loai"%>
<%@page import="java.util.ArrayList"%>
<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Lịch Sử Giao Dịch - Luxcine</title>
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Anton&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="trangchu.css">
    <link rel="stylesheet" href="lichsu.css">
    <link rel="stylesheet" href="chatbot.css">

</head>
<body>
    <div class="main">
        <header class="header">
            <nav class="header__navbar">
                <ul class="header_navbar-list">
                    <li class="header_navbar-item"><a href="TrangChuController"><img src="image/logo.png" alt=""></a></li>
                    <li class="header_navbar-item"><a href="TrangChuController" class="nav-link">TRANG CHỦ</a></li>
                    <li class="header_navbar-item has-dropdown">THỂ LOẠI
                        <ul class="dropdown-menu">
                        <%
						ArrayList<loai> dsloai = (ArrayList<loai>) request.getAttribute("dsloai");
						for(loai l : dsloai){
						%>
							<li><a href="TrangChuController?ml=<%=l.getMaTheLoai()%>"><%=l.getTenTheLoai()%></a></li>
						<%}%>
                        </ul>
                    </li>
                    <li class="header_navbar-item"><a href="TrangChuController#dsphim" class="nav-link">ĐẶT VÉ NGAY</a></li>
                    <li class="header_navbar-item">DỊCH VỤ</li>
                </ul>
                <ul class="header_navbar-list">
                    <li class="header_navbar-item">
                      <div class="search-box">
                        <form action="TrangChuController" method="get">
                          <input class="header_search-input" type="search" name="keyTimkiem" placeholder="Tìm phim...">
                          <button type="submit" class="search-icon"><i class="fa-solid fa-magnifying-glass"></i></button>
                        </form>
                      </div>
                    </li>
                    <%
                    if (session.getAttribute("dn") != null) {
                        taikhoan tk = (taikhoan)session.getAttribute("dn"); 
                    %>
                    <li class="header_navbar-item has-dropdown">
                        <button type="button" class="input-output"><i class="fa-solid fa-user"></i> <%=tk.getHoTen() %>
                            <ul class="dropdown-menu">
                                <li><a href="LichSuController"><i class="fa-solid fa-clock-rotate-left"></i> Lịch sử</a></li>
                                <li><a href="DangXuatController"><i class="fas fa-sign-out-alt"></i> Đăng Xuất</a></li>
                            </ul>
                        </button>
                    </li>
                    <% } else { %>
                    <li class="header_navbar-item">
                        <form method="" action="DangKiController">
                            <button type="submit" class="input-output"><i class="fa-solid fa-user-plus"></i> Đăng Kí</button>
                        </form>
                    </li>
                    <li class="header_navbar-item">
                        <form method="post" action="DangNhapController">
                            <button type="submit" class="input-output"><i class="fa-solid fa-user"></i> Đăng Nhập</button>
                        </form>
                    </li>
                    <% } %>
                </ul>
            </nav>
        </header>

        <div class="history-container">
            <h1 class="history-title">LỊCH SỬ GIAO DỊCH</h1>
            
            <%
                ArrayList<hoadon> dsLichSu = (ArrayList<hoadon>) request.getAttribute("dsLichSu");
                if (dsLichSu != null && dsLichSu.size() > 0) {
            %>
            <table class="history-table">
                <thead>
                    <tr>
                        <th>Tên Phim</th>
                        <th>Giờ Chiếu</th>
                        <th>Ngày Chiếu</th>
                       	<th>Phòng Chiếu</th>
                       	<th>Số Ghế</th>
                       	<th>Loại Vé</th>
                        <th>Combo & Bắp nước</th>
                        <th>Thanh toán</th>
                        <th>Thời Gian Đặt</th>
                        <th>Trạng Thái</th>
                    </tr>
                </thead>
                <tbody>
                    <% for(hoadon hd : dsLichSu) { %>
                    <tr>
                        <td >
                            <strong style="font-size: 1.1em;"><%= hd.getTenPhim() %></strong><br>
                        </td>
                        <td><%=hd.getThoiGian() %></td>
                        <td><%=hd.getNgayChieu() %></td>
                        <td><%=hd.getPhong() %></td>
                        <td><%=hd.getGhe() %></td>
                        <td><%=hd.getLoaiVe() %></td>
                        <td><%=hd.getBapNuoc() %></td>
                        <td><%=hd.getTongTien() %></td>
                        <td><%=hd.getNgayLap() %></td>
                        <td>
						    <% 
						       String statusClass = "status-success"; // Mặc định là màu xanh
						       String text = hd.getTrangThai();
						       
						       // Sửa logic ở đây: Kiểm tra nếu có chữ "Chưa" hoặc "Chờ" thì đổi màu đỏ
						       if (text != null && (text.toLowerCase().contains("chưa") || text.toLowerCase().contains("chờ"))) { 
						           statusClass = "status-pending"; 
						       } 
						    %>
						    <span class="status-tag <%= statusClass %>"><%= text %></span>
						</td>
                    </tr>
                    <% } %>
                </tbody>
            </table>
            <% } else { %>
                <div class="empty-history">
                    <i class="fa-solid fa-ticket" style="font-size: 50px; margin-bottom: 20px;"></i>
                    <p>Bạn chưa có giao dịch nào.</p>
                    <a href="TrangChuController" style="color: #e50914; text-decoration: underline;">Đặt vé ngay</a>
                </div>
            <% } %>
        </div>

        <footer class="footer">
            <div class="footer-container">
                <div class="footer-about">
                    <h3>LUXCINE</h3>
                    <p>Trải nghiệm điện ảnh chất lượng cao đặt vé nhanh chóng, tiện lợi, dịch vụ chuyên nghiệp.</p>
                </div>
                <div class="footer-links">
                    <h4>Liên kết nhanh</h4>
                    <ul>
                        <li><a href="TrangChuController">Trang chủ</a></li>
                        <li><a href="TrangChuController#dsphim">Phim đang chiếu</a></li>
                        <li><a href="TrangChuController">Đặt vé</a></li>
                    </ul>
                </div>
                <div class="footer-contact">
                    <h4>Liên hệ</h4>
                    <p><i class="fa-solid fa-location-dot"></i> 193 Bà Triệu, Q.1, TP.Huế</p>
                    <p><i class="fa-solid fa-phone"></i> 0123 456 789</p>
                    <p><i class="fa-solid fa-envelope"></i> 22T1020101</p>
                </div>
                <div class="footer-social">
                    <h4>Kết nối</h4>
                    <div class="social-icons">
                        <a href="#"><i class="fab fa-facebook-f"></i></a>
                        <a href="#"><i class="fab fa-youtube"></i></a>
                        <a href="#"><i class="fab fa-tiktok"></i></a>
                    </div>
                </div>
            </div>
            <div class="footer-bottom">
                <p>&copy; 2025 Luxcine. All rights reserved.</p>
            </div>
        </footer>
    </div>
</body>
</html>
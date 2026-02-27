<%@page import="java.util.ArrayList"%>
<%@page import="LoaiModal.loai"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Anton&display=swap" rel="stylesheet">
    
    <link rel="stylesheet" href="dangnhap.css">

    <title>Luxcine - Hệ thống rạp chiếu phim giá rẻ, hiện đại bậc nhất</title>
</head>
<body>
    <div class="main">
        <header class="header">
            <nav class="header__navbar">
                <ul class="header_navbar-list">
                    <li class="header_navbar-item"><a href="TrangChuController"><img src="image/logo.png"alt=""></a></li>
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
                    <li class="header_navbar-item">
						<form method="" action="DangKiController">
							<button type="submit" class="input-output">
								<i class="fa-solid fa-user-plus"></i> Đăng Kí
							</button>
						</form>
					</li>
                    <li class="header_navbar-item"><button><i class="fa-solid fa-user"></i> Đăng Nhập</button></li>
                </ul>
            </nav>
        </header>
    </div>
        <div class="container">
            <img src="image/backgroud.jpg" alt="background" class="background-image">
            <div class="background-overlay"></div>
            <div class="login-wrapper">
                <div id="right">
                    <h1>Đăng Nhập</h1>
                    <%-- Hiển thị thông báo lỗi nếu có --%>
                   <%
                        String loi = (String) request.getAttribute("loi");
                        String msg = (String) request.getAttribute("msg"); // Giả sử nếu có thông báo thành công
                        
                        if(loi != null) { 
                    %>
                        <div class="thongbao">
                            <i class="fa-solid fa-circle-exclamation"></i> <%= loi %>
                        </div>
                    <% 
                        } else if (msg != null) {
                    %>
                        <div class="thongbao success">
                            <i class="fa-solid fa-circle-check"></i> <%= msg %>
                        </div>
                    <% } %>
                    
                    <form action="DangNhapController" method="post">
                        <div class="form-group">
                            <input type="text" name="username" id="email" placeholder="Nhập tài khoản của bạn" required>
                        </div>
                        <div class="form-group">
                            <input type="password" name="password" id="password" placeholder="Nhập mật khẩu ít nhất 6 ký tự" required>
                        </div>
                        <%-- Logic hiển thị Captcha --%>
                        <%
                            Integer sln = (Integer) session.getAttribute("SoLanNhap");
                            if (sln != null && sln >= 3) {
                        %>
                        <div class="form-group" style="text-align: center;">
                            <img src="simpleCaptcha.jpg" alt="Captcha" style="margin-bottom: 5px; border-radius: 5px;"/><br/>
                            <input type="text" name="answer" placeholder="Nhập mã xác nhận trên" required style="margin-top: 5px;">
                        </div>
                        <% } %>
                        <%-- Kết thúc Logic Captcha --%>
                        
                        <div class="checkbox">
                            <input type="checkbox" name="remember" id="remember">
                            <label for="remember">Ghi nhớ đăng nhập</label>
                            <div id="quenmk"><a href="QuenMatKhauController">Quên mật khẩu?</a></div>
                        </div>
                        <button type="submit" class="butdangnhap">Đăng Nhập</button>
                    </form>
                    <div class="chuyen">Bạn chưa có tài khoản? <a href="DangKiController">Đăng Kí</a></div>
                    <span class="chuyen">Hoặc đăng nhập tài khoản khác</span>
                    <div class="icon">
                        <a href="#"><i class="fab fa-facebook-f"></i></a>
                        <a href="#"><i class="fab fa-google"></i></a>
                        <a href="#"><i class="fab fa-twitter"></i></a>
                    </div>
                </div>
            </div>
        </div>
   <!-- <div class="main"> -->
        <footer class="footer">
            <div class="footer-container">
                <div class="footer-about">
                    <h3>LUXCINE</h3>
                    <p>Trải nghiệm điện ảnh chất lượng cao đặt vé nhanh chóng, tiện lợi, dịch vụ chuyên nghiệp.</p>
                </div>
                <div class="footer-links">
                    <h4>Liên kết nhanh</h4>
                    <ul>
                        <li><a href="#">Trang chủ</a></li>
                        <li><a href="#">Phim đang chiếu</a></li>
                        <li><a href="#">Phim sắp chiếu</a></li>
                        <li><a href="#">Đặt vé</a></li>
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
    <!-- </div> -->
</body>
</html>
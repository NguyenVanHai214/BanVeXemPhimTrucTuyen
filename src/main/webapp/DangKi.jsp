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
    <link rel="stylesheet" href="dangki.css">

    <title>Luxcine - Hệ thống rạp chiếu phim giá rẻ, hiện đại bậc nhất</title>
</head>
<body>
    <div class="main">
        <header class="header">
            <nav class="header__navbar">
                <ul class="header_navbar-list">
                    <li class="header_navbar-item"><a href="TrangChuController"><img src="image/logo.png"alt=""></a></li>
                    <li class="header_navbar-item"><a href="TrangChuController" class="nav-link">TRANG CHỦ</a></li>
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
                    <li class="header_navbar-item"><button><i class="fa-solid fa-user-plus"></i> Đăng Kí</button></li>
                    <li class="header_navbar-item">
						<form method="post" action="DangNhapController">
							<button type="submit" class="input-output">
								<i class="fa-solid fa-user"></i> Đăng Nhập
							</button>
						</form>
					</li>
                </ul>
            </nav>
        </header>
    </div>
        <div class="container">
            <img src="image/backgroud.jpg" alt="background" class="background-image">
            <div class="background-overlay"></div>
            <div class="login-wrapper">
                <div id="right">
                    <h1>Đăng Ký</h1>
   					<%
					    String thongbao = (String) request.getAttribute("thongbao");
					    String loai = (String) request.getAttribute("loaiTB"); // có thể null nếu chưa dùng
					    if (thongbao != null) {
					%>
					    <div class="thongbao <%= (loai != null) ? loai : "" %>"><%= thongbao %></div>
					<%
					    }
					%>
                    <form action="DangKiController" method="post">
                    	<div class="form-group">
                            <input type="text" name="hoten" placeholder="Họ Và Tên" required>
                        </div>
                        <div class="form-group">
                            <input type="text" name="username" placeholder="Tài khoản" required>
                        </div>
                        <div class="form-group">
                            <input type="email" name="email" placeholder="Email" required>
                        </div>
                        <div class="form-group">
                            <input type="password" name="password" placeholder="Mật khẩu (tối thiểu 6 ký tự)" required>
                        </div>
                        <div class="form-group">
                            <input type="password" name="nhaplai_password" placeholder="Nhập lại mật khẩu" required>
                        </div>
                        <button type="submit" class="butdangnhap">Đăng Ký</button>
                        
                    </form>
                    <div class="chuyen">Bạn đã có tài khoản? <a href="DangNhapController">Đăng Nhập</a></div>
                    <span class="chuyen">Hoặc đăng nhập với</span>
                    <div class="icon">
                        <a href="#"><i class="fab fa-facebook-f"></i></a>
                        <a href="#"><i class="fab fa-google"></i></a>
                        <a href="#"><i class="fab fa-twitter"></i></a>
                    </div>
                </div>
            </div>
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
        <script>
	        document.addEventListener("DOMContentLoaded", function () {
	            const form = document.getElementById("formDangKy");
	            form.addEventListener("submit", function (e) {
	                const password = document.getElementById("password").value;
	                const repassword = document.getElementById("repassword").value;
	                if (password.length < 6) {
	                    e.preventDefault();
	                    alert("Mật khẩu phải từ 6 ký tự trở lên.");
	                    return;
	                }
	                if (password !== repassword) {
	                    e.preventDefault();
	                    alert("Mật khẩu không khớp. Vui lòng nhập lại.");
	                }
	            });
	        });
	    </script>
	    <% if ("success".equals(request.getAttribute("loaiTB"))) { %>
		<script>
		    setTimeout(function () {
		        window.location.href = "DangNhapController"; // hoặc TrangChuController nếu bạn muốn
		    }, 3000); // 3000 milliseconds = 3 giây
		</script>
		<% } %>
			    
</body>
</html>
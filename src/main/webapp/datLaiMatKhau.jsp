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

    <title>Đặt Lại Mật Khẩu - Luxcine</title>
    
    <style>
        .password-container {
            position: relative;
            width: 100%;
        }
        .toggle-password {
            position: absolute;
            right: 15px;
            top: 50%;
            transform: translateY(-50%);
            cursor: pointer;
            color: #ccc;
            z-index: 10;
        }
        .toggle-password:hover {
            color: #f3ea28; /* Màu vàng thương hiệu khi hover */
        }
    </style>
</head>
<body>

    <% 
        if(session.getAttribute("emailCanDoiPass") == null){
            response.sendRedirect("quenMatKhau.jsp");
            return;
        }
    %>

    <div class="main">
        <header class="header">
            <nav class="header__navbar">
                <ul class="header_navbar-list">
                    <li class="header_navbar-item"><a href="TrangChuController"><img src="image/logo.png"alt="Luxcine Logo"></a></li>
                    <li class="header_navbar-item"><a href="TrangChuController" class="nav-link">TRANG CHỦ</a></li>
                    <li class="header_navbar-item has-dropdown">THỂ LOẠI
                        <ul class="dropdown-menu">
                        <%
                        ArrayList<loai> dsloai = (ArrayList<loai>) request.getAttribute("dsloai");
                        if(dsloai != null){
                            for(loai l : dsloai){
                        %>
                            <li><a href="TrangChuController?ml=<%=l.getMaTheLoai()%>"><%=l.getTenTheLoai()%></a></li>
                        <%  } 
                          } %>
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
                    <li class="header_navbar-item">
                         <a href="dangNhap.jsp" style="text-decoration: none;">
                            <button><i class="fa-solid fa-user"></i> Đăng Nhập</button>
                         </a>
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
                <h1>Đặt Lại Mật Khẩu</h1>
                <p style="text-align: center; color: #ccc; font-size: 14px; margin-bottom: 20px;">
                    Hãy nhập mật khẩu mới cho tài khoản: <br>
                    <strong style="color: #f3ea28;"><%= session.getAttribute("emailCanDoiPass") %></strong>
                </p>

                <%-- Hiển thị thông báo lỗi (ví dụ: mật khẩu không khớp) --%>
                <%
                    String loi = (String) request.getAttribute("error");
                    if(loi != null) { 
                %>
                    <div class="thongbao">
                        <i class="fa-solid fa-circle-exclamation"></i> <%= loi %>
                    </div>
                <% } %>
                
                <form action="QuenMatKhauController" method="post">
                    <input type="hidden" name="action" value="doiMatKhau">
                    
                    <div class="form-group">
                        <div class="password-container">
                            <input type="password" name="newPass" id="newPass" placeholder="Mật khẩu mới" required>
                            <i class="fa-solid fa-eye toggle-password" onclick="togglePass('newPass', this)"></i>
                        </div>
                    </div>
                    
                    <div class="form-group">
                         <div class="password-container">
                            <input type="password" name="confirmPass" id="confirmPass" placeholder="Nhập lại mật khẩu mới" required>
                            <i class="fa-solid fa-eye toggle-password" onclick="togglePass('confirmPass', this)"></i>
                        </div>
                    </div>
                    
                    <button type="submit" class="butdangnhap" style="margin-top: 15px;">Đổi Mật Khẩu</button>
                </form>

                <div class="chuyen" style="margin-top: 25px;">
                     <a href="dangNhap.jsp"><i class="fa-solid fa-arrow-left"></i> Hủy bỏ & Quay về</a>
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
        function togglePass(inputId, icon) {
            var input = document.getElementById(inputId);
            if (input.type === "password") {
                input.type = "text";
                icon.classList.remove("fa-eye");
                icon.classList.add("fa-eye-slash");
            } else {
                input.type = "password";
                icon.classList.remove("fa-eye-slash");
                icon.classList.add("fa-eye");
            }
        }
    </script>
</body>
</html>
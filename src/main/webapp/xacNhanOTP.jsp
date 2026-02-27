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

    <title>Xác Thực OTP - Luxcine</title>
</head>
<body>
    <div class="main">
        <header class="header">
            <nav class="header__navbar">
                <ul class="header_navbar-list">
                    <li class="header_navbar-item"><a href="TrangChuController"><img src="image/logo.png"alt="Luxcine Logo"></a></li>
                    <li class="header_navbar-item"><a href="TrangChuController" class="nav-link">TRANG CHỦ</a></li>
                    <li class="header_navbar-item has-dropdown">THỂ LOẠI
                        <ul class="dropdown-menu">
                        <%
                        // Kiểm tra null để tránh lỗi nếu vào trực tiếp trang này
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
                <h1>Xác Thực OTP</h1>
                
                <p style="text-align: center; color: #ccc; font-size: 14px; margin-bottom: 20px;">
                    Mã xác nhận 6 số đã được gửi tới: <br>
                    <span style="color: #f3ea28; font-weight: bold;">
                        <%= session.getAttribute("emailCanDoiPass") != null ? session.getAttribute("emailCanDoiPass") : "Email của bạn" %>
                    </span>
                </p>

                <%-- Hiển thị thông báo lỗi nếu nhập sai OTP --%>
                <%
                    String loi = (String) request.getAttribute("error");
                    if(loi != null) { 
                %>
                    <div class="thongbao">
                        <i class="fa-solid fa-circle-exclamation"></i> <%= loi %>
                    </div>
                <% } %>
                
                <form action="QuenMatKhauController" method="post">
                    <input type="hidden" name="action" value="xacNhanOTP">
                    
                    <div class="form-group">
                        <input type="text" name="otpInput" id="otpInput" 
                               placeholder="• • • • • •" 
                               required 
                               maxlength="6"
                               style="text-align: center; letter-spacing: 8px; font-weight: bold; font-size: 18px;">
                    </div>
                    
                    <button type="submit" class="butdangnhap" style="margin-top: 10px;">XÁC NHẬN</button>
                </form>

                <div class="chuyen" style="margin-top: 25px;">
                    Bạn không nhận được mã? 
                    <a href="quenMatKhau.jsp" style="color: #f3ea28;">Gửi lại</a>
                </div>
                
                <div class="chuyen" style="margin-top: 10px;">
                     <a href="dangNhap.jsp"><i class="fa-solid fa-arrow-left"></i> Quay về Đăng Nhập</a>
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
</body>
</html>
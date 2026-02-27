<%@page import="TaiKhoanModal.taikhoan"%>
<%@page import="LoaiModal.loai"%>
<%@page import="BannerModal.banner"%>
<%@page import="KhuyenMaiModal.khuyenmai"%>
<%@page import="PhimModal.phim"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link
	href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
<link href="https://fonts.googleapis.com/css2?family=Anton&display=swap"
	rel="stylesheet">
<link rel="stylesheet" href="trangchu.css">
<link rel="stylesheet" href="chatbot.css">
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
					<li class="header_navbar-item"><a href="#dsphim" class="nav-link">ĐẶT VÉ NGAY</a></li>
					<li class="header_navbar-item"><a href="LichSuController" class="nav-link">Lịch Sử Mua Vé</a></li>
				</ul>
				<ul class="header_navbar-list">
					<li class="header_navbar-item">
					  <div class="search-box">
					    <form action="TrangChuController" method="get">
					      <input class="header_search-input" type="search" name="keyTimkiem"
					        placeholder="Tìm phim...">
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
			<!-- BANNER SLIDESHOW -->
			<div class="banner-slideshow">
				<%
				ArrayList<banner> dsBanner = (ArrayList<banner>) request.getAttribute("dsBanner");
				int t = dsBanner.size();
				for(int i = 0; i<t; i++){banner bn = dsBanner.get(i);
				%>
				<div class="slides active">
					<img src="<%=bn.getAnh()%>">
				</div>
				<%}%>
				<button class="prev" onclick="changeSlide(-1)">&#10094;</button>
				<button class="next" onclick="changeSlide(1)">&#10095;</button>
			</div>
			
			<%
			ArrayList<phim> dsTimKiem = (ArrayList<phim>) request.getAttribute("dsTimKiem");
			if (dsTimKiem != null && dsTimKiem.size() > 0) {
			%>
				<!-- PHẦN HIỂN THỊ KẾT QUẢ TÌM KIẾM -->
				<section class="section-movies">
					<h2 class="section-title">KẾT QUẢ TÌM KIẾM</h2>
					<div class="movie-list">
					<% for(phim p : dsTimKiem) { %>
						<div class="movie-card">
							<img src="<%=p.getAnh()%>">
							<div class="movie-info-hover">
								<h3 class="movie-title"><%=p.getTenPhim() %></h3>
								<ul class="movie-info-list">
									<li><i class="fa-solid fa-tag"></i><%=p.getTenTheLoai()%></li>
									<li><i class="fa-regular fa-clock"></i><%=p.getThoiLuong()%> phút</li>
									<li><i class="fa-solid fa-earth-americas"></i><%=p.getQuocGia()%></li>
									<li><i class="fa-regular fa-closed-captioning"></i><%=p.getNgonNgu() %></li>
								</ul>
							</div>
							<h3 class="movie-title"><%=p.getTenPhim() %></h3>
							<a href="ChiTietPhimController?maphim=<%= p.getMaPhim() %>">
								<button class="btn-book">Đặt Vé</button>
							</a>
						</div>
					<% } %>
					</div>
				</section>
			<%
			} else {
			%>
			<!-- PHIM ĐANG CHIẾU -->
			<section id="dsphim" class="section-movies">
				<h2 class="section-title">PHIM ĐANG CHIẾU</h2>
				<div class="movie-list">
					<%
					ArrayList<phim> dsPhimDangChieu  = (ArrayList<phim>) request.getAttribute("dsPhimDangChieu");
					int n = dsPhimDangChieu.size();
					for(int i = 0; i<n; i++){phim p = dsPhimDangChieu.get(i);
					%>
						<div class="movie-card">
							<img src="<%=p.getAnh()%>">
							<div class="movie-info-hover">
								<h3 class="movie-title"><%=p.getTenPhim() %></h3>
								<ul class="movie-info-list">
									<li><i class="fa-solid fa-tag"></i><%=p.getTenTheLoai()%></li>
									<li><i class="fa-regular fa-clock"></i><%=p.getThoiLuong()%> phút</li>
									<li><i class="fa-solid fa-earth-americas"></i><%=p.getQuocGia()%></li>
									<li><i class="fa-regular fa-closed-captioning"></i><%=p.getNgonNgu() %></li>
								</ul>
							</div>
							<h3 class="movie-title"><%=p.getTenPhim() %></h3>
							<a href="ChiTietPhimController?maphim=<%= p.getMaPhim() %>">
								<button class="btn-book">Đặt Vé</button>
							</a>
						</div>
					<%}%>
				</div>
				<!-- Nút XEM THÊM -->
				<div class="xem-them-container">
					<button class="btn-xem-them">XEM THÊM</button>
				</div>
			</section>

			<!-- PHIM SẮP CHIẾU -->
			<section class="section-movies">
				<h2 class="section-title">PHIM SẮP CHIẾU</h2>
				<div class="movie-list">
				<%
				ArrayList<phim> dsPhimSapChieu = (ArrayList<phim>) request.getAttribute("dsPhimSapChieu");
				int m = dsPhimSapChieu.size();
				for(int i = 0; i<m; i++){phim p = dsPhimSapChieu.get(i);
				%>
					<div class="movie-card">
						<img src="<%=p.getAnh()%>">
						<div class="movie-info-hover">
							<h3 class="movie-title"><%=p.getTenPhim() %></h3>
							<ul class="movie-info-list">
								<li><i class="fa-solid fa-tag"></i><%=p.getTenTheLoai() %></li>
								<li><i class="fa-regular fa-clock"></i><%=p.getThoiLuong() %> phút</li>
								<li><i class="fa-solid fa-earth-americas"></i><%=p.getQuocGia()%></li>
								<li><i class="fa-regular fa-closed-captioning"></i><%=p.getNgonNgu() %></li>
							</ul>
						</div>
						<h3 class="movie-title"><%=p.getTenPhim() %></h3>
						<a href="ChiTietPhimController?maphim=<%= p.getMaPhim() %>">
							<button class="btn-book">Đặt Vé</button>
						</a>
					</div>
					<%}%>
				</div>
				<!-- Nút XEM THÊM -->
				<div class="xem-them-container">
					<button class="btn-xem-them">XEM THÊM</button>
				</div>
			</section>
		<% } %>
		<!-- PHẦN KHUYẾN MÃI -->
        <section class="promotion-section">
        <h2 class="promotion-title">KHUYẾN MÃI</h2>
            <div class="promotion-slider">
                <button class="promo-btn promo-prev">&#10094;</button>
                <div class="promo-wrapper" id="promoWrapper">
                <%
				ArrayList<khuyenmai> dsKhuyenMai = (ArrayList<khuyenmai>) request.getAttribute("dsKhuyenMai");
				int s = dsKhuyenMai.size();
				for(int i = 0; i<s; i++){khuyenmai km = dsKhuyenMai.get(i);
				%>
                   <div class="promo-item"><img src="<%=km.getAnh()%>"></div>
       			<%}%>
                </div>
                
                <button class="promo-btn promo-next">&#10095;</button>
            </div>
        </section>
		<!-- Nút mở chat -->
		<div id="chat-toggle" class="chat-toggle">
		  <i class="fa-solid fa-comment-dots"></i>
		</div>
		
		<!-- Box chat (ẩn mặc định) -->
		<div id="chat-box" class="chat-box">
		  <div class="chat-header">
		    <span>Luxcine Hỗ Trợ 💬</span>
		    <button id="chat-close">&times;</button>
		  </div>
		
		  <div id="chat-messages" class="chat-messages"></div>
		
		  <div class="chat-input-area">
		    <input type="text" id="chat-input" placeholder="Hỏi Luxcine..." />
		    <button id="chat-send"><i class="fa-solid fa-paper-plane"></i></button>
		  </div>
		</div>
    </div>
		<footer class="footer">
			<div class="footer-container">
				<div class="footer-about">
					<h3>LUXCINE</h3>
					<p>Trải nghiệm điện ảnh chất lượng cao đặt vé nhanh chóng, tiện
						lợi, dịch vụ chuyên nghiệp.</p>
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
					<p>
						<i class="fa-solid fa-location-dot"></i> 193 Bà Triệu, Q.1, TP.Huế
					</p>
					<p>
						<i class="fa-solid fa-phone"></i> 0123 456 789
					</p>
					<p>
						<i class="fa-solid fa-envelope"></i> 22T1020101
					</p>
				</div>
				<div class="footer-social">
					<h4>Kết nối</h4>
					<div class="social-icons">
						<a href="#"><i class="fab fa-facebook-f"></i></a> <a href="#"><i
							class="fab fa-youtube"></i></a> <a href="#"><i
							class="fab fa-tiktok"></i></a>
					</div>
				</div>
			</div>
			<div class="footer-bottom">
				<p>&copy; 2025 Luxcine. All rights reserved.</p>
			</div>
		</footer>

	<script>
	let slideIndex = 0;
	const slides = document.querySelectorAll('.slides');
	
	function showSlide(index) {
	    slides.forEach((slide, i) => {
	         slide.classList.remove('active');
	        if (i === index) slide.classList.add('active');
	    });
	}
	function changeSlide(step) {
	    slideIndex = (slideIndex + step + slides.length) % slides.length;
	    showSlide(slideIndex);
	}
	function autoSlide() {
	    changeSlide(1);
	}
	// Tự động chuyển slide mỗi 5 giây
	setInterval(autoSlide, 5000);
	// Hiển thị slide đầu tiên khi tải trang
	document.addEventListener("DOMContentLoaded", () => {
	    showSlide(slideIndex);
	});
	</script>
	<script>
	  const wrapper = document.getElementById('promoWrapper');
	  const nextBtn = document.querySelector('.promo-next');
	  const prevBtn = document.querySelector('.promo-prev');
	
	  const scrollStep = 400; // số pixel trượt mỗi lần
	
	  nextBtn.addEventListener('click', () => {
	    wrapper.scrollBy({ left: scrollStep, behavior: 'smooth' });
	  });
	
	  prevBtn.addEventListener('click', () => {
	    wrapper.scrollBy({ left: -scrollStep, behavior: 'smooth' });
	  });
	</script> 
	<script>
	document.addEventListener("DOMContentLoaded", function() {
	  const toggle = document.getElementById("chat-toggle");
	  const box = document.getElementById("chat-box");
	  const close = document.getElementById("chat-close");
	  const send = document.getElementById("chat-send");
	  const input = document.getElementById("chat-input");
	  const msgBox = document.getElementById("chat-messages");
	
	  toggle.onclick = function() {
	    box.style.display = "flex";
	    toggle.style.display = "none";
	  };
	
	  close.onclick = function() {
	    box.style.display = "none";
	    toggle.style.display = "flex";
	  };
	
	  // --- HÀM GỬI TIN (ĐÃ SỬA) ---
	  function sendMessage() {
	    const text = input.value.trim();
	    if (!text) return;
	    msgBox.innerHTML += '<div class="user-msg"><b>Bạn:</b> <span style="color: black;">' + text + '</span></div>';
	    input.value = "";
	    msgBox.scrollTop = msgBox.scrollHeight; // Cuộn xuống ngay
	
	    fetch("<%=request.getContextPath()%>/ChatBotController", {
	      method: "POST",
	      headers: { "Content-Type": "application/x-www-form-urlencoded; charset=UTF-8" },
	      body: "question=" + encodeURIComponent(text)
	    })
	    .then(res => res.text())
	    .then(data => {
	      // Dòng này của bạn đã đúng (dùng + và class "bot-msg")
	      msgBox.innerHTML += '<div class="bot-msg"><b>Luxcine:</b> ' + data.replace(/\n/g,"<br>") + '</div>';
	      msgBox.scrollTop = msgBox.scrollHeight;
	    });
	  }
	
	  // --- GÁN SỰ KIỆN ---
	  send.onclick = sendMessage; // Gán hàm cho nút gửi
	
	  // Thêm sự kiện gửi bằng phím Enter
	  input.addEventListener("keypress", (e) => {
	    if (e.key === "Enter") {
	      e.preventDefault(); // Ngăn Enter xuống dòng
	      sendMessage();      // Gọi hàm sendMessage
	    }
	  });
	});
	</script>

 </body>
</html>
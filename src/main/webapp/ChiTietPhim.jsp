<%@page import="GheModal.ghe"%>
<%@page import="BapNuocModal.bapnuoc"%>
<%@page import="TaiKhoanModal.taikhoan"%>
<%@page import="PhimModal.phim"%>
<%@page import="LoaiModal.loai"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0" />
  <title>Luxcine - Hệ thống rạp chiếu phim giá rẻ, hiện đại bậc nhất</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
  <link href="https://fonts.googleapis.com/css2?family=Anton&family=Montserrat:wght@400;600;700&display=swap" rel="stylesheet">
  <link rel="stylesheet" href="chiTietPhim.css">
  <script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>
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
					<li class="header_navbar-item">DỊCH VỤ</li>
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
						<form method="post" action="dangki.jsp">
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
    </div>
    <div class="container mt-5">
	    <div class="row">
	        <!-- Thông tin phim -->
	        <%
			    phim p = (phim) request.getAttribute("phim");
			    if (p != null) {
			%>
			<div class="col-md-4 phim-info">
			    <img src="<%= p.getAnh() %>" alt="Ảnh phim">
			</div>
			<div class="col-md-8">
			    <div class="phim-container">
			        <div class="phim-info">
			            <h2 class="section-title"><%= p.getTenPhim() %></h2>
			            <p><strong>Thể loại:</strong> <%= p.getTenTheLoai() %></p>
			            <p><strong>Thời lượng:</strong> <%= p.getThoiLuong() %> phút</p>
			            <p><strong>Khởi chiếu:</strong> <%= p.getNgayKhoiChieu() %></p>
			            <p><strong>Đạo diễn:</strong> <%= p.getDaoDien() %></p>
			            <p><strong>Diễn viên:</strong> <%= p.getDienVien() %></p>
			            <p><strong>Ngôn ngữ:</strong> <%= p.getNgonNgu() %></p>
			            <p><strong>Quốc gia:</strong> <%= p.getQuocGia() %></p>
			            <p><strong>Nội dung:</strong> <%= p.getNoiDung() %></p>
			        </div>
			    </div>
			</div>
			<%
			    }
			%>
	    </div>
    <!-- Lịch chiếu -->
		<%
	    ArrayList<LichChieuModal.lichchieu> dsLichChieu = (ArrayList<LichChieuModal.lichchieu>) request.getAttribute("dsLichChieu");
	    if (dsLichChieu == null || dsLichChieu.size() == 0) {
		%>
	    <div class="chon-ngay mt-5">
	        <h4 class="section-title">Lịch Chiếu</h4>
	        <p class="text-tb"><i class="fa-solid fa-video-slash" style="color: #FFD43B;"></i> Hiện chưa có lịch chiếu</p>
	    </div>
		<%
	    } else {
	        // Lấy danh sách ngày chiếu duy nhất
	        java.util.LinkedHashSet<String> dsNgay = new java.util.LinkedHashSet<>();
	        for (LichChieuModal.lichchieu lc : dsLichChieu) {
	            dsNgay.add(lc.getNgayChieu());
	        }
		%>
	    <div class="chon-ngay mt-5">
	        <h4 class="section-title">Lịch Chiếu</h4>
	        <!-- Chọn ngày -->
	        <div class="chon-ngay">
	            <div class="btn-group">
	                <%
	                    int index = 0;
	                    for (String ngay : dsNgay) {
	                %>
	                <button class="btn btn-outline-light <%= (index == 0) ? "active" : "" %>" data-ngay="ngay<%=index%>"><%=ngay%></button>
	                <%
	                        index++;
	                    }
	                %>
	            </div>
	        </div>
	
	        <!-- Danh sách giờ theo ngày -->
	        <div class="lich-chieu">
	            <%
	                int idx = 0;
	                for (String ngay : dsNgay) {
	            %>
	            <div class="gio-chieu ngay<%=idx%>" style="<%= (idx == 0) ? "" : "display:none;" %>">
	                <%
	                    for (LichChieuModal.lichchieu lc : dsLichChieu) {
	                        if (lc.getNgayChieu().equals(ngay)) {
			                %>
			               <span class="badge gio-chieu-badge" data-malc="<%= lc.getMaLichChieu() %>"
			               data-thoigian="<%= lc.getGioChieu() %>" 
			               data-phong="<%= lc.getMaPhong()%>"
			               data-ngaychieu="<%= lc.getNgayChieu() %>">
							    <%= lc.getGioChieu() %>
							</span>

			                <%
	                        }
	                    }
	                %>
	            </div>
	            <%
	                    idx++;
	                }
	            %>
	        </div>
	    </div>
		<%
		    }
		%>
		<!-- Chọn loại vé -->
	    <div class="chon-loai-ve mt-5">
		    <h4 class="section-title">Chọn Loại Vé</h4>
		    <div class="row">
		        <%
		            ArrayList<LoaiVeModal.loaive> dsLoaiVe = (ArrayList<LoaiVeModal.loaive>) request.getAttribute("dsLoaiVe");
		            if (dsLoaiVe != null && !dsLoaiVe.isEmpty()) {
		                for (LoaiVeModal.loaive lv : dsLoaiVe) {
		        %>
		        <div class="col-md-4 mb-3">
				    <div class="card p-3 text-center" data-maloaive="<%= lv.getMaLoaiVe() %>">
				        <h5><%= lv.getTenLoaiVe() %></h5>
				        <p><%= String.format("%,d VND", lv.getGia()) %></p>
				        <div>
				            <button type="button" class="btn-minus">-</button>
				            <span class="soluong">0</span>
				            <button type="button" class="btn-plus">+</button>
				        </div>
				    </div>
				</div>
		        <%
		                }
		            } else {
		        %>
		        <div class="col-12">
		            <p class="text-tb">Không có loại vé nào khả dụng cho phim này.</p>
		        </div>
		        <%
		            }
		        %>
		    </div>
		</div>
	    <!-- Chọn ghế -->
		<div class="mt-5"> 
		    <h4 class="section-title">Chọn Ghế</h4> 
		    <div class="man-hinh">Màn hình</div> 
		 
		    <div class="ghe-ngoi d-flex flex-wrap justify-content-center gap-2"> 
		        <p class="text-tb">Vui lòng chọn suất chiếu để xem sơ đồ ghế.</p>
		    </div> 
		 
		    <div class="ghe-chuthich mt-4 d-flex justify-content-around"> 
		        <div><span class="legend" style="background:white;"></span> Ghế Thường</div> 
		        <div><span class="legend" style="background:white; width:60px;"></span> Ghế Đôi (2 Người)</div> 
		        <div><span class="legend" style="background:yellow;"></span> Ghế đang chọn</div> 
		        <div><span class="legend" style="background:#555;"></span> Ghế đã đặt</div> 
		    </div> 
		</div>
        <!-- Chọn bắp nước -->
        <%
        	ArrayList<bapnuoc> dsBapNuoc = (ArrayList<bapnuoc>) request.getAttribute("dsBapNuoc");
        %>
        <div class="chon-bap-nuoc">
            <h4 class="section-title">CHỌN BẮP NƯỚC</h4>
            <div class="row">
	            <%
	            	for(bapnuoc bn : dsBapNuoc){
	            %>
	            <div class="col-md-4">
				    <div class="card p-3" 
				         data-macombo="<%=bn.getMaCombo()%>"
				         data-tencombo="<%=bn.getTenCombo()%>"
				         data-gia="<%=bn.getGia()%>"> 
				        <img src="<%=bn.getHinhAnh()%>">
				        <h6><%=bn.getTenCombo() %></h6>
				        <p><%=bn.getMoTa() %></p>
				        <p><%= String.format("%,d", bn.getGia()) %> VND</p>
				        <div>
				            <button type="button" class="btn-minus">-</button>
				            <span class="soluong">0</span>
				            <button type="button" class="btn-plus">+</button>
				        </div>
				    </div>
				</div>
	             <% } %>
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
   	</div>
    <!-- Tổng tiền -->
    <div class="tong-tien-fixed">
        <ul class="tong-tien-ul">
            <li class="rap-title"><%= p.getTenPhim() %></li>
        </ul>
        <ul class="tong-tien-ul">
            <li>Tạm tính: <strong>0 VND</strong></li>
            <li>
			  <form action="ThanhToanController" method="get">
			  	<input type="hidden" name="tenphim" value="<%= p.getTenPhim() %>">
				<input type="hidden" name="thoigian" id="thoigian">
				<input type="hidden" name="phong" id="phong">
				<input type="hidden" name="ngaychieu" id="ngaychieu">
				<input type="hidden" name="malichchieu" id="malichchieu">
				
				
				<!-- thêm các hidden input -->
			    <input type="hidden" name="dsGhe" id="dsGhe">
			    <input type="hidden" name="dsLoaiVe" id="dsLoaiVe">
			    <input type="hidden" name="dsBapNuoc" id="dsBapNuoc">
			    <input type="hidden" name="tongTien" id="tongTien">
			    
			    <button type="submit" class="btn-thanh-toan">Thanh Toán</button>
			  </form>
			</li>
        </ul>
    </div>
	<script>
	document.addEventListener('DOMContentLoaded', () => {
	    // === Xử lý chọn ngày chiếu ===
	    const ngayButtons = document.querySelectorAll('.btn-group .btn-outline-light');
	    const lichChieuGroups = document.querySelectorAll('.gio-chieu');
	
	    ngayButtons.forEach(btn => {
	        btn.addEventListener('click', () => {
	            // Cập nhật nút active
	            ngayButtons.forEach(b => b.classList.remove('active'));
	            btn.classList.add('active');
	
	            // Ẩn hiện giờ chiếu theo ngày
	            const selectedDate = btn.getAttribute('data-ngay');
	            lichChieuGroups.forEach(group => {
	                if (group.classList.contains(selectedDate)) {
	                    group.style.display = 'block';
	                } else {
	                    group.style.display = 'none';
	                }
	            });
	        });
	    });
	    // === Xử lý chọn giờ chiếu ===
	    const gioChieuBadges = document.querySelectorAll(".gio-chieu-badge").forEach(badge => {
	        badge.addEventListener("click", () => {
	            document.getElementById("thoigian").value = badge.getAttribute("data-thoigian");
	            document.getElementById("phong").value = badge.getAttribute("data-phong");
	            document.getElementById("ngaychieu").value = badge.getAttribute("data-ngaychieu");
	            
	            // THÊM DÒNG NÀY
	            document.getElementById("malichchieu").value = badge.getAttribute("data-malc");
	        });
	    });

	 	// === Xử lý chọn suất chiếu ===
	    document.querySelectorAll(".gio-chieu-badge").forEach(badge => {
		    badge.addEventListener("click", () => {
		        document.getElementById("thoigian").value = badge.getAttribute("data-thoigian");
		        document.getElementById("phong").value = badge.getAttribute("data-phong");
		        document.getElementById("ngaychieu").value = badge.getAttribute("data-ngaychieu");
		    });
		});
	 	// === Xử lý chọn suất chiếu ===
	    document.querySelectorAll(".gio-chieu-badge").forEach(badge => {
		    badge.addEventListener("click", () => {
		        document.getElementById("thoigian").value = badge.getAttribute("data-thoigian");
		        document.getElementById("phong").value = badge.getAttribute("data-phong");
		        document.getElementById("ngaychieu").value = badge.getAttribute("data-ngaychieu");
		    });
		});
	});
	</script>
	<!-- AJax ghế -->
	<script>
	document.addEventListener('DOMContentLoaded', () => {
	    // === Xử lý chọn giờ chiếu ===
	    const gioChieuBadges = document.querySelectorAll('.gio-chieu-badge');
	    const gheContainer = document.querySelector('.ghe-ngoi');
	
	    gioChieuBadges.forEach(badge => {
	        badge.addEventListener('click', () => {
	            const maLichChieu = badge.getAttribute('data-malc');
	
	            // Clear cũ
	            gheContainer.innerHTML = "<p>Đang tải ghế...</p>";
	
	            // Gọi Ajax tới servlet
	            fetch('<%= request.getContextPath() %>/LoadGheController?malichchieu=' + maLichChieu)
	                .then(res => res.json())
	                .then(data => {
	                    gheContainer.innerHTML = "";
	                    if (data.length === 0) {
	                        gheContainer.innerHTML = "<p>Không có ghế nào.</p>";
	                    } else {
	                        data.forEach(g => {
	                            const btn = document.createElement("button");
	                            btn.innerText = g.maGhe;
	                            btn.className = (g.loaiGhe.toLowerCase() === "ghế đôi") ? "ghe-doi" : "ghe";
	                            if (g.trangThai === "1") {  // 1 = đã đặt
	                                btn.disabled = true;
	                                btn.classList.add("da-dat");
	                            } else { // 0 = trống
	                                btn.classList.add("trong");
	                            }
	                            gheContainer.appendChild(btn);
	                        });
	                    }
	                })
	                .catch(err => {
	                    gheContainer.innerHTML = "<p>Lỗi tải ghế!</p>";
	                    console.error(err);
	                });
	        });
	    });
	 // Event delegation: click chọn/huỷ chọn ghế
	    gheContainer.addEventListener("click", (e) => {
	        if (e.target.classList.contains("ghe") || e.target.classList.contains("ghe-doi")) {
	            if (!e.target.classList.contains("da-chon")) {
	                e.target.classList.toggle("chon");
	                capNhatHiddenInputs(); // cập nhật input ẩn
	            }
	        }
	    });
	});
	</script>
	<script>
		document.addEventListener("DOMContentLoaded", () => {
	    // ===== VÉ =====
	    document.querySelectorAll(".card[data-maloaive]").forEach(card => {
	        const btnMinus = card.querySelector(".btn-minus");
	        const btnPlus = card.querySelector(".btn-plus");
	        const spanSoLuong = card.querySelector(".soluong");
	
	        const maLoaiVe = card.getAttribute("data-maloaive");
	        const tenLoaiVe = card.querySelector("h5").innerText;
	        const donGia = parseInt(card.querySelector("p").innerText.replace(/\D/g, "")) || 0;
	
	        btnMinus.addEventListener("click", () => {
	            let sl = parseInt(spanSoLuong.innerText);
	            if (sl > 0) sl--;
	            spanSoLuong.innerText = sl;
	            updateCart("ve", maLoaiVe, tenLoaiVe, sl, donGia);
	        });
	
	        btnPlus.addEventListener("click", () => {
	            let sl = parseInt(spanSoLuong.innerText);
	            sl++;
	            spanSoLuong.innerText = sl;
	            updateCart("ve", maLoaiVe, tenLoaiVe, sl, donGia);
	        });
	    });
	    // ===== BẮP NƯỚC =====
	    document.querySelectorAll(".card[data-macombo]").forEach(card => {
		    const maCombo = card.getAttribute("data-macombo");
		    const tenCombo = card.getAttribute("data-tencombo");
		    const gia = parseInt(card.getAttribute("data-gia"), 10);
		
		    const minusBtn = card.querySelector(".btn-minus");
		    const plusBtn = card.querySelector(".btn-plus");
		    const soLuongEl = card.querySelector(".soluong");
		
		    minusBtn.addEventListener("click", () => {
		        let sl = parseInt(soLuongEl.textContent, 10);
		        if (sl > 0) {
		            sl--;
		            soLuongEl.textContent = sl;
		            updateCart("bapnuoc", maCombo, tenCombo, sl, gia);
		        }
		    });
		
		    plusBtn.addEventListener("click", () => {
		        let sl = parseInt(soLuongEl.textContent, 10);
		        sl++;
		        soLuongEl.textContent = sl;
		        updateCart("bapnuoc", maCombo, tenCombo, sl, gia);
		    });
		});
	    // ===== AJAX Update =====
	    function updateCart(type, id, name, soLuong, donGia) {
	        fetch("UpdateGioHangController", {
	            method: "POST",
	            headers: { "Content-Type": "application/json" },
	            body: JSON.stringify({ type, id, name, soLuong, donGia })
	        })
	        .then(res => res.json())
	        .then(data => {
	            document.querySelector(".tong-tien-ul li strong").innerText =
	                data.tongTien.toLocaleString("vi-VN") + " VND";
	            capNhatHiddenInputs(); // cập nhật lại input ẩn
	        })
	        .catch(err => console.error("Lỗi cập nhật giỏ:", err));
		    }
	    
	 	// === Cập nhật input ẩn ===
	    function capNhatHiddenInputs() {
	        // Ghế
	        const gheDaChon = [...document.querySelectorAll(".ghe.chon, .ghe-doi.chon")].map(g => g.innerText);
	        document.getElementById("dsGhe").value = gheDaChon.join(", ");

	        // Loại vé
	        const veList = [];
	        document.querySelectorAll(".card[data-maloaive]").forEach(card => {
	            const tenLoaiVe = card.querySelector("h5").innerText;
	            const sl = parseInt(card.querySelector(".soluong").innerText);
	            if (sl > 0) veList.push(sl + " x " + tenLoaiVe);
	        });
	        document.getElementById("dsLoaiVe").value = veList.join(", ");

	        // Bắp nước
	        const bapList = [];
	        document.querySelectorAll(".card[data-macombo]").forEach(card => {
	            const tenCombo = card.getAttribute("data-tencombo");
	            const sl = parseInt(card.querySelector(".soluong").innerText);
	            if (sl > 0) bapList.push(sl + " x " + tenCombo);
	        });
	        document.getElementById("dsBapNuoc").value = bapList.join(", ");

	        // Tổng tiền
	        const tongTienText = document.querySelector(".tong-tien-ul li strong").innerText;
	        document.getElementById("tongTien").value = tongTienText;
	    	}
		});
		</script>
		<script>
		document.querySelector("form[action='ThanhToanController']").addEventListener("submit", function(e) {
		    const gheDaChon = [...document.querySelectorAll(".ghe.chon, .ghe-doi.chon")];
		    const soLuongGhe = gheDaChon.length;
		
		    let tongSoLuongVe = 0;
		    document.querySelectorAll(".card[data-maloaive] .soluong").forEach(span => {
		        tongSoLuongVe += parseInt(span.innerText) || 0;
		    });
		
		    if (soLuongGhe !== tongSoLuongVe) {
		        e.preventDefault(); // chặn submit
		        Swal.fire({
		            icon: 'error',
		            title: 'Không hợp lệ',
		            text: '⚠️ Số lượng vé phải bằng số lượng ghế đã chọn!',
		            confirmButtonText: 'OK',
		            confirmButtonColor: '#d33'
		        });
		    }
		});
		</script>
</body>
</html>

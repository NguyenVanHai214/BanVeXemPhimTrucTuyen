<%@page import="TaiKhoanModal.taikhoan"%>
<%@page import="LoaiModal.loai"%>
<%@page import="java.util.ArrayList"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
    <script src="https://code.iconify.design/2/2.2.1/iconify.min.js"></script>

    <link href="https://fonts.googleapis.com/css2?family=Anton&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="trangchuAdmin.css">
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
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
            <main class="main-content">
                <h2><i class="fa-solid fa-chart-pie"></i> Bảng Thống Kê Doanh Thu</h2>
                <div class="export-section">
				    <a href="XuatBaoCaoController" class="btn-excel">
				        <i class="fa-solid fa-file-excel"></i> Xuất Báo Cáo Excel
				    </a>
				</div>
                <div class="chart-grid">
                    <div class="chart-card">
                        <h3>Doanh thu tháng hiện tại (Theo ngày)</h3>
                        <canvas id="chartNgay"></canvas>
                    </div>

                    <div class="chart-card">
                        <h3>Doanh thu năm nay (Theo tháng)</h3>
                        <canvas id="chartThang"></canvas>
                    </div>
                </div>
            </main>
        </div>
    </div>
    <script>
        // 1. Lấy dữ liệu từ Server gửi về (đã ép kiểu String trong Controller)
        // Lưu ý: data là chuỗi "[1,2,3]" nên ta dùng JSON.parse để chuyển thành mảng JS
        const labelsNgay = <%= request.getAttribute("chartLabelNgay") %>;
        const dataNgay = <%= request.getAttribute("chartDataNgay") %>;

        const labelsThang = <%= request.getAttribute("chartLabelThang") %>;
        const dataThang = <%= request.getAttribute("chartDataThang") %>;

        // 2. Vẽ biểu đồ Ngày (Line Chart)
        const ctxNgay = document.getElementById('chartNgay').getContext('2d');
        new Chart(ctxNgay, {
            type: 'line', // Dạng đường
            data: {
                labels: labelsNgay,
                datasets: [{
                    label: 'Doanh thu (VND)',
                    data: dataNgay,
                    borderColor: '#3498db',
                    backgroundColor: 'rgba(52, 152, 219, 0.2)',
                    borderWidth: 2,
                    fill: true,
                    tension: 0.3 // Làm cong đường cho đẹp
                }]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {
                        labels: { color: 'white' } // Chữ chú thích màu trắng
                    }
                },
                scales: {
                    y: {
                        beginAtZero: true,
                        ticks: { color: 'white' }, // Số trục dọc màu trắng
                        grid: { color: 'rgba(255,255,255,0.1)' } // Đường kẻ lưới mờ
                    },
                    x: {
                        ticks: { color: 'white' }, // Chữ trục ngang màu trắng
                        grid: { color: 'rgba(255,255,255,0.1)' }
                    }
                }
            }
        });

        // 3. Vẽ biểu đồ Tháng (Bar Chart)
        const ctxThang = document.getElementById('chartThang').getContext('2d');
        new Chart(ctxThang, {
            type: 'bar', // Dạng cột
            data: {
                labels: labelsThang,
                datasets: [{
                    label: 'Doanh thu (VND)',
                    data: dataThang,
                    backgroundColor: [
                        'rgba(255, 99, 132, 0.7)',
                        'rgba(54, 162, 235, 0.7)',
                        'rgba(255, 206, 86, 0.7)',
                        'rgba(75, 192, 192, 0.7)',
                        'rgba(153, 102, 255, 0.7)',
                        'rgba(255, 159, 64, 0.7)'
                    ],
                    borderWidth: 1
                }]
            },
            options: {
                responsive: true,
                plugins: {
                    legend: {
                        labels: { color: 'white' } // Chữ chú thích màu trắng
                    }
                },
                scales: {
                    y: {
                        beginAtZero: true,
                        ticks: { color: 'white' }, // Số trục dọc màu trắng
                        grid: { color: 'rgba(255,255,255,0.1)' } // Đường kẻ lưới mờ
                    },
                    x: {
                        ticks: { color: 'white' }, // Chữ trục ngang màu trắng
                        grid: { color: 'rgba(255,255,255,0.1)' }
                    }
                }
            }
        });
    </script>
</body>
</html>
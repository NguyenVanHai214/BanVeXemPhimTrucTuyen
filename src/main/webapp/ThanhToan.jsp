<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Tiến Hành Thanh Toán</title>
  <link rel="stylesheet" href="thanhtoan.css">
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>
<body>
  <div class="payment-container">
    <h2><i class="fa-solid fa-credit-card"></i> Tiến Hành Thanh Toán</h2>
    <p>Vui lòng quét mã QR để hoàn tất thanh toán trong <span id="countdown">10:00</span></p>

    <!-- Thông tin đơn hàng -->
    <div class="order-summary">
      <h3>Thông Tin Đơn Hàng</h3>
      <ul>
        <li><strong>Tên Phim: </strong><%= request.getAttribute("tenPhim") %></li>
        <li><strong>Ngày chiếu: </strong><%= request.getAttribute("ngayChieu") %></li>
        <li><strong>Giờ chiếu: </strong> <%= request.getAttribute("thoiGian") %></li>
        <li><strong>Phòng: </strong><%= request.getAttribute("phong") %></li>
        <li><strong>Ghế: </strong><%= request.getAttribute("dsGhe") %></li>
		<li><strong>Loại vé: </strong><%= request.getAttribute("dsLoaiVe") %></li>
		<li><strong>Bắp nước: </strong><%= request.getAttribute("dsBapNuoc") %></li>
      </ul>
      <div class="total-box">
        <span>Tổng tiền:</span>
        <strong><%= request.getAttribute("tongTien") %></strong>
      </div>
    </div>

    <!-- QR Code -->
	<div class="qr-box">
	  <img src="<%= request.getAttribute("MaQr") %>" alt="QR Code Thanh Toán" class="img-fluid" />
	  <p>Quét mã bằng <strong>Mobile Banking</strong> để thanh toán đúng số tiền</p>
	</div>
		
    <!-- Nút -->
    <div class="btn-group">
      <form action="XacNhanThanhToanController" method="post">
      		<!-- Hidden input mang dữ liệu từ request -->
      		<input type="hidden" name="soHoaDon" value="<%= request.getAttribute("soHoaDon") %>">
		    <input type="hidden" name="tenPhim" value="<%= request.getAttribute("tenPhim") %>">
		    <input type="hidden" name="ngayChieu" value="<%= request.getAttribute("ngayChieu") %>">
		    <input type="hidden" name="thoiGian" value="<%= request.getAttribute("thoiGian") %>">
		    <input type="hidden" name="phong" value="<%= request.getAttribute("phong") %>">
		    <input type="hidden" name="dsGhe" value="<%= request.getAttribute("dsGhe") %>">
		    <input type="hidden" name="dsLoaiVe" value="<%= request.getAttribute("dsLoaiVe") %>">
		    <input type="hidden" name="dsBapNuoc" value="<%= request.getAttribute("dsBapNuoc") %>">
		    <input type="hidden" name="tongTien" value="<%= request.getAttribute("tongTien") %>">
		    <button type="submit" class="btn btn-confirm">
		      <i class="fa-solid fa-check"></i> Xác Nhận Đã Thanh Toán
		    </button>
      </form>
      <a href="TrangChuController" class="btn btn-cancel"><i class="fa-solid fa-xmark"></i> Hủy</a>
    </div>
  </div>

  <script>
  document.addEventListener("DOMContentLoaded", function () {
	    let time = 600; // 600 giây
	    const countdownEl = document.getElementById("countdown");

	    function updateCountdown() {
	      if (time >= 0) {
	        let minutes = Math.floor(time / 60);
	        let seconds = time % 60;
	        countdownEl.textContent =
	          minutes + ":" + (seconds < 10 ? "0" : "") + seconds;
	        time--;
	      } else {
	        countdownEl.textContent = "Hết hạn";
	        alert("Hết thời gian thanh toán, vui lòng đặt lại vé!");
	        window.location.href = "index.jsp";
	      }
	    }

	    updateCountdown(); // chạy ngay lần đầu
	    setInterval(updateCountdown, 1000); // sau đó lặp lại
	  });
  </script>
</body>
</html>

package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import GheModal.ghebo;
import HoaDonModal.HoaDonBo;
import TaiKhoanModal.taikhoan;

@WebServlet("/XacNhanThanhToanController")
public class XacNhanThanhToanController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public XacNhanThanhToanController() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        response.setCharacterEncoding("utf-8");

        try {
            HttpSession session = request.getSession();
            taikhoan tk = (taikhoan) session.getAttribute("dn");
            if (tk == null) {
                response.sendRedirect("DangNhapController");
                return;
            }

            // === Lấy dữ liệu từ form (hidden input trong thanhtoan.jsp) ===
            String soHoaDon = request.getParameter("soHoaDon");
            String tenPhim   = request.getParameter("tenPhim");
            String ngayChieu = request.getParameter("ngayChieu");
            String thoiGian  = request.getParameter("thoiGian");
            String phong     = request.getParameter("phong");
            String dsGhe     = request.getParameter("dsGhe");
            String dsLoaiVe  = request.getParameter("dsLoaiVe");
            String dsBapNuoc = request.getParameter("dsBapNuoc");
            String tongTien  = request.getParameter("tongTien");

            boolean kq = true;
            if (kq) {
            	if (dsGhe != null && !dsGhe.isEmpty()) {
                    ghebo gbo = new ghebo();
                    String[] gheArray = dsGhe.split(",\\s*"); // tách theo dấu phẩy
                    for (String ghe : gheArray) {
                    	gbo.capNhatTrangThai(ghe.trim(), "Đã đặt");
                    }
                }
            	// === Gửi email xác nhận ===
                String subject = "Xác nhận đặt vé thành công - Luxcine";
                String body = "<div style='font-family: Arial, sans-serif; background-color: #1a1a2e; padding: 40px 0; margin: 0;'>"
                        + "  <table align='center' border='0' cellpadding='0' cellspacing='0' width='600' style='border-collapse: collapse; background-color: #24243e; border-radius: 16px; overflow: hidden; box-shadow: 0 10px 30px rgba(0,0,0,0.5);'>"
                        
                        // --- HEADER: LOGO & THÔNG BÁO ---
                        + "    <tr>"
                        + "      <td align='center' style='padding: 30px 0 20px 0; border-bottom: 2px solid #f3ea28;'>"
                        + "        <h2 style='color: #f3ea28; margin: 0; font-size: 28px; letter-spacing: 2px; text-transform: uppercase;'>LUXCINE</h2>"
                        + "        <p style='color: #a0a0a0; font-size: 14px; margin-top: 5px;'>Đặt vé thành công / Booking Confirmed</p>"
                        + "      </td>"
                        + "    </tr>"
                        + "    <tr>"
                        + "      <td style='padding: 30px 40px;'>"
                        + "        <p style='color: #ffffff; font-size: 16px; margin: 0;'>Xin chào <strong>" + tk.getHoTen() + "</strong>,</p>"
                        + "        <h1 style='color: #f3ea28; font-size: 26px; margin: 15px 0 25px 0; line-height: 1.4; text-transform: uppercase; border-left: 4px solid #f3ea28; padding-left: 15px;'>" 
                        +             tenPhim 
                        + "        </h1>"
                 // --- GRID: THÔNG TIN CHI TIẾT (Dùng Table lồng để chia cột đẹp trên mọi email) ---
                        + "        <table width='100%' border='0' cellspacing='0' cellpadding='0'>"
                        + "          <tr>"
                        + "            <td width='50%' style='padding-bottom: 20px; vertical-align: top;'>"
                        + "              <p style='color: #888; font-size: 12px; margin: 0; text-transform: uppercase;'>Ngày chiếu</p>"
                        + "              <p style='color: #fff; font-size: 16px; font-weight: bold; margin: 5px 0 0 0;'>" + ngayChieu + "</p>"
                        + "            </td>"
                        + "            <td width='50%' style='padding-bottom: 20px; vertical-align: top;'>"
                        + "              <p style='color: #888; font-size: 12px; margin: 0; text-transform: uppercase;'>Giờ chiếu</p>"
                        + "              <p style='color: #f3ea28; font-size: 18px; font-weight: bold; margin: 5px 0 0 0;'>" + thoiGian + "</p>"
                        + "            </td>"
                        + "          </tr>"
                        + "          <tr>"
                        + "            <td style='padding-bottom: 20px; vertical-align: top;'>"
                        + "              <p style='color: #888; font-size: 12px; margin: 0; text-transform: uppercase;'>Phòng Chiếu</p>"
                        + "              <p style='color: #fff; font-size: 16px; font-weight: bold; margin: 5px 0 0 0;'>" + phong + "</p>"
                        + "            </td>"
                        + "            <td style='padding-bottom: 20px; vertical-align: top;'>"
                        + "              <p style='color: #888; font-size: 12px; margin: 0; text-transform: uppercase;'>Ghế ngồi</p>"
                        + "              <p style='color: #f3ea28; font-size: 16px; font-weight: bold; margin: 5px 0 0 0;'>" + dsGhe + "</p>"
                        + "            </td>"
                        + "          </tr>"
                        + "        </table>"
                        // --- ĐƯỜNG KẺ NÉT ĐỨT (Tạo cảm giác vé xé) ---
                        + "        <div style='border-top: 2px dashed #444; margin: 20px 0;'></div>"
                        // --- CHI TIẾT THANH TOÁN ---
                        + "        <table width='100%' border='0' cellspacing='0' cellpadding='0'>"
                        + "          <tr>"
                        + "            <td style='padding: 5px 0; color: #ccc;'>Loại vé:</td>"
                        + "            <td align='right' style='padding: 5px 0; color: #fff;'>" + dsLoaiVe + "</td>"
                        + "          </tr>"
                        + "          <tr>"
                        + "            <td style='padding: 5px 0; color: #ccc;'>Bắp nước:</td>"
                        + "            <td align='right' style='padding: 5px 0; color: #fff;'>" + (dsBapNuoc.isEmpty() ? "Không có" : dsBapNuoc) + "</td>"
                        + "          </tr>"
                        + "          <tr>"
                        + "            <td style='padding: 15px 0; color: #f3ea28; font-size: 18px; font-weight: bold;'>TỔNG TIỀN:</td>"
                        + "            <td align='right' style='padding: 15px 0; color: #f3ea28; font-size: 24px; font-weight: bold;'>" +  tongTien + "</td>"
                        + "          </tr>"
                        + "        </table>"
                        + "      </td>"
                        + "    </tr>"
                        
                        // --- FOOTER: MÃ QR GIẢ LẬP & LỜI NHẮN ---
                        + "    <tr>"
                        + "      <td align='center' style='background-color: #151525; padding: 20px;'>"
                        // Dùng ảnh barcode online để tạo cảm giác vé thật
                        + "        <img src='https://bwipjs-api.metafloor.com/?bcid=code128&text=LUXCINE" + System.currentTimeMillis() + "&scale=2&rot=N&incltext=N&color=ffffff' alt='Barcode' style='height: 50px; opacity: 0.8;'>"
                        + "        <p style='color: #666; font-size: 12px; margin-top: 15px;'>Vui lòng đưa mã vé này tại quầy soát vé.<br>© 2025 Luxcine Cinema - 193 Bà Triệu, Huế</p>"
                        + "      </td>"
                        + "    </tr>"
                        + "  </table>"
                        + "</div>";
                Email.Email.sendEmail(tk.getEmail(), subject, body);
                request.setAttribute("message", "Thanh toán thành công!");
            } else {
                request.setAttribute("message", "Thanh toán thất bại hoặc không tìm thấy hóa đơn!");
            }

            // === Truyền lại dữ liệu sang JSP để hiển thị ===
            request.setAttribute("soHoaDon", soHoaDon);
            request.setAttribute("tenPhim", tenPhim);
            request.setAttribute("ngayChieu", ngayChieu);
            request.setAttribute("thoiGian", thoiGian);
            request.setAttribute("phong", phong);
            request.setAttribute("dsGhe", dsGhe);
            request.setAttribute("dsLoaiVe", dsLoaiVe);
            request.setAttribute("dsBapNuoc", dsBapNuoc);
            request.setAttribute("tongTien", tongTien);

            request.getRequestDispatcher("XacNhanThanhToan.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}

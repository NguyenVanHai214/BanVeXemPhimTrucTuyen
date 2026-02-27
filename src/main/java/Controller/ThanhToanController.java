package Controller;

import java.io.IOException;
import java.net.URLEncoder;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import BapNuocModal.bapnuocbo;
// Kiểm tra lại tên package chứa BapNuocDao của bạn cho đúng (VD: BapNuocModal)
import BapNuocModal.bapnuocdao;
import ChiTietHoaDonModal.ChiTietHoaDonBo;
import ChiTietHoaDonModal.ChiTietHoaDonDao;
import HoaDonModal.HoaDonBo;
import HoaDonModal.HoaDonDao;
import VeModal.VeBo;
import VeModal.VeDao;
import TaiKhoanModal.taikhoan;

@WebServlet("/ThanhToanController")
public class ThanhToanController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            request.setCharacterEncoding("UTF-8");
            HttpSession session = request.getSession();
            taikhoan tk = (taikhoan) session.getAttribute("dn");
            
            if (tk == null) {
                response.sendRedirect("DangNhapController");
                return;
            }

            // 1. Lấy dữ liệu từ Form
            int maTK = tk.getMaTK();
            String soHoaDon = "HD" + System.currentTimeMillis();
            String tenPhim = request.getParameter("tenphim");
            String thoiGian = request.getParameter("thoigian");
            String phong = request.getParameter("phong");
            String ngayChieu = request.getParameter("ngaychieu");
            String gheStr = request.getParameter("dsGhe"); 
            String loaiVe = request.getParameter("dsLoaiVe");
            String bapNuoc = request.getParameter("dsBapNuoc"); // Ví dụ: "1 x Bắp ngọt, 2 x Pepsi"
            
            String tongTienStr = request.getParameter("tongTien");
            String maLichChieu = request.getParameter("malichchieu");

            long tongTien = 0;
            if (tongTienStr != null && !tongTienStr.trim().isEmpty()) {
                tongTien = Long.parseLong(tongTienStr.replaceAll("[^0-9]", ""));
            }
            HoaDonBo hdBo = new HoaDonBo();
            VeBo veBo = new VeBo();
            ChiTietHoaDonBo ctBo = new ChiTietHoaDonBo();
            bapnuocbo bnBo = new bapnuocbo();

            // 3. THÊM HÓA ĐƠN
            long maHoaDonMoi = hdBo.ThemHoaDon(maTK, soHoaDon, tenPhim, ngayChieu, thoiGian, phong, gheStr, loaiVe, bapNuoc, tongTien);

            if (maHoaDonMoi > 0) {
                
                // Biến dùng để cộng dồn tiền combo, phục vụ tính tiền vé sau này
                long tongTienCombo = 0;

                // --- A. XỬ LÝ COMBO TRƯỚC (Để lấy giá chính xác từ CSDL) ---
                if (bapNuoc != null && !bapNuoc.trim().isEmpty()) {
                    String[] arrCombo = bapNuoc.split(","); 
                    
                    for (String item : arrCombo) {
                        item = item.trim(); 
                        if(!item.isEmpty()) {
                            
                            String tenLuu = item; 
                            int soLuongLuu = 1;

                            // Xử lý tách chuỗi nếu có dạng "2 x Pepsi"
                            if (item.contains("x")) {
                                try {
                                    String[] phanTach = item.split("x"); 
                                    soLuongLuu = Integer.parseInt(phanTach[0].trim());
                                    tenLuu = phanTach[1].trim();
                                } catch (Exception e) {
                                    System.out.println("Lỗi tách chuỗi combo: " + e.getMessage());
                                }
                            }

                            // --- GỌI DAO ĐỂ LẤY GIÁ TỪ DB ---
                            long giaComboDon = bnBo.getGiaTienByTen(tenLuu);

                            // Cộng dồn vào tổng tiền combo
                            tongTienCombo += (giaComboDon * soLuongLuu);

                            // Lưu chi tiết: MaVe = null, Có tên Combo, Có giá tiền chuẩn
                            ctBo.themChiTiet(maHoaDonMoi, null, tenLuu, soLuongLuu, (double)giaComboDon);
                        }
                    }
                }

                // --- B. XỬ LÝ VÉ SAU (Tính giá dựa trên phần tiền còn lại) ---
                if (gheStr != null && !gheStr.trim().isEmpty()) {
                    String[] arrGhe = gheStr.split(",");
                    
                    // Logic: Tổng tiền vé = Tổng bill - Tổng tiền Combo đã tính ở trên
                    long tongTienVe = tongTien - tongTienCombo;
                    
                    // Giá 1 vé = Tổng tiền vé / Số lượng ghế
                    double giaVeDon = (arrGhe.length > 0) ? (double)tongTienVe / arrGhe.length : 0;

                    for (String ghe : arrGhe) {
                        long maVeMoi = veBo.themVe(maLichChieu, ghe.trim(), maTK, phong);
                        if (maVeMoi > 0) {
                            // Lưu Vé: MaVe có số, TenCombo null, Giá vé đã tính đúng
                            ctBo.themChiTiet(maHoaDonMoi, maVeMoi, null, 1, giaVeDon);
                        }
                    }
                }

                // 4. CHUẨN BỊ DỮ LIỆU SANG TRANG QR
                request.setAttribute("soHoaDon", soHoaDon);
                request.setAttribute("tenPhim", tenPhim);
                request.setAttribute("thoiGian", thoiGian);
                request.setAttribute("phong", phong);
                request.setAttribute("ngayChieu", ngayChieu);
                request.setAttribute("dsGhe", gheStr);
                request.setAttribute("dsLoaiVe", loaiVe);
                request.setAttribute("dsBapNuoc", bapNuoc);
                request.setAttribute("tongTien", tongTienStr); 

                // Tạo mã QR
                String bankId = "970422";
                String STK = "8634567890";
                String NoiDung = "Thanh toan " + soHoaDon;
                String MaQr = "https://img.vietqr.io/image/" + bankId + "-" + STK + "-qr_only.png"
                            + "?amount=" + tongTien + "&addInfo=" + URLEncoder.encode(NoiDung, "UTF-8");
                request.setAttribute("MaQr", MaQr);

                RequestDispatcher rd = request.getRequestDispatcher("ThanhToan.jsp");
                rd.forward(request, response);
                
            } else {
                response.sendRedirect("error.jsp");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }
}
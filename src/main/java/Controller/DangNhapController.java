package Controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import LoaiModal.loaibo;
import TaiKhoanModal.taikhoan;
import TaiKhoanModal.taikhoanbo;
import nl.captcha.Captcha; // Import thư viện Captcha

@WebServlet("/DangNhapController")
public class DangNhapController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public DangNhapController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            // 1. Luôn lấy danh sách loại (để hiển thị Header không bị lỗi)
            loaibo lbo = new loaibo();
            request.setAttribute("dsloai", lbo.getLoai());
            request.setCharacterEncoding("UTF-8");

            // 2. Lấy session và biến đếm số lần nhập sai
            HttpSession session = request.getSession();
            Integer SoLanNhap = (Integer) session.getAttribute("SoLanNhap");
            if (SoLanNhap == null) {
                SoLanNhap = 0;
            }

            String TenDangNhap = request.getParameter("username");
            String MatKhau = request.getParameter("password");

            // Chỉ xử lý khi người dùng bấm nút Đăng nhập (có gửi dữ liệu lên)
            if (TenDangNhap != null && MatKhau != null) {

                // --- LOGIC CAPTCHA: Nếu sai >= 3 lần thì kiểm tra Captcha ---
                if (SoLanNhap >= 3) {
                    Captcha captcha = (Captcha) session.getAttribute(Captcha.NAME);
                    String answer = request.getParameter("answer");

                    if (answer == null || captcha == null || !captcha.isCorrect(answer)) {
                        request.setAttribute("loi", "Mã Captcha không đúng!");
                        // Giữ nguyên số lần nhập sai để hiện lại captcha
                        RequestDispatcher rd = request.getRequestDispatcher("DangNhap.jsp");
                        rd.forward(request, response);
                        return; // Dừng lại, không kiểm tra pass nữa
                    }
                }
                // -----------------------------------------------------------

                taikhoanbo tkbo = new taikhoanbo();
                taikhoan tk = tkbo.KtDangNhap(TenDangNhap, MatKhau);

                if (tk != null) {
                    // Đăng nhập THÀNH CÔNG
                    session.setAttribute("dn", tk);
                    
                    // Reset số lần nhập sai về 0
                    session.setAttribute("SoLanNhap", 0); 
                    
                    // Phân quyền
                    if ("admin".equalsIgnoreCase(tk.getVaiTro())) {
                        response.sendRedirect("TrangChuAdminController");
                    } else {
                        response.sendRedirect("TrangChuController");
                    }
                    return; // Return để tránh chạy code forward bên dưới
                } else {
                    // Đăng nhập THẤT BẠI
                    SoLanNhap++; // Tăng số lần sai
                    session.setAttribute("SoLanNhap", SoLanNhap); // Lưu lại vào session
                    
                    request.setAttribute("loi", "Sai tài khoản hoặc mật khẩu!");
                    
                    // Nếu vừa sai lần thứ 3, thông báo cho người dùng biết sắp phải nhập captcha
                    if (SoLanNhap >= 3) {
                       request.setAttribute("loi", "Bạn đã nhập sai quá 3 lần, vui lòng nhập mã xác nhận!");
                    }
                }
            } 
            
            // Forward về trang đăng nhập (hiển thị lỗi hoặc trang ban đầu)
            RequestDispatcher rd = request.getRequestDispatcher("DangNhap.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
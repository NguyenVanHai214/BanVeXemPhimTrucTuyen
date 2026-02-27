package Controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import TaiKhoanModal.taikhoanbo;
import mahoa.MaHoa;

@WebServlet("/DangKiController")
public class DangKiController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("DangKi.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        String tenDangNhap = request.getParameter("username");
        String email = request.getParameter("email");
        String matKhau = request.getParameter("password");
        String matKhauNhapLai = request.getParameter("nhaplai_password");
        String hoTen = request.getParameter("hoten");
        String vaiTro = "khachhang";

        try {
            taikhoanbo tkbo = new taikhoanbo();
            
            
            // Kiểm tra mật khẩu
            if (matKhau.length() < 6 || !matKhau.equals(matKhauNhapLai)) {
                request.setAttribute("thongbao", "Mật khẩu phải từ 6 ký tự trở lên");
                request.setAttribute("loaiTB", "error");
                request.getRequestDispatcher("DangKi.jsp").forward(request, response);
                return;
            }

            // Kiểm tra tài khoản trùng
            if (tkbo.KtTaiKhoan(tenDangNhap)) {
                request.setAttribute("thongbao", "Tên đăng nhập đã tồn tại. Vui lòng chọn tên khác.");
                request.setAttribute("loaiTB", "error");
                request.getRequestDispatcher("DangKi.jsp").forward(request, response);
                return;
            }
            // Mã hóa MD5
            String passMD5 = MaHoa.ecrypt(matKhau);

            // Đăng ký
            int kq = tkbo.dangKy(tenDangNhap, hoTen, email, passMD5, vaiTro);
            if (kq > 0) {
                // Thành công → chuyển sang trang đăng nhập
                // Hoặc nếu muốn thông báo trên chính trang này:
                request.setAttribute("thongbao", "Đăng ký thành công! Đang chuyển trang.");
                request.setAttribute("loaiTB", "success");
                // request.getRequestDispatcher("DangKi.jsp").forward(request, response);
                request.setAttribute("redirect", "DangNhapController"); // set URL sẽ chuyển sau vài giây
                request.getRequestDispatcher("DangKi.jsp").forward(request, response);

            } else {
                request.setAttribute("thongbao", "Đăng ký thất bại. Vui lòng thử lại.");
                request.setAttribute("loaiTB", "error");
                request.getRequestDispatcher("DangKi.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("thongbao", "Lỗi hệ thống: " + e.getMessage());
            request.setAttribute("loaiTB", "error");
            request.getRequestDispatcher("DangKi.jsp").forward(request, response);
        }
    }
}

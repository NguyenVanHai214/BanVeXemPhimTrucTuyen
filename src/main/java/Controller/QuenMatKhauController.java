package Controller;

import java.io.IOException;
import java.util.Random;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import TaiKhoanModal.taikhoandao; // Sử dụng DAO bạn vừa cập nhật
import Email.Email;               // Sử dụng class Email bạn đã viết
import mahoa.MaHoa;               // Sử dụng class Mã hóa của bạn

@WebServlet("/QuenMatKhauController")
public class QuenMatKhauController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public QuenMatKhauController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        HttpSession session = request.getSession();

        // Kiểm tra nếu không có action thì đá về trang đầu
        if (action == null) {
            response.sendRedirect("quenMatKhau.jsp");
            return;
        }

        try {
            // --- BƯỚC 1: NHẬN EMAIL & GỬI OTP ---
            if (action.equals("guiOTP")) {
                String email = request.getParameter("email");
                taikhoandao dao = new taikhoandao();

                // Kiểm tra email có tồn tại không
                if (dao.KiemTraEmail(email)) {
                    // 1. Tạo mã OTP ngẫu nhiên 6 số
                    Random rand = new Random();
                    int otpValue = rand.nextInt(900000) + 100000; // Số từ 100000 đến 999999
                    String otp = String.valueOf(otpValue);

                    // 2. Nội dung Email (HTML đẹp)
                    String subject = "Mã xác nhận quên mật khẩu Luxcine";
                    String content = "<div style='font-family: Arial, sans-serif; padding: 20px; background-color: #f4f4f4;'>"
                            + "<div style='background-color: #fff; padding: 20px; border-radius: 10px; max-width: 500px; margin: auto;'>"
                            + "<h2 style='color: #2a2a5e;'>Xác nhận tài khoản Luxcine</h2>"
                            + "<p>Xin chào, bạn vừa yêu cầu lấy lại mật khẩu.</p>"
                            + "<p>Mã xác nhận (OTP) của bạn là:</p>"
                            + "<h1 style='color: #f3ea28; background-color: #2a2a5e; padding: 10px; text-align: center; letter-spacing: 5px; border-radius: 5px;'>" + otp + "</h1>"
                            + "<p>Mã này có hiệu lực trong 5 phút. Vui lòng không chia sẻ mã này cho người khác.</p>"
                            + "<p>Trân trọng,<br>Đội ngũ Luxcine</p>"
                            + "</div></div>";

                    // Gọi hàm gửi mail từ class Email
                    Email.sendEmail(email, subject, content);

                    // 3. LƯU VÀO SESSION để lát nữa kiểm tra
                    session.setAttribute("otpCuaServer", otp);
                    session.setAttribute("emailCanDoiPass", email);

                    // Chuyển sang trang nhập OTP
                    request.getRequestDispatcher("xacNhanOTP.jsp").forward(request, response);

                } else {
                    request.setAttribute("error", "Email không tồn tại trong hệ thống!");
                    request.getRequestDispatcher("quenMatKhau.jsp").forward(request, response);
                }
            }

            // --- BƯỚC 2: KIỂM TRA MÃ OTP ---
            else if (action.equals("xacNhanOTP")) {
                String otpNguoiDungNhap = request.getParameter("otpInput");
                String otpServer = (String) session.getAttribute("otpCuaServer");

                if (otpServer != null && otpServer.equals(otpNguoiDungNhap)) {
                    // Mã đúng -> Chuyển sang trang đổi pass
                    request.getRequestDispatcher("datLaiMatKhau.jsp").forward(request, response);
                } else {
                    request.setAttribute("error", "Mã xác nhận không đúng!");
                    request.getRequestDispatcher("xacNhanOTP.jsp").forward(request, response);
                }
            }

            // --- BƯỚC 3: ĐỔI MẬT KHẨU MỚI ---
            else if (action.equals("doiMatKhau")) {
                String newPass = request.getParameter("newPass");
                String confirmPass = request.getParameter("confirmPass");
                String email = (String) session.getAttribute("emailCanDoiPass");

                // Check kỹ nếu session bị mất (do để lâu quá)
                if (email == null) {
                    response.sendRedirect("quenMatKhau.jsp");
                    return;
                }

                if (newPass.equals(confirmPass)) {
                    // 1. Mã hóa MD5 mật khẩu mới
                    String passEncoded = MaHoa.ecrypt(newPass);

                    // 2. Cập nhật vào Database
                    taikhoandao dao = new taikhoandao();
                    dao.CapNhatMatKhau(email, passEncoded);

                    // 3. Xóa Session OTP cho bảo mật
                    session.removeAttribute("otpCuaServer");
                    session.removeAttribute("emailCanDoiPass");

                    // 4. Thông báo và chuyển về trang đăng nhập
                    request.setAttribute("msg", "Đổi mật khẩu thành công! Vui lòng đăng nhập.");
                    request.getRequestDispatcher("DangNhapController").forward(request, response);

                } else {
                    request.setAttribute("error", "Mật khẩu nhập lại không khớp!");
                    request.getRequestDispatcher("datLaiMatKhau.jsp").forward(request, response);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            // Nếu có lỗi hệ thống thì báo ra console và giữ người dùng ở trang hiện tại
            request.setAttribute("error", "Lỗi hệ thống: " + e.getMessage());
            request.getRequestDispatcher("quenMatKhau.jsp").forward(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
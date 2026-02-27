package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import HoaDonModal.HoaDonBo;
import HoaDonModal.HoaDonDao;
import HoaDonModal.hoadon;
import LoaiModal.loaibo;
import TaiKhoanModal.taikhoan;

/**
 * Servlet implementation class LichSuController
 */
@WebServlet("/LichSuController")
public class LichSuController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LichSuController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
            request.setCharacterEncoding("UTF-8");
            HttpSession session = request.getSession();
            taikhoan tk = (taikhoan) session.getAttribute("dn");
            if (tk == null) {
                response.sendRedirect("DangNhapController"); 
                return;
            }

            loaibo lbo = new loaibo();
			request.setAttribute("dsloai", lbo.getLoai());

            HoaDonBo hdbo = new HoaDonBo();
            ArrayList<hoadon> dsLichSu = hdbo.getLichSuMuaHang(tk.getMaTK());
         // --- THÊM 2 DÒNG NÀY ĐỂ KIỂM TRA ---
            System.out.println("Mã khách hàng đang xem: " + tk.getMaTK());
            System.out.println("Số lượng hóa đơn tìm thấy: " + dsLichSu.size());
            request.setAttribute("dsLichSu", dsLichSu);

            // 4. Chuyển sang trang JSP
            RequestDispatcher rd = request.getRequestDispatcher("LichSuMuaHang.jsp");
            rd.forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

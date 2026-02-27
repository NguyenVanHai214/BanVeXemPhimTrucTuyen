package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import TaiKhoanModal.taikhoan;
import TaiKhoanModal.taikhoanbo;

/**
 * Servlet implementation class TaiKhoanController
 */
@WebServlet("/TaiKhoanController")
public class TaiKhoanController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TaiKhoanController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			taikhoanbo tkbo = new taikhoanbo();
			request.setAttribute("dsTaiKhoan", tkbo.getTaiKhoan());
			
			String TenTaiKhoan = request.getParameter("tendangnhap");
			String putXoa = request.getParameter("putXoa");
			String putCapNhat = request.getParameter("putCapNhat");
			
			
			if(putXoa != null) {
				tkbo.XoaTaiKhoan(putXoa);
			}
			if (putCapNhat != null) {
	            String tendangnhap = request.getParameter("tendangnhap");
	            String hoten = request.getParameter("hoten");
	            String email = request.getParameter("email");
	            String matkhau = request.getParameter("matkhau");
	            String vaitro = request.getParameter("vaitro");
	            String ngaydangki_raw = request.getParameter("ngaydangki");

	            java.sql.Date ngaydangki = java.sql.Date.valueOf(ngaydangki_raw); // Chuẩn hóa thành kiểu Date

	            boolean capnhat = tkbo.CapNhatTaiKhoan(tendangnhap, hoten, email, matkhau, vaitro, ngaydangki);
	            if (capnhat) {
	                request.setAttribute("thongbao", "Cập nhật thành công!");
	            } else {
	                request.setAttribute("thongbao", "Cập nhật thất bại!");
	            }
			}
			//Tìm kiếm tài khoản
			String key = request.getParameter("keyTimkiem");
			ArrayList<taikhoan> dsTaiKhoan = new ArrayList<taikhoan>();
			if (key != null && !key.trim().isEmpty()) {
			    dsTaiKhoan = tkbo.TimKiem(key);
			} else {
			    dsTaiKhoan = tkbo.getTaiKhoan();
			}
			
			request.setAttribute("dsTaiKhoan", dsTaiKhoan);
			RequestDispatcher rd = request.getRequestDispatcher("TaiKhoan.jsp");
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

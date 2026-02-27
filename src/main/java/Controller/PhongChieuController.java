package Controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import PhongChieuModel.phongchieubo;

/**
 * Servlet implementation class PhongChieuController
 */
@WebServlet("/PhongChieuController")
public class PhongChieuController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public PhongChieuController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			//Lấy danh sách phòng chiếu
			phongchieubo pcbo = new phongchieubo();
			request.setAttribute("dsPhongChieu", pcbo.getPhong());
			
			response.setCharacterEncoding("UTF-8");
			request.setCharacterEncoding("UTF-8");
			String MaPhong = request.getParameter("maphong");
			String TenPhong = request.getParameter("tenphong");
			String soluongGhe = request.getParameter("soluongghe");
			int SoLuongGhe = 0;
			if(soluongGhe != null && !soluongGhe.isEmpty()) {
				SoLuongGhe = Integer.parseInt(soluongGhe);
			}
			String putThem = request.getParameter("putThem");
			String putXoa = request.getParameter("putXoa");
			String putCapNhat = request.getParameter("putCapNhat");
			
			if(putThem != null) {
				boolean ThemPhongChieu = pcbo.ThemPhongChieu(MaPhong, TenPhong, SoLuongGhe);
				if(ThemPhongChieu) {
					 request.setAttribute("thongbao", "Thêm Phòng chiếu thành công!");
				}
				else {
					 request.setAttribute("thongbao", "Thêm Phòng chiếu thất bại! Vui lòng kiểm tra dữ liệu.");
				}
			}
			else if (putXoa != null) {
				boolean XoaPhongChieu = pcbo.XoaPhongChieu(MaPhong);
				if(XoaPhongChieu) {
					 request.setAttribute("thongbao", "Xóa Phòng chiếu thành công!");
				}
				else {
					 request.setAttribute("thongbao", "Xóa Phòng chiếu thất bại! Vui lòng kiểm tra dữ liệu.");
				}
			}
			else if(putCapNhat != null) {
				phongchieubo bo = new phongchieubo();
				bo.CapNhatPhongChieu(MaPhong, TenPhong, SoLuongGhe);
				request.setAttribute("thongbao", "Cập nhật thành công!");
				
			}
			
			request.setAttribute("dsPhongChieu", pcbo.getPhong());
			RequestDispatcher rd = request.getRequestDispatcher("PhongChieu.jsp");
			rd.forward(request, response);
		} catch (Exception e) {
			// TODO: handle exception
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

package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import LichChieuModal.lichchieu;
import LichChieuModal.lichchieubo;
import LoaiModal.loaibo;

/**
 * Servlet implementation class LichChieuController
 */
@WebServlet("/LichChieuController")
public class LichChieuController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LichChieuController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			//Lấy loại 
			loaibo lbo = new loaibo();
			request.setAttribute("dsloai", lbo.getLoai());
			
			response.setCharacterEncoding("utf-8");
			request.setCharacterEncoding("UTF-8");
			String MaLichChieu = request.getParameter("malichchieu");
			String MaPhim = request.getParameter("maphim");
			String NgayChieu = request.getParameter("ngaychieu");
			String GioChieu = request.getParameter("giochieu");
			String MaPhong = request.getParameter("maphong");
			String putThem = request.getParameter("putThem");
			String putXoa = request.getParameter("putXoa");
			String putSua = request.getParameter("putSua");
	        String putCapNhat = request.getParameter("putCapNhat");


			//
			lichchieubo lcbo = new lichchieubo();
			if(putThem != null) {
			    boolean themThanhCong = lcbo.ThemLichChieu(MaLichChieu, MaPhim, NgayChieu, GioChieu, MaPhong);
			    if (themThanhCong) {
			        request.setAttribute("thongbao", "Thêm lịch chiếu thành công!");
			    } else {
			        request.setAttribute("thongbao", "Thêm lịch chiếu thất bại! Vui lòng kiểm tra dữ liệu.");
			    }
			} 
			else if(putXoa !=null) {
				lcbo.XoaLichChieu(MaLichChieu);
			}
			else if (putCapNhat != null) {
			    

			    // Gọi update
			    lichchieubo bo = new lichchieubo();
			    bo.CapNhatLichChieu(MaLichChieu, MaPhim, NgayChieu, GioChieu, MaPhong);

			    request.setAttribute("thongbao", "Cập nhật thành công!");
			}
			request.setAttribute("dsLichChieu", lcbo.getLichChieu());
			RequestDispatcher rd = request.getRequestDispatcher("LichChieu.jsp");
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

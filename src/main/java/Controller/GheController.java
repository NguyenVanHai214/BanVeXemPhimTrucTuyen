package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import GheModal.ghe;
import GheModal.ghebo;

/**
 * Servlet implementation class GheController
 */
@WebServlet("/GheController")
public class GheController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public GheController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			
			ghebo gbo = new ghebo();
			
			response.setCharacterEncoding("UTF-8");
			request.setCharacterEncoding("UTF-8");
			String MaGhe = request.getParameter("maghe");
			String MaPhong = request.getParameter("maphong");
			String LoaiGhe = request.getParameter("loaighe");
			String TrangThai = request.getParameter("trangthai");
			String putThem = request.getParameter("putThem");
			String putXoa = request.getParameter("putXoa");
			String putCapNhat = request.getParameter("putCapNhat");
			String key = request.getParameter("keyTimkiem");
			
			if(putThem != null) {
				gbo.ThemGhe(MaGhe, MaPhong, LoaiGhe, TrangThai);
				request.setAttribute("thongbao", "Thêm Ghế thành công!");
			}
			else if(putXoa != null) {
				gbo.XoaGhe(MaGhe);
				request.setAttribute("thongbao", "Xóa Ghế thành công!");
			}
			else if(putCapNhat != null) {
				gbo.CapNhatGhe(MaGhe, MaPhong, LoaiGhe, TrangThai);
				request.setAttribute("thongbao", "Cập nhật Ghế thành công!");
			}
			
			ArrayList<ghe> dsGhe = new ArrayList<ghe>();
			if(key != null && !key.trim().isEmpty()) {
				dsGhe = gbo.TimKiemGheTheoMa(key);
			}else
				dsGhe = gbo.getGhe();
			request.setAttribute("dsGhe", dsGhe);
			RequestDispatcher rd = request.getRequestDispatcher("QuanLiGhe.jsp");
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

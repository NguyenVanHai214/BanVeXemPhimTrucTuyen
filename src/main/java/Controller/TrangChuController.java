package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import BannerModal.banner;
import BannerModal.bannerbo;
import KhuyenMaiModal.khuyenmai;
import KhuyenMaiModal.khuyenmaibo;
import LoaiModal.loaibo;
import PhimModal.phim;
import PhimModal.phimbo;

/**	
 * Servlet i	mplementation class TrangChuController
 */
@WebServlet("/TrangChuController")
public class TrangChuController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public TrangChuController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			request.setCharacterEncoding("UTF-8");
			//Lấy phim
			phimbo pbo = new phimbo();
			// Phim đang chiếu
			ArrayList<phim> dsPhimDangChieu = pbo.getPhimDangChieu();
			request.setAttribute("dsPhimDangChieu", dsPhimDangChieu);

			// Phim sắp chiếu
			ArrayList<phim> dsPhimSapChieu = pbo.getPhimSapChieu();
			request.setAttribute("dsPhimSapChieu", dsPhimSapChieu);
			//Khuyến mãi
			khuyenmaibo kmbo = new khuyenmaibo();
			ArrayList<khuyenmai> dsKhuyenMai = kmbo.getKhuyenMai();
			request.setAttribute("dsKhuyenMai", dsKhuyenMai);
			//Banner
			bannerbo bnbo = new bannerbo();
			ArrayList<banner> dsBanner = bnbo.getBanner();
			request.setAttribute("dsBanner", dsBanner);
			//Lấy loại 
			loaibo lbo = new loaibo();
			request.setAttribute("dsloai", lbo.getLoai());
			//Tìm kiếm theo loại
			String ml= request.getParameter("ml");
			//Tìm kiếm theo tên tìm kiếm
			String key = request.getParameter("keyTimkiem");
			
			
			if ((ml != null && !ml.isEmpty()) || (key != null && !key.isEmpty())) {
				ArrayList<phim> ds = new ArrayList<>();
				ds.addAll(pbo.getPhimDangChieu());
				ds.addAll(pbo.getPhimSapChieu());

				ArrayList<phim> dsTimKiem = new ArrayList<>();
				if (ml != null && !ml.isEmpty()) {
					dsTimKiem = pbo.TimLoai(ml);
				} else if (key != null && !key.isEmpty()) {
					dsTimKiem = pbo.TimKiem(key);
				}
				request.setAttribute("dsTimKiem", dsTimKiem);
				request.setAttribute("isTimKiem", true); // cờ để ẩn các phần khác nếu muốn
			}
			RequestDispatcher rd = request.getRequestDispatcher("TrangChu.jsp");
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

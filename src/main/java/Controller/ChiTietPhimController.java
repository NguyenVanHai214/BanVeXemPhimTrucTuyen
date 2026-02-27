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
import BapNuocModal.bapnuoc;
import BapNuocModal.bapnuocbo;
import BapNuocModal.bapnuocdao;
import GheModal.ghebo;
import KhuyenMaiModal.khuyenmai;
import KhuyenMaiModal.khuyenmaibo;
import LichChieuModal.lichchieu;
import LichChieuModal.lichchieubo;
import LoaiModal.loaibo;
import LoaiVeModal.loaive;
import LoaiVeModal.loaivebo;
import PhimModal.phim;
import PhimModal.phimbo;

/**
 * Servlet implementation class ChiTietPhimController
 */
@WebServlet("/ChiTietPhimController")
public class ChiTietPhimController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ChiTietPhimController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			request.setCharacterEncoding("UTF-8");
			// Lấy mã phim
			String maPhim = request.getParameter("maphim");
			String maLichChieu = request.getParameter("malichchieu");

			if (maPhim != null && !maPhim.isEmpty()) {
				phimbo pbo = new phimbo();
				phim p = pbo.getPhimTheoMa(maPhim);
				request.setAttribute("phim", p); // Truyền phim sang JSP
			}
			// Lấy danh sách thể loại 
			loaibo lbo = new loaibo();
			request.setAttribute("dsloai", lbo.getLoai());
			
			 // Lấy danh sách lịch chiếu theo mã phim
            lichchieubo lcbo = new lichchieubo();
            ArrayList<lichchieu> dsLichChieu = lcbo.getLichChieuTheoMaPhim(maPhim);
            request.setAttribute("dsLichChieu", dsLichChieu);

            //Lấy loại vé
            loaivebo lvbo = new loaivebo();
            ArrayList<loaive> dsLoaiVe = lvbo.getLoaiVe(maPhim);
            request.setAttribute("dsLoaiVe", dsLoaiVe);
            
            //Lấy bắp nước
            bapnuocbo bnbo = new bapnuocbo();
            ArrayList<bapnuoc> dsBapNuoc = bnbo.getBapNuoc();
            request.setAttribute("dsBapNuoc", dsBapNuoc);
            
            
            if (maLichChieu != null && !maLichChieu.isEmpty()) {
                lichchieu lc = lcbo.getLichChieuTheoMa(maLichChieu);
                if (lc != null) {
                    ghebo gbo = new ghebo();
                    request.setAttribute("dsGhe", gbo.getGheTheoLichChieu(lc.getMaPhong(), maLichChieu));
                    request.setAttribute("maLichChieu", maLichChieu);
                    request.setAttribute("maPhong", lc.getMaPhong());
                }
            }

            
			RequestDispatcher rd = request.getRequestDispatcher("ChiTietPhim.jsp");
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

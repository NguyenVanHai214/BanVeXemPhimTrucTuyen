package Controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ChiTietHoaDonModal.ChiTietHoaDon;
import ChiTietHoaDonModal.ChiTietHoaDonBo;
import HoaDonModal.HoaDonBo;
import HoaDonModal.HoaDonDao;
import HoaDonModal.hoadon;

/**
 * Servlet implementation class HoaDonController
 */
@WebServlet("/HoaDonController")
public class HoaDonController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public HoaDonController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			request.setCharacterEncoding("UTF-8");
			HoaDonBo hdbo = new HoaDonBo();
			ChiTietHoaDonBo ctBo = new ChiTietHoaDonBo();
			
			String maHD = request.getParameter("mahd");
			String maCTHD = request.getParameter("MaChiTietHoaDon");
			String action = request.getParameter("action");

			if ("putXacnhan".equals(action) && maHD != null) {
				hdbo.xacNhanHoaDon(maHD);
				ctBo.xacNhanChiTiet(maHD);
				response.sendRedirect("HoaDon.jsp");
				return;
			}
			if ("putChiTiet".equals(action) && maHD != null) {
				ArrayList<ChiTietHoaDon> dsCT = ctBo.getChiTietByMaHD(maHD) ;
				request.setAttribute("dsCTHD", dsCT);
				request.setAttribute("maHD", maHD);
				request.setAttribute("view", "detail"); 
			} 
			else if ("putXacNhanChiTiet".equals(action) && maCTHD != null) {
				ctBo.xacNhanMotChiTiet(maCTHD);
				//KIỂM TRA NẾU KHÔNG CÒN CHI TIẾT CHƯA XÁC NHẬN
                if (ctBo.demChiTietChuaXacNhan(maHD) == 0) {
    				hdbo.xacNhanHoaDon(maHD);  
                }
				ArrayList<ChiTietHoaDon> dsCT = ctBo.getChiTietByMaHD(maHD) ;
				request.setAttribute("dsCTHD", dsCT);
				request.setAttribute("maHD", maHD);
				request.setAttribute("view", "detail"); 
			}
			else if ("putXoaChiTiet".equals(action) && maCTHD != null) {
				ctBo.xoaMotChiTiet(maCTHD);
				//KIỂM TRA NẾU KHÔNG CÒN CHI TIẾT CHƯA XÁC NHẬN
                if (ctBo.demChiTietChuaXacNhan(maHD) == 0) {
    				hdbo.xacNhanHoaDon(maHD);  	
                }
				ArrayList<ChiTietHoaDon> dsCT = ctBo.getChiTietByMaHD(maHD) ;
				request.setAttribute("dsCTHD", dsCT);
				request.setAttribute("maHD", maHD);
				request.setAttribute("view", "detail"); 
			} 
			else {
				ArrayList<hoadon> dsHD = hdbo.getHoaDonChuaXacThuc(); 
				request.setAttribute("dsHD", dsHD);
				request.setAttribute("view", "list");
			}

			RequestDispatcher rd = request.getRequestDispatcher("HoaDon.jsp");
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

package Controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import LoaiModal.loaibo;
import LoaiVeModal.loaivebo;

/**
 * Servlet implementation class LoaiVeController
 */
@WebServlet("/LoaiVeController")
public class LoaiVeController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoaiVeController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		try {
			loaivebo lvbo = new loaivebo();
			request.setAttribute("dsloaiVe", lvbo.getVe());
			String MaLoaiVe = request.getParameter("maloaive");
			String MaPhim = request.getParameter("maphim");
			String TenLoaiVe = request.getParameter("tenloaive");
			String GiaStr = request.getParameter("gia");

			String putThem = request.getParameter("putThem");
			String putXoa = request.getParameter("putXoa");
			String putSua = request.getParameter("putSua");
			
			if(putThem != null) {
				int Gia = Integer.parseInt(GiaStr);
				boolean themThanhCong = lvbo.ThemLoaiVe(MaLoaiVe, MaPhim, TenLoaiVe, Gia);
				if (themThanhCong) {
			        request.setAttribute("thongbao", "Thêm loại vé chiếu thành công!");
			    } else {
			        request.setAttribute("thongbao", "Thêm loại vé thất bại! Vui lòng kiểm tra dữ liệu.");
			    }
			}
			if(putSua != null) {
				int Gia = Integer.parseInt(GiaStr);
				boolean suaThanhCong = lvbo.CapNhatLoaiVe(MaLoaiVe, MaPhim, TenLoaiVe, Gia);
				if (suaThanhCong) {
			        request.setAttribute("thongbao", "Cập nhật loại vé thành công!");
				}
			}
			if(putXoa != null) {
				lvbo.XoaLoai(MaLoaiVe);
			}
			request.setAttribute("dsloaiVe", lvbo.getVe());
			RequestDispatcher rd = request.getRequestDispatcher("LoaiVe.jsp");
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

package Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

import GheModal.ghe;
import GheModal.ghebo;
import LichChieuModal.lichchieu;
import LichChieuModal.lichchieubo;
import LoaiVeModal.loaive;
import LoaiVeModal.loaivebo;
import PhimModal.phim;
import PhimModal.phimbo;

/**
 * Servlet implementation class ChatBotController
 */
@WebServlet("/ChatBotController")
public class ChatBotController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ChatBotController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/plain; charset=UTF-8"); // 👈 đổi sang text/plain

        String question = request.getParameter("question");
        String answer = "Xin lỗi, mình chưa hiểu câu hỏi 😥";

        try {
        	if (question != null) {
        	    question = question.toLowerCase().trim();

        	    // Lời chào
        	    if (question.matches(".*(hello|xin chào|hi|chào).*")) {
        	        answer = "Chào bạn 👋. Bạn cần xem giá vé, lịch chiếu hay đặt vé nhỉ?";
        	    }

        	    // Giá vé
        	    else if (question.matches(".*(giá|bao nhiêu|nhiêu tiền|vé).*")) {
        	        loaivebo lvbo = new loaivebo();
        	        ArrayList<loaive> ds = lvbo.getVe();
        	        StringBuilder sb = new StringBuilder("🎫 Bảng giá vé hiện tại đây nè:\n");
        	        for (loaive v : ds) {
        	            sb.append("• ").append(v.getTenLoaiVe())
        	              .append(" — ").append(v.getGia()).append(" VND\n");
        	        }
        	        sb.append("\nBạn muốn đặt loại vé nào không? 😊");
        	        answer = sb.toString();
        	    }

        	    // Lịch chiếu
        	    else if (question.matches(".*(lịch|suất chiếu|ngày chiếu|giờ chiếu).*")) {
        	        lichchieubo lcbo = new lichchieubo();
        	        phimbo pbo = new phimbo();
        	        ArrayList<lichchieu> ds = lcbo.getLichChieu();
        	        StringBuilder sb = new StringBuilder("📅 Đây là các suất đang chiếu nè:\n\n");
        	        for (lichchieu lc : ds) {
        	            phim p = pbo.getPhimTheoMa(lc.getMaPhim());
        	            sb.append("🎬 ").append(p.getTenPhim())
        	              .append("\n   Ngày: ").append(lc.getNgayChieu())
        	              .append("\n   Giờ: ").append(lc.getGioChieu())
        	              .append("\n   Phòng: ").append(lc.getMaPhong()).append("\n\n");
        	        }
        	        sb.append("Bạn muốn xem phim nào để mình lọc riêng cho dễ xem hông? 😊");
        	        answer = sb.toString();
        	    }

        	    // Ghế trống
        	    else if (question.matches(".*(ghế|còn chỗ|ghế trống).*")) {
        	        ghebo gbo = new ghebo();
        	        // TODO: Lấy Mã lịch chiếu động, tạm fix
        	        ArrayList<ghe> ds = gbo.getGheTheoLichChieu("P01", "LC01");
        	        StringBuilder sb = new StringBuilder("🪑 Ghế đang TRỐNG:\n");
        	        for (ghe g : ds) {
        	            if ("0".equals(g.getTrangThai())) sb.append(g.getMaGhe()).append("  ");
        	        }
        	        sb.append("\n\nBạn muốn mình giữ ghế giúp không? 😄");
        	        answer = sb.toString();
        	    }

        	    // Câu hỏi chung
        	    else if (question.matches(".*(mua|đặt|giữ vé).*")) {
        	        answer = "Bạn có thể đặt vé trực tiếp trên web hoặc mình hướng dẫn từng bước cũng được 😄.\n" +
        	                 "Bạn muốn đặt phim nào nhỉ?";
        	    }

        	    // Nếu không match gì
        	    else {
        	        answer = "Mình chưa hiểu câu hỏi của bạn lắm 😥.\nBạn có thể hỏi như:\n• Giá vé\n• Lịch chiếu hôm nay\n• Ghế trống\n• Cách đặt vé";
        	    }
        	}
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Gửi phản hồi dạng text
        PrintWriter out = response.getWriter();
        out.print(answer);
        out.flush();
        out.close();
    }


	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}

package Controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

import BapNuocModal.bapnuoc;
import LoaiVeModal.loaive;

/**
 * Servlet implementation class UpdateGioHangController
 */
@WebServlet("/UpdateGioHangController")
public class UpdateGioHangController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public UpdateGioHangController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        // Đọc JSON từ request body
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = request.getReader()) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        }

        Gson gson = new Gson();
        JsonObject json = gson.fromJson(sb.toString(), JsonObject.class);

        String type = json.get("type").getAsString(); // "ve" hoặc "bapnuoc"
        String id = json.get("id").getAsString();
        String name = json.get("name").getAsString();
        int soLuong = json.get("soLuong").getAsInt();
        int donGia = json.get("donGia").getAsInt();

        HttpSession session = request.getSession();

        // ================= VÉ =================
        if ("ve".equals(type)) {
            Map<String, loaive> gioVe = (Map<String, loaive>) session.getAttribute("gioVe");
            if (gioVe == null) gioVe = new HashMap<>();

            loaive ve = gioVe.get(id);
            if (ve == null) ve = new loaive(id, "MP01", name, donGia);

            ve.setGia(donGia);
            ve.setSoLuong(soLuong);

            gioVe.put(id, ve);
            session.setAttribute("gioVe", gioVe);
        }

        // ================= BẮP NƯỚC =================
        if ("bapnuoc".equals(type)) {
            Map<String, bapnuoc> gioBapNuoc = (Map<String, bapnuoc>) session.getAttribute("gioBapNuoc");
            if (gioBapNuoc == null) gioBapNuoc = new HashMap<>();

            bapnuoc bn = gioBapNuoc.get(id);
            if (bn == null) {
                bn = new bapnuoc();
                bn.setMaCombo(id);
                bn.setTenCombo(name);
            }

            bn.setGia(donGia);
            bn.setSoLuong(soLuong);

            gioBapNuoc.put(id, bn);
            session.setAttribute("gioBapNuoc", gioBapNuoc);
        }

        // ================= TÍNH TỔNG =================
        int tongTien = 0;

        Map<String, loaive> gioVe = (Map<String, loaive>) session.getAttribute("gioVe");
        if (gioVe != null) {
            for (loaive v : gioVe.values()) tongTien += v.getThanhTien();
        }

        Map<String, bapnuoc> gioBapNuoc = (Map<String, bapnuoc>) session.getAttribute("gioBapNuoc");
        if (gioBapNuoc != null) {
            for (bapnuoc b : gioBapNuoc.values()) tongTien += b.getThanhTien();
        }

        // Trả JSON về cho frontend
        JsonObject resJson = new JsonObject();
        resJson.addProperty("tongTien", tongTien);

        PrintWriter out = response.getWriter();
        out.print(resJson.toString());
        out.flush();
	}

}

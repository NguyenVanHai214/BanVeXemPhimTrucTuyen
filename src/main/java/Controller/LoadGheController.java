package Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.google.gson.Gson;

import GheModal.ghe;
import GheModal.ghebo;
import LichChieuModal.lichchieu;
import LichChieuModal.lichchieubo;

@WebServlet("/LoadGheController")
public class LoadGheController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json; charset=UTF-8");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        try {
            String maLichChieu = request.getParameter("malichchieu");
            if (maLichChieu == null || maLichChieu.trim().isEmpty()) {
                out.write("[]");
                return;
            }

            lichchieubo lcbo = new lichchieubo();
            lichchieu lc = lcbo.getLichChieuTheoMa(maLichChieu);
            if (lc == null) {
                out.write("[]");
                return;
            }

            ghebo gbo = new ghebo();
            ArrayList<ghe> dsGhe = gbo.getGheTheoLichChieu(lc.getMaPhong(), maLichChieu);
            
            // Chuyển sang danh sách Map để Gson xuất ra JSON có keys rõ ràng
            ArrayList<Map<String, String>> outList = new ArrayList<>();
            for (ghe g : dsGhe) {
                Map<String, String> m = new HashMap<>();
                m.put("maGhe", g.getMaGhe());
                m.put("loaiGhe", g.getLoaiGhe());
                m.put("trangThai", g.getTrangThai());
                outList.add(m);
            }

            String json = new Gson().toJson(outList);
            out.write(json);
        } catch (Exception e) {
            e.printStackTrace(); // kiểm tra server logs
            out.write("[]");
        } finally {
            out.flush();
            out.close();
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}

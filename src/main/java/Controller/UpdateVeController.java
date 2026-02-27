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

import LoaiVeModal.loaive;

@WebServlet("/UpdateVeController")
public class UpdateVeController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public UpdateVeController() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        // Đọc JSON gửi từ client
        StringBuilder sb = new StringBuilder();
        String line;
        try (BufferedReader reader = request.getReader()) {
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        }

        Gson gson = new Gson();
        JsonObject json = gson.fromJson(sb.toString(), JsonObject.class);

        String maLoaiVe = json.get("maLoaiVe").getAsString();
        String tenLoaiVe = json.get("tenLoaiVe").getAsString();
        int soLuong = json.get("soLuong").getAsInt();
        int donGia = json.get("donGia").getAsInt();

        // Lấy giỏ vé từ session
        HttpSession session = request.getSession();
        Map<String, loaive> gioVe = (Map<String, loaive>) session.getAttribute("gioVe");
        if (gioVe == null) {
            gioVe = new HashMap<>();
        }

        // Cập nhật vé
        loaive ve = gioVe.get(maLoaiVe);
        if (ve == null) {
            ve = new loaive(maLoaiVe, "", tenLoaiVe, donGia);
        }
        ve.setSoLuong(soLuong);

        gioVe.put(maLoaiVe, ve);
        session.setAttribute("gioVe", gioVe);

        // Tính tổng tiền
        int tongTien = 0;
        for (loaive v : gioVe.values()) {
            tongTien += v.getThanhTien();
        }

        // Trả JSON về client
        JsonObject resJson = new JsonObject();
        resJson.addProperty("tongTien", tongTien);

        PrintWriter out = response.getWriter();
        out.print(resJson.toString());
        out.flush();
    }
}

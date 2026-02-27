package Controller;

import java.io.IOException;
import java.util.Map; // <--- Nhớ import Map

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import LoaiModal.loaibo;
import ThongKeModal.ThongKeBo;

@WebServlet("/TrangChuAdminController")
public class TrangChuAdminController extends HttpServlet {
    private static final long serialVersionUID = 1L;
       
    public TrangChuAdminController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            request.setCharacterEncoding("UTF-8");
           
            loaibo lbo = new loaibo();
            request.setAttribute("dsloai", lbo.getLoai());
            
            ThongKeBo tkBo = new ThongKeBo();
            
            // A. Biểu đồ NGÀY (Line Chart)
            Map<Integer, Double> dataNgay = tkBo.getDoanhThuTheoNgay();
            StringBuilder labelsNgay = new StringBuilder("[");
            StringBuilder valuesNgay = new StringBuilder("[");
            
            for (Map.Entry<Integer, Double> entry : dataNgay.entrySet()) {
                labelsNgay.append(entry.getKey()).append(","); // Ngày 1, 2, 3...
                valuesNgay.append(entry.getValue()).append(","); // Tiền tương ứng
            }
            // Xóa dấu phẩy thừa ở cuối
            if (labelsNgay.length() > 1) labelsNgay.setLength(labelsNgay.length() - 1);
            if (valuesNgay.length() > 1) valuesNgay.setLength(valuesNgay.length() - 1);
            labelsNgay.append("]");
            valuesNgay.append("]");

            // B. Biểu đồ THÁNG (Bar Chart) - Làm kỹ hơn: Đảm bảo đủ 12 tháng
            Map<Integer, Double> dataThang = tkBo.getDoanhThuTheoThang();
            StringBuilder labelsThang = new StringBuilder("[");
            StringBuilder valuesThang = new StringBuilder("[");
            
            for (int i = 1; i <= 12; i++) {
                labelsThang.append("\"Tháng ").append(i).append("\",");
                if (dataThang.containsKey(i)) {
                    valuesThang.append(dataThang.get(i)).append(",");
                } else {
                    valuesThang.append("0,"); // Nếu tháng đó không có tiền thì điền 0
                }
            }
            if (labelsThang.length() > 1) labelsThang.setLength(labelsThang.length() - 1);
            if (valuesThang.length() > 1) valuesThang.setLength(valuesThang.length() - 1);
            labelsThang.append("]");
            valuesThang.append("]");

            // C. Gửi chuỗi JSON sang JSP
            request.setAttribute("chartLabelNgay", labelsNgay.toString());
            request.setAttribute("chartDataNgay", valuesNgay.toString());
            request.setAttribute("chartLabelThang", labelsThang.toString());
            request.setAttribute("chartDataThang", valuesThang.toString());
            
            // ==================================================================

            RequestDispatcher rd = request.getRequestDispatcher("TrangChuAdmin.jsp");
            rd.forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
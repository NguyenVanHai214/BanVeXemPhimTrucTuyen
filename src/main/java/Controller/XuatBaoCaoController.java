package Controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import ThongKeModal.ThongKeBo;

@WebServlet("/XuatBaoCaoController")
public class XuatBaoCaoController extends HttpServlet {
    private static final long serialVersionUID = 1L;
       
    public XuatBaoCaoController() {
        super();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 1. Thay đổi ContentType thành Excel (thay vì CSV)
        response.setContentType("application/vnd.ms-excel");
        response.setCharacterEncoding("UTF-8");
        // Lưu ý: Đổi đuôi file thành .xls
        response.setHeader("Content-Disposition", "attachment; filename=BaoCaoDoanhThu.xls");

        try (PrintWriter out = response.getWriter()) {
            
            // 2. Bắt đầu viết HTML
            out.println("<html>");
            out.println("<head>");
            out.println("<meta charset='UTF-8'>"); // Để hiển thị tiếng Việt không lỗi
            out.println("<style>");
            out.println("  body { font-family: Arial, sans-serif; }");
            out.println("  .table-title { font-size: 16px; font-weight: bold; color: blue; margin-bottom: 10px; }");
            // CSS QUAN TRỌNG ĐỂ KẺ KHUNG
            out.println("  table { border-collapse: collapse; width: 100%; margin-bottom: 20px; }");
            out.println("  th, td { border: 1px solid black; padding: 8px; text-align: left; }");
            out.println("  th { background-color: #f2f2f2; font-weight: bold; }"); // Tô màu nền cho tiêu đề cột
            out.println("  .total-row { font-weight: bold; background-color: #ffffcc; }"); // Màu vàng nhạt cho dòng tổng
            out.println("</style>");
            out.println("</head>");
            out.println("<body>");

            // --- Lấy dữ liệu ---
            ThongKeBo tkBo = new ThongKeBo();
            Map<Integer, Double> mapNgay = tkBo.getDoanhThuTheoNgay();

            // --- BẢNG 1: DOANH THU THEO NGÀY ---
            out.println("<div class='table-title'>BÁO CÁO DOANH THU THEO NGÀY</div>");
            out.println("<table>");
            out.println("  <thead>");
            out.println("    <tr>");
            out.println("      <th>STT</th>");
            out.println("      <th>Ngày</th>");
            out.println("      <th>Doanh Thu (VNĐ)</th>");
            out.println("    </tr>");
            out.println("  </thead>");
            out.println("  <tbody>");

            int stt = 1;
            long tongTien = 0;

            for (Map.Entry<Integer, Double> entry : mapNgay.entrySet()) {
                String tienFormatted = String.format("%,.0f", entry.getValue()); // Tự động thêm dấu phẩy (1,000,000)
                out.println("    <tr>");
                out.println("      <td>" + stt++ + "</td>");
                out.println("      <td>Ngày " + entry.getKey() + "</td>");
                out.println("      <td>" + tienFormatted + "</td>");
                out.println("    </tr>");
                tongTien += entry.getValue();
            }

            // Dòng tổng cộng
            String tongFormatted = String.format("%,.0f", (double)tongTien);
            out.println("    <tr class='total-row'>");
            out.println("      <td colspan='2' style='text-align:center;'>TỔNG CỘNG</td>"); // Gộp 2 ô đầu
            out.println("      <td>" + tongFormatted + "</td>");
            out.println("    </tr>");
            
            out.println("  </tbody>");
            out.println("</table>");

            out.println("<br>"); // Xuống dòng tạo khoảng cách

            // --- BẢNG 2: DOANH THU THEO THÁNG ---
            out.println("<div class='table-title'>BÁO CÁO DOANH THU THEO THÁNG</div>");
            out.println("<table>");
            out.println("  <thead>");
            out.println("    <tr>");
            out.println("      <th>Tháng</th>");
            out.println("      <th>Doanh Thu (VNĐ)</th>");
            out.println("    </tr>");
            out.println("  </thead>");
            out.println("  <tbody>");
            
            Map<Integer, Double> mapThang = tkBo.getDoanhThuTheoThang();
            for (Map.Entry<Integer, Double> entry : mapThang.entrySet()) {
                 String tienFormatted = String.format("%,.0f", entry.getValue());
                 out.println("    <tr>");
                 out.println("      <td>Tháng " + entry.getKey() + "</td>");
                 out.println("      <td>" + tienFormatted + "</td>");
                 out.println("    </tr>");
            }
            out.println("  </tbody>");
            out.println("</table>");

            // Kết thúc HTML
            out.println("</body>");
            out.println("</html>");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
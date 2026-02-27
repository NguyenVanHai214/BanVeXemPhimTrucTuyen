package ThongKeModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedHashMap;
import java.util.Map;

import ketnoiModal.KetNoi;

public class ThongKeDao {
	
    
 // 1. Hàm lấy doanh thu từng ngày trong tháng hiện tại
    public Map<Integer, Double> getDoanhThuTheoNgayTrongThang() {
        // Key là Integer (Ngày), Value là Double (Số tiền)
        Map<Integer, Double> map = new LinkedHashMap<>();
        try {
            KetNoi kn = new KetNoi();
            kn.ketNoi();
            String sql = "SELECT * FROM V_DoanhThuNgay ORDER BY Ngay ASC;";
            
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            ResultSet rs = cmd.executeQuery();
            
            while (rs.next()) {
                // Đẩy dữ liệu vào Map: Ngày 1 -> 5tr, Ngày 2 -> 3tr...
                map.put(rs.getInt("Ngay"), rs.getDouble("Tong"));
            }
            
            rs.close();
            kn.cn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }

    // 2. Hàm lấy doanh thu từng tháng trong năm (để vẽ biểu đồ cột)
    public Map<Integer, Double> getDoanhThuTheoThangTrongNam() {
        Map<Integer, Double> map = new LinkedHashMap<>();
        try {
            KetNoi kn = new KetNoi();
            kn.ketNoi();
            String sql = "SELECT * FROM V_DoanhThuThang ORDER BY Thang ASC";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            ResultSet rs = cmd.executeQuery();
            while (rs.next()) {
                map.put(rs.getInt("Thang"), rs.getDouble("Tong"));
            }
            rs.close();
            kn.cn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }
}
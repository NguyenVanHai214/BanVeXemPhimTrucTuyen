package ThongKeModal;

import java.util.Map;


public class ThongKeBo {
    ThongKeDao dao = new ThongKeDao();

    public Map<Integer, Double> getDoanhThuTheoNgay() {
        return dao.getDoanhThuTheoNgayTrongThang();
    }

    public Map<Integer, Double> getDoanhThuTheoThang() {
        return dao.getDoanhThuTheoThangTrongNam();
    }
}
package VeModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import ketnoiModal.KetNoi;
import java.sql.Statement;

public class VeDao {

	public long themVe(String maLichChieu, String maGhe, int maTK, String maPhong) throws Exception {
        long idVe = 0;
        KetNoi kn = new KetNoi();
        kn.ketNoi();

        // Giả sử bảng Ve có cột tự tăng MaVe
        String sql = "INSERT INTO Ve(MaLichChieu, MaGhe, MaTK, NgayDat, MaPhong) VALUES (?, ?, ?, GETDATE(), ?)";

        PreparedStatement cmd = kn.cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        cmd.setString(1, maLichChieu);
        cmd.setString(2, maGhe);
        cmd.setInt(3, maTK);
        cmd.setString(4, maPhong);

        int kq = cmd.executeUpdate();
        
        if (kq > 0) {
            ResultSet rs = cmd.getGeneratedKeys();
            if (rs.next()) {
                idVe = rs.getLong(1);
            }
        }
        kn.cn.close();
        return idVe;
    }
}

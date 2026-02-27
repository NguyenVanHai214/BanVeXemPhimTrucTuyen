package ChiTietHoaDonModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types; // <--- NHỚ IMPORT CÁI NÀY
import java.util.ArrayList;

import ketnoiModal.KetNoi;

public class ChiTietHoaDonDao {
    public boolean themChiTiet(long maHoaDon, Long maVe, String tenCombo, int soLuong, double giaTien) throws Exception {
        KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "INSERT INTO ChiTietHoaDon(MaHoaDon, MaVe, TenCombo, GiaTien, SoLuong, TrangThai) VALUES (?, ?, ?, ?, ?, N'Chưa Thanh Toán')";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setLong(1, maHoaDon);
        if (maVe != null) {
            cmd.setLong(2, maVe);
        } 
        else {
            cmd.setNull(2, Types.BIGINT); 
        }
        if (tenCombo != null && !tenCombo.isEmpty()) {
            cmd.setString(3, tenCombo);
        } else {
            cmd.setNull(3, Types.NVARCHAR);
        }
        cmd.setDouble(4, giaTien);
        cmd.setInt(5, soLuong);
        int kq = cmd.executeUpdate();
        kn.cn.close();
        return kq > 0;
    }
    public ArrayList<ChiTietHoaDon> getChiTietByMaHD(String maHD) {
        ArrayList<ChiTietHoaDon> ds = new ArrayList<>();
        String sql = "SELECT * FROM V_ChiTiet WHERE MaHoaDon = ?";
        try {
            KetNoi kn = new KetNoi();
            kn.ketNoi();
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setString(1, maHD);
            ResultSet rs = cmd.executeQuery();
            while (rs.next()) {
                long maCT = rs.getLong("MaCTHD");
                String tenKH = rs.getString("HoTen");
                String dichVu = rs.getString("TenDichVu");
                String ngay = rs.getString("NgayLap");
                int sl = rs.getInt("SoLuong");
                double gia = rs.getDouble("GiaTien");
                double thanhTien = rs.getDouble("ThanhTien");

                ds.add(new ChiTietHoaDon(maCT, tenKH, dichVu, ngay, sl, gia, thanhTien));
            }
            rs.close();
            kn.cn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ds;
    }
    public int xacNhanChiTiet(String maHoaDon) throws Exception {
	    KetNoi kn = new KetNoi();
	    kn.ketNoi();
	    String sql = "UPDATE ChiTietHoaDon SET TrangThai = N'Đã thanh toán' WHERE MaHoaDon = ?";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);
	    cmd.setString(1, maHoaDon);
	    int kq = cmd.executeUpdate();
	    cmd.close();
	    kn.cn.close();
	    return kq;
	}
    public int xacNhanMotChiTiet(String maCTHD) throws Exception {
	    KetNoi kn = new KetNoi();
	    kn.ketNoi();
	    String sql = "UPDATE ChiTietHoaDon SET TrangThai = N'Đã thanh toán' WHERE MaCTHD = ?";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);
	    cmd.setString(1, maCTHD); 
	    int kq = cmd.executeUpdate();
	    cmd.close();
	    kn.cn.close();
	    return kq;
	}
    public int demChiTietChuaXacNhan(String maHD) throws Exception {
	    KetNoi kn = new KetNoi();
	    kn.ketNoi();
	    String sql = "SELECT COUNT(*) AS dem FROM ChiTietHoaDon WHERE MaHoaDon = ? And TrangThai = N'Chưa Thanh Toán'";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);
	    cmd.setString(1, maHD);
	    ResultSet rs = cmd.executeQuery();
	    int count = 0;
	    if (rs.next()) {
	        count = rs.getInt("dem");
	    }
	    rs.close();
	    cmd.close();
	    kn.cn.close();	
	    return count;
	}
    public int xoaMotChiTiet(String maCTHD) throws Exception {
	    KetNoi kn = new KetNoi();
	    kn.ketNoi();
	    String sql = "DELETE FROM ChiTietHoaDon WHERE MaCTHD = ?";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);
	    long MaCTHD = Long.parseLong(maCTHD.trim());
	    cmd.setLong(1, MaCTHD);
	    int kq = cmd.executeUpdate();
	    cmd.close();
	    kn.cn.close();
	    return kq;
	}
}
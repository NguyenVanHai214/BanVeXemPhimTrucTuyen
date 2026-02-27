package LichChieuModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import ketnoiModal.KetNoi;

public class lichchieudao {
	public ArrayList<lichchieu> getLichChieu() throws Exception{
		ArrayList<lichchieu> ds = new ArrayList<lichchieu>();
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "select * from LichChieu";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			String MaLichChieu = rs.getString("MaLichChieu");
			String MaPhim = rs.getString("MaPhim");
			String NgayChieu = rs.getString("NgayChieu");
			String GioChieu = rs.getString("GioChieu");
			String MaPhong = rs.getString("MaPhong");
			ds.add(new lichchieu(MaLichChieu, MaPhim, NgayChieu, GioChieu, MaPhong));
		}
		rs.close();
		kn.cn.close();
		return ds;
	}
    public ArrayList<lichchieu> getLichChieuTheoMaPhim(String maPhim) throws Exception {
        ArrayList<lichchieu> ds = new ArrayList<>();
        KetNoi kn = new KetNoi();
        kn.ketNoi();

        String sql = "SELECT * FROM LichChieu WHERE MaPhim = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, maPhim);
        ResultSet rs = cmd.executeQuery();

        while (rs.next()) {
            String maLichChieu = rs.getString("MaLichChieu");
            String maPhimResult = rs.getString("MaPhim");
            String ngayChieu = rs.getString("NgayChieu");
            String gioChieu = rs.getString("GioChieu");
            String MaPhong = rs.getString("MaPhong");

            ds.add(new lichchieu(maLichChieu, maPhimResult, ngayChieu, gioChieu, MaPhong));
        }

        rs.close();
        kn.cn.close();
        return ds;
    }
    //Thêm lịch chiếu
    public boolean ThemLichChieu(String MaLichChieu, String MaPhim, String NgayChieu, String GioChieu, String MaPhong) throws Exception {
        KetNoi kn = new KetNoi();
        try {
            kn.ketNoi();
            String sql = "insert into LichChieu values (?, ?, ?, ?, ?)";
            PreparedStatement cmd= kn.cn.prepareStatement(sql);
            cmd.setString(1, MaLichChieu);
            cmd.setString(2, MaPhim);
            cmd.setString(3, NgayChieu);
            cmd.setString(4, GioChieu);
            cmd.setString(5, MaPhong);

            int rows = cmd.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            return false;
        } finally {
            if (kn.cn != null) kn.cn.close();
        }
    }
    //Xóa lịch chiếu
    public void XoaLichChieu(String MaLichChieu) throws Exception{
    	KetNoi kn = new KetNoi();
    	kn.ketNoi();
    	String sql = "delete from LichChieu where MaLichChieu = ?";
    	PreparedStatement cmd= kn.cn.prepareStatement(sql);
    	cmd.setString(1, MaLichChieu);
    	cmd.executeUpdate();
    	kn.cn.close();
    }
    
    //Cập nhật lịch chiếu
    public boolean CapNhatLichChieu(String MaLichChieu, String MaPhim, String NgayChieu, String GioChieu, String MaPhong) throws Exception {
        KetNoi kn = new KetNoi();
        try {
            kn.ketNoi();
            String sql = "UPDATE LichChieu SET MaPhim = ?, NgayChieu = ?, GioChieu = ?, MaPhong = ? WHERE MaLichChieu = ?";
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setString(1, MaPhim);
            cmd.setString(2, NgayChieu);
            cmd.setString(3, GioChieu);
            cmd.setString(4, MaPhong);
            cmd.setString(5, MaLichChieu);
            int rows = cmd.executeUpdate();
            return rows > 0;
        } finally {
            if (kn.cn != null) kn.cn.close();
        }
    }
    public lichchieu getLichChieuTheoMa(String maLichChieu) throws Exception {
        KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "SELECT * FROM LichChieu WHERE MaLichChieu = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, maLichChieu);
        ResultSet rs = cmd.executeQuery();
        lichchieu lc = null;
        if (rs.next()) {
            String maPhim = rs.getString("MaPhim");
            String ngayChieu = rs.getString("NgayChieu");
            String gioChieu = rs.getString("GioChieu");
            String maPhong = rs.getString("MaPhong");
            lc = new lichchieu(maLichChieu, maPhim, ngayChieu, gioChieu, maPhong);
        }
        rs.close();
        kn.cn.close();
        return lc;
    }



}

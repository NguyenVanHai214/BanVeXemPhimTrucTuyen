package LoaiVeModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import ketnoiModal.KetNoi;

public class loaivedao {
	public ArrayList<loaive> getLoaiVe(String MaPhim) throws Exception{
		ArrayList<loaive> ds = new ArrayList<loaive>();
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "SELECT * FROM LoaiVe WHERE MaPhim = ?";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		cmd.setString(1, MaPhim);
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			String MaLoaiVe = rs.getString("MaLoaiVe");
			String TenLoaiVe = rs.getString("TenLoaiVe");
			int Gia = rs.getInt("Gia");
			loaive lv = new loaive(MaLoaiVe, MaPhim, TenLoaiVe, Gia);
            ds.add(lv);
		}
		rs.close();
        kn.cn.close();
        return ds;
	}
	//Lấy tả cả vé
	public ArrayList<loaive> getVe() throws Exception{
		ArrayList<loaive> ds = new ArrayList<loaive>();
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "select * from LoaiVe";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			String MaLoaiVe = rs.getString("MaLoaiVe");
			String MaPhim = rs.getString("MaPhim");
			String TenLoaiVe = rs.getString("TenLoaiVe");
			int Gia = rs.getInt("Gia");
			ds.add(new loaive(MaLoaiVe, MaPhim, TenLoaiVe, Gia));
		}
		rs.close();
		kn.cn.close();
		return ds;
	}
	//Thêm
	public boolean ThemLoaiVe(String MaLoaiVe, String MaPhim, String TenLoaiVe, int Gia) throws Exception {
        KetNoi kn = new KetNoi();
        kn.ketNoi();

        String sql = "INSERT INTO LoaiVe(MaLoaiVe, MaPhim, TenLoaiVe, Gia) VALUES(?, ?, ?, ?)";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, MaLoaiVe);
        cmd.setString(2, MaPhim);
        cmd.setString(3, TenLoaiVe);
        cmd.setInt(4, Gia);

        int n = cmd.executeUpdate(); 
        cmd.close();
        kn.cn.close();

        return n > 0; 
    }
	public void XoaLoai(String MaLoaiVe) throws Exception{
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		
		String sql = "Delete from LoaiVe where MaLoaiVe = ?";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		cmd.setString(1, MaLoaiVe);
		cmd.executeUpdate();
		kn.cn.close();
	}
	// Cập nhật 
	public boolean CapNhatLoaiVe(String MaLoaiVe, String MaPhim, String TenLoaiVe, int Gia) throws Exception {
	    KetNoi kn = new KetNoi();
	    kn.ketNoi();

	    String sql = "UPDATE LoaiVe SET MaPhim = ?, TenLoaiVe = ?, Gia = ? WHERE MaLoaiVe = ?";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);
	    cmd.setString(1, MaPhim);
	    cmd.setString(2, TenLoaiVe);
	    cmd.setInt(3, Gia);
	    cmd.setString(4, MaLoaiVe);

	    int n = cmd.executeUpdate();
	    cmd.close();
	    kn.cn.close();

	    return n > 0;
	}

}

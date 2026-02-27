package GheModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import TaiKhoanModal.taikhoan;
import ketnoiModal.KetNoi;

public class ghedao {
	public ArrayList<ghe> getGheTheoLichChieu(String maPhong, String maLichChieu) throws Exception {
	    ArrayList<ghe> ds = new ArrayList<>();
	    KetNoi kn = new KetNoi();
	    kn.ketNoi();

	    String sql = "SELECT g.MaGhe, g.MaPhong, g.LoaiGhe, " +
	                 "CASE WHEN v.MaVe IS NULL THEN '0' ELSE '1' END AS TrangThai " +
	                 "FROM Ghe g " +
	                 "LEFT JOIN Ve v ON g.MaGhe = v.MaGhe AND v.MaLichChieu = ? " +
	                 "WHERE g.MaPhong = ?";

	    PreparedStatement cmd = kn.cn.prepareStatement(sql);
	    cmd.setString(1, maLichChieu);
	    cmd.setString(2, maPhong);

	    ResultSet rs = cmd.executeQuery();
	    while (rs.next()) {
	        ds.add(new ghe(
	            rs.getString("MaGhe"),
	            rs.getString("MaPhong"),
	            rs.getString("LoaiGhe"),
	            rs.getString("TrangThai")   // "0" = trống , "1" = đã đặt
	        ));
	    }
	    rs.close();
	    kn.cn.close();
	    return ds;
	}

    //lấy danh sách ghế
    public ArrayList<ghe> getGhe() throws Exception{
    	ArrayList<ghe> ds = new ArrayList<ghe>();
    	KetNoi kn = new KetNoi();
    	kn.ketNoi();
    	String sql = "select * from Ghe";
    	PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			String MaGhe = rs.getString("MaGhe");
			String MaPhong = rs.getString("MaPhong");
			String LoaiGhe = rs.getString("LoaiGhe");
			String TrangThai = rs.getString("TrangThai");
			ds.add(new ghe(MaGhe, MaPhong, LoaiGhe, TrangThai));
		}
		rs.close();
		kn.cn.close();
		return ds;
    }
    //Thêm
    public boolean ThemGhe(String MaGhe, String MaPhong, String LoaiGhe, String TrangThai) throws Exception{
    	try {
			KetNoi kn = new KetNoi();
			kn.ketNoi();
			String sql = "insert into Ghe values (?,?,?,?)";
			PreparedStatement cmd= kn.cn.prepareStatement(sql);
            cmd.setString(1, MaGhe);
            cmd.setString(2, MaPhong);
            cmd.setString(3, LoaiGhe);
            cmd.setString(4, TrangThai);
            
            int rows = cmd.executeUpdate();
            return rows > 0;
		} catch (Exception e) {
			return false;
		}
    }
    public int XoaGhe(String MaGhe) throws Exception{
    	KetNoi kn = new KetNoi();
    	kn.ketNoi();
    	String sql = "delete from Ghe where MaGhe = ?";
    	PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, MaGhe);
        int kq = cmd.executeUpdate();
        kn.cn.close();
        return kq; 
    }
    public int CapNhatGhe(String MaGhe, String MaPhong, String LoaiGhe, String TrangThai) throws Exception{
    	KetNoi kn = new KetNoi();
    	kn.ketNoi();
    	String sql = "Update Ghe set MaPhong = ?, LoaiGhe = ?,TrangThai = ? where MaGhe = ?";
    	PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, MaPhong);
        cmd.setString(2, LoaiGhe);
        cmd.setString(3, TrangThai);
        cmd.setString(4, MaGhe);
        int kq = cmd.executeUpdate();
        cmd.close();
        kn.cn.close();
        return kq; 
    }
    public ghe TimKiemGhe(String MaPhong) throws Exception{
    	KetNoi kn = new KetNoi();
    	kn.ketNoi();
    	String sql = "select * from Ghe where MaPhong = ?";
    	PreparedStatement cmd= kn.cn.prepareStatement(sql);
		cmd.setString(1, MaPhong);
		ResultSet rs= cmd.executeQuery();
		ghe g = null;
		if(rs.next()) {
			String MaGhe = rs.getString("MaGhe");
			String LoaiGhe = rs.getString("LoaiGhe");
			String TrangThai = rs.getString("TrangThai");
			g = new ghe(MaGhe, MaPhong, LoaiGhe, TrangThai);
			
		}
		rs.close();
	    kn.cn.close();
	    return g;
    }
    public ArrayList<ghe> TimKiemGheTheoMa(String key) throws Exception{
    	ArrayList<ghe> ds;
    	ds = getGhe();
    	ArrayList<ghe> tam = new ArrayList<ghe>();
    	for(ghe g : ds)
    		if(g.getMaPhong().toLowerCase().trim().contains(key.toLowerCase().trim()) 
    	        || g.getMaGhe().toLowerCase().trim().contains(key.toLowerCase().trim()))
    		{
    			tam.add(g);
    		}
    	return tam;
    			
    }
    public boolean capNhatTrangThai(String maGhe, String trangThai) throws Exception {
        KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "UPDATE Ghe SET TrangThai = ? WHERE MaGhe = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, trangThai);
        cmd.setString(2, maGhe);
        int kq = cmd.executeUpdate();
        kn.cn.close();
        return kq > 0;
    }
    
}

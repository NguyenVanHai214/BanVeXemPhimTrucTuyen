package PhongChieuModel;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import ketnoiModal.KetNoi;

public class phongchieudao {
	public ArrayList<phongchieu> getPhong() throws Exception{
		ArrayList<phongchieu> ds = new ArrayList<phongchieu>();
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "select * from PhongChieu";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			String MaPhong = rs.getString("MaPhong");
			String TenPhong = rs.getString("TenPhong");
			int SoLuongGhe = rs.getInt("SoLuongGhe");
			ds.add(new phongchieu(MaPhong, TenPhong, SoLuongGhe));
		}
		rs.close();
		kn.cn.close();
		return ds;
	}
	//Thêm
	public boolean ThemPhongChieu(String MaPhong, String TenPhong, int SoLuongGhe) {
		try {
			KetNoi kn = new KetNoi();
			kn.ketNoi();
			String sql = "insert into PhongChieu values(?,?,?)";
			PreparedStatement cmd= kn.cn.prepareStatement(sql);
            cmd.setString(1, MaPhong);
            cmd.setString(2, TenPhong);
            cmd.setInt(3, SoLuongGhe);
            
            int rows = cmd.executeUpdate();
            return rows > 0;
		} catch (Exception e) {
			return false;
		}
	}
	//Xóa
	public boolean XoaPhongChieu(String MaPhong) throws Exception{
		try {
			KetNoi kn = new KetNoi();
			kn.ketNoi();
			String sql = "delete from PhongChieu where MaPhong = ?";
			PreparedStatement cmd= kn.cn.prepareStatement(sql);
	    	cmd.setString(1, MaPhong);
	    	
	    	int rows = cmd.executeUpdate();
            return rows > 0;
		} catch (Exception e) {
			return false;
		}
	}
	//Cập nhật
	public boolean CapNhatPhongChieu (String MaPhong, String TenPhong, int SoLuongGhe) throws Exception{
		try {
			KetNoi kn = new KetNoi();
			kn.ketNoi();
			 String sql = "UPDATE PhongChieu SET TenPhong = ?, SoLuongGhe = ? WHERE MaPhong = ?";
			 PreparedStatement cmd = kn.cn.prepareStatement(sql);
	         cmd.setString(1, TenPhong);
	         cmd.setInt(2, SoLuongGhe);
	         cmd.setString(3, MaPhong);
	         
	         int rows = cmd.executeUpdate();
	         return rows > 0;
		} catch (Exception e) {
			 return false;
		}
	}
}

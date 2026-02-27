package KhuyenMaiModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import ketnoiModal.KetNoi;

public class khuyenmaidao {
	public ArrayList<khuyenmai> getKhuyenMai() throws Exception{
		ArrayList<khuyenmai> ds = new ArrayList<khuyenmai>();
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "select * from KhuyenMai";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			String Anh = rs.getString("Anh");
			ds.add(new khuyenmai(sql, Anh));
		}
		rs.close();
		kn.cn.close();
		return ds;
	}
	public int ThemKhuyenMai (String Anh) throws Exception{
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "insert into KhuyenMai value(?)";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, Anh);
        int kq = cmd.executeUpdate();
        kn.cn.close();
        return kq;
	}
	public void XoaKhuyenMai (String id) throws Exception{
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "Delete from KhuyenMai where id = ?";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		cmd.setString(1, id);
		cmd.executeUpdate();
	    kn.cn.close();
	}
}

package LoaiModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import ketnoiModal.KetNoi;

public class loaidao {
	public ArrayList<loai> getLoai() throws Exception{
		ArrayList<loai> ds = new ArrayList<loai>();
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "select * from TheLoai";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			String MaTheLoai = rs.getString("MaTheLoai");
			String TenTheLoai = rs.getString("TenTheLoai");
			ds.add(new loai(MaTheLoai, TenTheLoai));
		}
		rs.close();
		kn.cn.close();
		return ds;
	}
	public loai getLoaiTheoMa(String matheloai) throws Exception{
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "select * from TheLoai where MaTheLoai = ?";
		PreparedStatement cmd= kn.cn.prepareStatement(sql);
		cmd.setString(1, matheloai);
		ResultSet rs= cmd.executeQuery();
		loai l = null;
		if(rs.next()) {
			String MaTheLoai = rs.getString("MaTheLoai");
			String TenTheLoai = rs.getString("TenTheLoai");
			l = new loai(MaTheLoai, TenTheLoai);
		}
		rs.close();
		kn.cn.close();
		return l;
	}
}

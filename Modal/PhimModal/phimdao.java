package PhimModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.sql.Date; 


import ketnoiModal.KetNoi;

public class phimdao {
	public ArrayList<phim> getPhimDangChieu() throws Exception{
		ArrayList<phim> ds = new ArrayList<phim>();
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "SELECT p.*, t.TenTheLoai FROM Phim p JOIN TheLoai t ON p.MaTheLoai = t.MaTheLoai WHERE p.TrangThai = N'Đang chiếu'";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			String MaPhim = rs.getString("MaPhim");
			String TenPhim = rs.getString("TenPhim");
			int ThoiLuong = rs.getInt("ThoiLuong");
			String DaoDien = rs.getString("DaoDien");
			String DienVien = rs.getString("DienVien");
			Date NgayKhoiChieu = rs.getDate("NgayKhoiChieu");
			String NgonNgu = rs.getString("NgonNgu");
			String Anh = rs.getString("Anh");
			String MaTheLoai = rs.getString("MaTheLoai");
			String TenTheLoai = rs.getString("TenTheLoai");
			String QuocGia = rs.getString("QuocGia");
			String NoiDung = rs.getString("NoiDung");
			String TrangThai = rs.getString("TrangThai");
			ds.add(new phim(MaPhim, TenPhim, ThoiLuong, DaoDien, DienVien, NgayKhoiChieu, NgonNgu, Anh, MaTheLoai, TenTheLoai, QuocGia, NoiDung, TrangThai));		
		}
		rs.close();
		kn.cn.close();
		return ds;
	}
	
	public ArrayList<phim> getPhimSapChieu() throws Exception {
		ArrayList<phim> dsPhimSapChieu = new ArrayList<phim>();
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "SELECT p.*, t.TenTheLoai FROM Phim p JOIN TheLoai t ON p.MaTheLoai = t.MaTheLoai WHERE p.TrangThai = N'Sắp chiếu'";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			String MaPhim = rs.getString("MaPhim");
			String TenPhim = rs.getString("TenPhim");
			int ThoiLuong = rs.getInt("ThoiLuong");
			String DaoDien = rs.getString("DaoDien");
			String DienVien = rs.getString("DienVien");
			Date NgayKhoiChieu = rs.getDate("NgayKhoiChieu");
			String NgonNgu = rs.getString("NgonNgu");
			String Anh = rs.getString("Anh");
			String MaTheLoai = rs.getString("MaTheLoai");
			String TenTheLoai = rs.getString("TenTheLoai");
			String QuocGia = rs.getString("QuocGia");
			String NoiDung = rs.getString("NoiDung");
			String TrangThai = rs.getString("TrangThai");
			dsPhimSapChieu.add(new phim(MaPhim, TenPhim, ThoiLuong, DaoDien, DienVien, NgayKhoiChieu, NgonNgu, Anh, MaTheLoai, TenTheLoai, QuocGia, NoiDung, TrangThai));	
		}
		rs.close();
		kn.cn.close();
		return dsPhimSapChieu;
	}
	public phim getPhimTheoMa(String MaPhim) throws Exception {
	    phim p = null;
	    KetNoi kn = new KetNoi();
	    kn.ketNoi();
	    String sql = "SELECT p.*, t.TenTheLoai FROM Phim p JOIN TheLoai t ON p.MaTheLoai = t.MaTheLoai WHERE p.MaPhim = ?";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);
	    cmd.setString(1, MaPhim);
	    ResultSet rs = cmd.executeQuery();
	    if (rs.next()) {
	        String TenPhim = rs.getString("TenPhim");
	        int ThoiLuong = rs.getInt("ThoiLuong");
	        String DaoDien = rs.getString("DaoDien");
	        String DienVien = rs.getString("DienVien");
	        Date NgayKhoiChieu = rs.getDate("NgayKhoiChieu");
	        String NgonNgu = rs.getString("NgonNgu");
	        String Anh = rs.getString("Anh");
	        String MaTheLoai = rs.getString("MaTheLoai");
	        String TenTheLoai = rs.getString("TenTheLoai");
	        String QuocGia = rs.getString("QuocGia");
	        String NoiDung = rs.getString("NoiDung");
	        String TrangThai = rs.getString("TrangThai");
	        p = new phim(MaPhim, TenPhim, ThoiLuong, DaoDien, DienVien, NgayKhoiChieu, NgonNgu, Anh, MaTheLoai, TenTheLoai, QuocGia, NoiDung, TrangThai);
	    }
	    rs.close();
	    kn.cn.close();
	    return p;
	}
	public ArrayList<phim> getTatCaPhim() throws Exception {
	    ArrayList<phim> ds = new ArrayList<phim>();
	    KetNoi kn = new KetNoi();
	    kn.ketNoi();
	    String sql = "SELECT p.*, t.TenTheLoai FROM Phim p JOIN TheLoai t ON p.MaTheLoai = t.MaTheLoai";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);
	    ResultSet rs = cmd.executeQuery();
	    while(rs.next()) {
	        String MaPhim = rs.getString("MaPhim");
	        String TenPhim = rs.getString("TenPhim");
	        int ThoiLuong = rs.getInt("ThoiLuong");
	        String DaoDien = rs.getString("DaoDien");
	        String DienVien = rs.getString("DienVien");
	        Date NgayKhoiChieu = rs.getDate("NgayKhoiChieu");
	        String NgonNgu = rs.getString("NgonNgu");
	        String Anh = rs.getString("Anh");
	        String MaTheLoai = rs.getString("MaTheLoai");
	        String TenTheLoai = rs.getString("TenTheLoai");
	        String QuocGia = rs.getString("QuocGia");
	        String NoiDung = rs.getString("NoiDung");
	        String TrangThai = rs.getString("TrangThai");
	        ds.add(new phim(MaPhim, TenPhim, ThoiLuong, DaoDien, DienVien, NgayKhoiChieu, NgonNgu, Anh, MaTheLoai, TenTheLoai, QuocGia, NoiDung, TrangThai));
	    }
	    rs.close();
	    kn.cn.close();
	    return ds;
	}
	//Thêm
	public boolean themPhim(String MaPhim, String TenPhim, String ThoiLuong, String DaoDien, String DienVien, String NgayKhoiChieu, String NgonNgu, String Anh, String MaTheLoai, String QuocGia,String NoiDung, String TrangThai ) throws Exception {
        KetNoi kn = new KetNoi();
        kn.ketNoi();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); 
		java.util.Date utilDate = sdf.parse(NgayKhoiChieu); 
		Date sqlDate = new java.sql.Date(utilDate.getTime()); 
        String sql = "INSERT INTO Phim (MaPhim, TenPhim, ThoiLuong, DaoDien, DienVien, NgayKhoiChieu, NgonNgu, Anh, MaTheLoai, QuocGia, NoiDung, TrangThai) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, MaPhim);
        cmd.setString(2, TenPhim);
        cmd.setString(3, ThoiLuong);
        cmd.setString(4, DaoDien);
        cmd.setString(5, DienVien);
        cmd.setDate(6, sqlDate);
        cmd.setString(7, NgonNgu);
        cmd.setString(8, Anh);
        cmd.setString(9, MaTheLoai);
        cmd.setString(10, QuocGia);
        cmd.setString(11, NoiDung);
        cmd.setString(12, TrangThai);
        int row = cmd.executeUpdate();
        kn.cn.close();
        return row > 0;
    }
	//Xóa
	public int xoaPhim(String maPhim) throws Exception {
        KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "DELETE FROM Phim WHERE MaPhim = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, maPhim);
        int kq = cmd.executeUpdate();
        kn.cn.close();
        return kq; 
    }
	//Cập nhật
	public int CapNhatPhim(String MaPhim, String TenPhim, String ThoiLuong, String DaoDien, String DienVien, String NgayKhoiChieu, String NgonNgu, String Anh, String MaTheLoai, String QuocGia,String NoiDung, String TrangThai ) throws Exception {
		KetNoi kn = new KetNoi();
        kn.ketNoi();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd"); 
		java.util.Date utilDate = sdf.parse(NgayKhoiChieu); 
		Date sqlDate = new java.sql.Date(utilDate.getTime()); 
        String sql = "Update Phim set TenPhim = ?, ThoiLuong = ?, DaoDien = ?, DienVien = ?, NgayKhoiChieu = ?, NgonNgu = ?, Anh = ?, MaTheLoai = ?, QuocGia = ?, NoiDung = ?, TrangThai = ? WHERE MaPhim = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, TenPhim);
        cmd.setString(2, ThoiLuong);
        cmd.setString(3, DaoDien);
        cmd.setString(4, DienVien);
        cmd.setDate(5, sqlDate);
        cmd.setString(6, NgonNgu);
        cmd.setString(7, Anh);
        cmd.setString(8, MaTheLoai);
        cmd.setString(9, QuocGia);
        cmd.setString(10, NoiDung);
        cmd.setString(11, TrangThai);
        cmd.setString(12, MaPhim);
        int kq = cmd.executeUpdate();
        cmd.close();
        kn.cn.close();
        return kq; 
        
        
	}
	
	
	public ArrayList<phim> timPhimTheoTen(String tuKhoa) throws Exception {
	    ArrayList<phim> ds = new ArrayList<>();
	    KetNoi kn = new KetNoi();
	    kn.ketNoi();
	    String sql = "SELECT p.*, t.TenTheLoai FROM Phim p JOIN TheLoai t ON p.MaTheLoai = t.MaTheLoai "
	            + "WHERE LOWER(p.TenPhim) LIKE ?";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);
	    cmd.setString(1, "%" + tuKhoa.toLowerCase() + "%");
	    ResultSet rs = cmd.executeQuery();
	    while (rs.next()) {
	        ds.add(new phim(
	            rs.getString("MaPhim"),
	            rs.getString("TenPhim"),
	            rs.getInt("ThoiLuong"),
	            rs.getString("DaoDien"),
	            rs.getString("DienVien"),
	            rs.getDate("NgayKhoiChieu"),
	            rs.getString("NgonNgu"),
	            rs.getString("Anh"),
	            rs.getString("MaTheLoai"),
	            rs.getString("TenTheLoai"),
	            rs.getString("QuocGia"),
	            rs.getString("NoiDung"),
	            rs.getString("TrangThai")
	        ));
	    }
	    rs.close();
	    kn.cn.close();
	    return ds;
	}

	
}

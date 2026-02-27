package PhimModal;

import java.util.ArrayList;

public class phimbo {
	phimdao pdao = new phimdao();
	ArrayList<phim> ds;
	//Lấy phim đang chiếu
	public ArrayList<phim> getPhimDangChieu() throws Exception {
		return pdao.getPhimDangChieu(); 
	}
	//Lấy phim sắp chiếu
	public ArrayList<phim> getPhimSapChieu() throws Exception {
		return pdao.getPhimSapChieu();
	}
	//Tìm phim theo mã loại
	public ArrayList<phim> TimLoai(String MaTheLoai) throws Exception {
		ArrayList<phim> tam = new ArrayList<phim>();
		ds = new ArrayList<phim>();
		//addAll dùng để gộp 2 danh sách phim
		ds.addAll(pdao.getPhimDangChieu());
		ds.addAll(pdao.getPhimSapChieu());
		for(phim p : ds)
			if(p.getMaTheLoai().toLowerCase().trim().equals(MaTheLoai.toLowerCase().trim()))
				tam.add(p);
		return tam;
	}
	//Tìm phim theo tìm kiếm
	public ArrayList<phim> TimKiem(String key) throws Exception {
		ArrayList<phim> tam = new ArrayList<phim>();
		ds = new ArrayList<phim>();
		//addAll dùng để gộp 2 danh sách phim
		ds.addAll(pdao.getPhimDangChieu());
		ds.addAll(pdao.getPhimSapChieu());
		for(phim p : ds)
			if(p.getTenPhim().toLowerCase().trim().contains(key.toLowerCase().trim()))
				tam.add(p);
		return tam;
	}
	//Tìm phim theo mã phim
	public phim getPhimTheoMa(String MaPhim) throws Exception {
		return pdao.getPhimTheoMa(MaPhim);
	}
	public ArrayList<phim> getTatCaPhim() throws Exception {
	    return pdao.getTatCaPhim();
	}
	public boolean themPhim(String MaPhim, String TenPhim, String ThoiLuong, String DaoDien, String DienVien, String NgayKhoiChieu, String NgonNgu, String Anh, String MaTheLoai, String QuocGia,String NoiDung, String TrangThai ) throws Exception {
        return pdao.themPhim(MaPhim, TenPhim, ThoiLuong, DaoDien, DienVien, NgayKhoiChieu, NgonNgu, Anh, MaTheLoai, QuocGia, NoiDung, TrangThai);
    }
	public int xoaPhim(String maPhim) throws Exception {
        return pdao.xoaPhim(maPhim);
    }
	public int CapNhatPhim(String MaPhim, String TenPhim, String ThoiLuong, String DaoDien, String DienVien, String NgayKhoiChieu, String NgonNgu, String Anh, String MaTheLoai, String QuocGia,String NoiDung, String TrangThai ) throws Exception {
		return pdao.CapNhatPhim(MaPhim, TenPhim, ThoiLuong, DaoDien, DienVien, NgayKhoiChieu, NgonNgu, Anh, MaTheLoai, QuocGia, NoiDung, TrangThai);
	}
	
	public ArrayList<phim> timPhimTheoTen(String tuKhoa) throws Exception{
		return pdao.timPhimTheoTen(tuKhoa);
	}

}

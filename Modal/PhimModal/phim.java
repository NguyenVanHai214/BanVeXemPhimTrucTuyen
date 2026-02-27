package PhimModal;

import java.sql.Date;


public class phim {
	private String MaPhim;
	private String TenPhim;
	private int ThoiLuong;
	private String DaoDien;
	private String DienVien;
	private Date NgayKhoiChieu;
	private String NgonNgu;
	private String Anh;
	private String MaTheLoai;
	private String TenTheLoai;
	private String QuocGia;
	private String NoiDung;	
	private String TrangThai;

	public phim() {
		super();
		// TODO Auto-generated constructor stub
	}
	public phim(String maPhim, String tenPhim, int thoiLuong, String daoDien, String dienVien, Date ngayKhoiChieu,
			String ngonNgu, String anh, String maTheLoai, String tenTheLoai, String quocGia, String noiDung,
			String trangThai) {
		super();
		this.MaPhim = maPhim;
		this.TenPhim = tenPhim;
		this.ThoiLuong = thoiLuong;
		this.DaoDien = daoDien;
		this.DienVien = dienVien;
		this.NgayKhoiChieu = ngayKhoiChieu;
		this.NgonNgu = ngonNgu;
		this.Anh = anh;
		this.MaTheLoai = maTheLoai;
		this.TenTheLoai = tenTheLoai;
		this.QuocGia = quocGia;
		this.NoiDung = noiDung;
		this.TrangThai = trangThai;
	}



	public String getMaPhim() {
		return MaPhim;
	}

	public void setMaPhim(String maPhim) {
		MaPhim = maPhim;
	}

	public String getTenPhim() {
		return TenPhim;
	}

	public void setTenPhim(String tenPhim) {
		TenPhim = tenPhim;
	}

	public int getThoiLuong() {
		return ThoiLuong;
	}

	public void setThoiLuong(int thoiLuong) {
		ThoiLuong = thoiLuong;
	}

	public String getDaoDien() {
		return DaoDien;
	}

	public void setDaoDien(String daoDien) {
		DaoDien = daoDien;
	}

	public String getDienVien() {
		return DienVien;
	}

	public void setDienVien(String dienVien) {
		DienVien = dienVien;
	}

	public Date getNgayKhoiChieu() {
		return NgayKhoiChieu;
	}

	public void setNgayKhoiChieu(Date ngayKhoiChieu) {
		NgayKhoiChieu = ngayKhoiChieu;
	}

	public String getNgonNgu() {
		return NgonNgu;
	}

	public void setNgonNgu(String ngonNgu) {
		NgonNgu = ngonNgu;
	}

	public String getAnh() {
		return Anh;
	}

	public void setAnh(String anh) {
		Anh = anh;
	}

	public String getMaTheLoai() {
		return MaTheLoai;
	}

	public void setMaTheLoai(String maTheLoai) {
		MaTheLoai = maTheLoai;
	}

	public String getTenTheLoai() {
		return TenTheLoai;
	}

	public void setTenTheLoai(String tenTheLoai) {
		TenTheLoai = tenTheLoai;
	}

	public String getQuocGia() {
		return QuocGia;
	}

	public void setQuocGia(String quocGia) {
		QuocGia = quocGia;
	}

	public String getNoiDung() {
		return NoiDung;
	}

	public void setNoiDung(String noiDung) {
		NoiDung = noiDung;
	}
	public String getTrangThai() {
		return TrangThai;
	}
	public void setTrangThai(String trangThai) {
		TrangThai = trangThai;
	}
	
}

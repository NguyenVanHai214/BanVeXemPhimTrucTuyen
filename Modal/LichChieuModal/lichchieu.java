package LichChieuModal;

public class lichchieu {
    private String MaLichChieu;
    private String MaPhim;
    private String NgayChieu;
    private String GioChieu;
    private String maPhong;
	public lichchieu(String maLichChieu, String maPhim, String ngayChieu, String gioChieu, String maPhong) {
		super();
		MaLichChieu = maLichChieu;
		MaPhim = maPhim;
		NgayChieu = ngayChieu;
		GioChieu = gioChieu;
		this.maPhong = maPhong;
	}
	public String getMaLichChieu() {
		return MaLichChieu;
	}
	public void setMaLichChieu(String maLichChieu) {
		MaLichChieu = maLichChieu;
	}
	public String getMaPhim() {
		return MaPhim;
	}
	public void setMaPhim(String maPhim) {
		MaPhim = maPhim;
	}
	public String getNgayChieu() {
		return NgayChieu;
	}
	public void setNgayChieu(String ngayChieu) {
		NgayChieu = ngayChieu;
	}
	public String getGioChieu() {
		return GioChieu;
	}
	public void setGioChieu(String gioChieu) {
		GioChieu = gioChieu;
	}
	public String getMaPhong() {
		return maPhong;
	}
	public void setMaPhong(String maPhong) {
		this.maPhong = maPhong;
	}


    
}

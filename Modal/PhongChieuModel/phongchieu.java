package PhongChieuModel;

public class phongchieu {
	private String MaPhong;
	private String TenPhong;
	private int SoLuongGhe;
	public phongchieu() {
		super();
		// TODO Auto-generated constructor stub
	}
	public phongchieu(String maPhong, String tenPhong, int soLuongGhe) {
		super();
		this.MaPhong = maPhong;
		this.TenPhong = tenPhong;
		this.SoLuongGhe = soLuongGhe;
	}
	public String getMaPhong() {
		return MaPhong;
	}
	public void setMaPhong(String maPhong) {
		MaPhong = maPhong;
	}
	public String getTenPhong() {
		return TenPhong;
	}
	public void setTenPhong(String tenPhong) {
		TenPhong = tenPhong;
	}
	public int getSoLuongGhe() {
		return SoLuongGhe;
	}
	public void setSoLuongGhe(int soLuongGhe) {
		SoLuongGhe = soLuongGhe;
	}
	
	
}

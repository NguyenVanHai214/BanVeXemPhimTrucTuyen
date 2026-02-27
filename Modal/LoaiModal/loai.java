package LoaiModal;

public class loai {
	public String MaTheLoai;
	public String TenTheLoai;
	public loai() {
		super();
		// TODO Auto-generated constructor stub
	}
	public loai(String maTheLoai, String tenTheLoai) {
		super();
		this.MaTheLoai = maTheLoai;
		this.TenTheLoai = tenTheLoai;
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
	
	
}

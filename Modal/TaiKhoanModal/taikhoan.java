package TaiKhoanModal;

import java.sql.Date;

public class taikhoan {
	private int MaTK;
	private String TenDangNhap;
	private String HoTen;
	private String Email;
	private String MatKhau;
	private String VaiTro;
    private java.sql.Date ngayDangKy;
	public taikhoan() {
		super();
		// TODO Auto-generated constructor stub
	}
	public taikhoan(int maTK, String tenDangNhap, String hoTen, String email, String matKhau, String vaiTro,
			Date ngayDangKy) {
		super();
		this.MaTK = maTK;
		this.TenDangNhap = tenDangNhap;
		this.HoTen = hoTen;
		this.Email = email;
		this.MatKhau = matKhau;
		this.VaiTro = vaiTro;
		this.ngayDangKy = ngayDangKy;
	}
	public int getMaTK() {
		return MaTK;
	}
	public void setMaTK(int maTK) {
		MaTK = maTK;
	}
	public String getTenDangNhap() {
		return TenDangNhap;
	}
	public void setTenDangNhap(String tenDangNhap) {
		TenDangNhap = tenDangNhap;
	}
	public String getHoTen() {
		return HoTen;
	}
	public void setHoTen(String hoTen) {
		HoTen = hoTen;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		Email = email;
	}
	public String getMatKhau() {
		return MatKhau;
	}
	public void setMatKhau(String matKhau) {
		MatKhau = matKhau;
	}
	public String getVaiTro() {
		return VaiTro;
	}
	public void setVaiTro(String vaiTro) {
		VaiTro = vaiTro;
	}
	public java.sql.Date getNgayDangKy() {
		return ngayDangKy;
	}
	public void setNgayDangKy(java.sql.Date ngayDangKy) {
		this.ngayDangKy = ngayDangKy;
	}
	
}

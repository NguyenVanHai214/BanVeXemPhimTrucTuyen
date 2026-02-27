package HoaDonModal;

public class hoadon {
    private int MaHoaDon;
    private int MaTK;
    private String SoHoaDon;
    private String TenPhim;
    private String NgayChieu;
    private String ThoiGian;
    private String Phong;
    private String Ghe;
    private String LoaiVe;
    private String BapNuoc;   
    private double TongTien;
    private String NgayLap; 
    private String TenKhachHang;
    private String TrangThai;
    private int SoLuong;


    public hoadon() {
        super();
    }
    public hoadon(int maHoaDon, int maTK, String soHoaDon, String tenPhim, String ngayChieu, String thoiGian,
			String phong, String ghe, String loaiVe, String bapNuoc, double tongTien, String ngayLap,
			String tenKhachHang, String trangThai) {
		super();
		this.MaHoaDon = maHoaDon;
		this.MaTK = maTK;
		this.SoHoaDon = soHoaDon;
		this.TenPhim = tenPhim;
		this.NgayChieu = ngayChieu;
		this.ThoiGian = thoiGian;
		this.Phong = phong;
		this.Ghe = ghe;
		this.LoaiVe = loaiVe;
		this.BapNuoc = bapNuoc;
		this.TongTien = tongTien;
		this.NgayLap = ngayLap;
		this.TenKhachHang = tenKhachHang;
		this.TrangThai = trangThai;
	}
    
    public hoadon(String tenPhim, String phong, String ngayChieu, String thoiGian, String ghe, 
            String loaiVe, String bapNuoc, double tongTien, String ngayLap, String trangThai) {
	  super();
	  // Các trường không truyền vào sẽ tự nhận giá trị mặc định (0 hoặc null)
	  this.TenPhim = tenPhim;
	  this.Phong = phong;
	  this.NgayChieu = ngayChieu;
	  this.ThoiGian = thoiGian;
	  this.Ghe = ghe;
	  this.LoaiVe = loaiVe;
	  this.BapNuoc = bapNuoc;
	  this.TongTien = tongTien;
	  this.NgayLap = ngayLap;
	  this.TrangThai = trangThai;
	}
    public hoadon(int maHoaDon, String tenKhachHang, int soLuong, double tongTien, String ngayLap, String trangThai) {
        super();
        this.MaHoaDon = maHoaDon;        
        this.TenKhachHang = tenKhachHang;
        this.SoLuong = soLuong; 
        this.TongTien = tongTien;
        this.NgayLap = ngayLap;
        this.TrangThai = trangThai;
    }
    
	// === Getter / Setter ===
    public int getMaHoaDon() {
        return MaHoaDon;
    }
    public void setMaHoaDon(int maHoaDon) {
        MaHoaDon = maHoaDon;
    }
    public int getMaTK() {
        return MaTK;
    }
    public void setMaTK(int maTK) {
        MaTK = maTK;
    }
    public String getSoHoaDon() {
        return SoHoaDon;
    }
    public void setSoHoaDon(String soHoaDon) {
        SoHoaDon = soHoaDon;
    }
    public String getTenPhim() {
        return TenPhim;
    }
    public void setTenPhim(String tenPhim) {
        TenPhim = tenPhim;
    }
    public String getNgayChieu() {
        return NgayChieu;
    }
    public void setNgayChieu(String ngayChieu) {
        NgayChieu = ngayChieu;
    }
    public String getThoiGian() {
        return ThoiGian;
    }
    public void setThoiGian(String thoiGian) {
        ThoiGian = thoiGian;
    }
    public String getPhong() {
        return Phong;
    }
    public void setPhong(String phong) {
        Phong = phong;
    }
    public String getGhe() {
        return Ghe;
    }
    public void setGhe(String ghe) {
        Ghe = ghe;
    }
    public String getLoaiVe() {
        return LoaiVe;
    }
    public void setLoaiVe(String loaiVe) {
        LoaiVe = loaiVe;
    }
    public String getBapNuoc() {
        return BapNuoc;
    }
    public void setBapNuoc(String bapNuoc) {
        BapNuoc = bapNuoc;
    }
    public double getTongTien() {
        return TongTien;
    }
    public void setTongTien(double tongTien) {
        TongTien = tongTien;
    }
    public String getNgayLap() {
        return NgayLap;
    }
    public void setNgayLap(String ngayLap) {
        NgayLap = ngayLap;
    }
    public String getTenKhachHang() {
        return TenKhachHang;
    }

    public void setTenKhachHang(String tenKhachHang) {
        TenKhachHang = tenKhachHang;
    }
	public String getTrangThai() {
		return TrangThai;
	}
	public void setTrangThai(String trangThai) {
		TrangThai = trangThai;
	}
	public int getSoLuong() {
		return SoLuong;
	}
	public void setSoLuong(int soLuong) {
		SoLuong = soLuong;
	}
    
}

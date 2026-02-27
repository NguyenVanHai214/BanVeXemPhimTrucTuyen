package ChiTietHoaDonModal;

public class ChiTietHoaDon {
    private long maCTHD;
    private int maHoaDon;
    private int maVe;
    private String tenCombo;
    private int soLuong;
    private double giaTien;
    private String trangThai; 
    
    private String tenDichVu; 
    private String hoTen;     
    private String ngayLap;   
    private double thanhTien; 
    public ChiTietHoaDon() {
        super();
    }

    public ChiTietHoaDon(long maCTHD, int maHoaDon, int maVe, String tenCombo, int soLuong, double giaTien, String trangThai) {
        super();
        this.maCTHD = maCTHD;
        this.maHoaDon = maHoaDon;
        this.maVe = maVe;
        this.tenCombo = tenCombo;
        this.soLuong = soLuong;
        this.giaTien = giaTien;
        this.trangThai = trangThai;
    }
    public ChiTietHoaDon(long maCTHD, String hoTen, String tenDichVu, String ngayLap, int soLuong, double giaTien, double thanhTien) {
        super();
        this.maCTHD = maCTHD;
        this.hoTen = hoTen;
        this.tenDichVu = tenDichVu;
        this.ngayLap = ngayLap;
        this.soLuong = soLuong;
        this.giaTien = giaTien;
        this.thanhTien = thanhTien;
    }
    // Getter và Setter
    public long getMaCTHD() { return maCTHD; }
    public void setMaCTHD(long maCTHD) { this.maCTHD = maCTHD; }

    public int getMaHoaDon() { return maHoaDon; }
    public void setMaHoaDon(int maHoaDon) { this.maHoaDon = maHoaDon; }

    public int getMaVe() { return maVe; }
    public void setMaVe(int maVe) { this.maVe = maVe; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public double getGiaTien() { return giaTien; }
    public void setGiaTien(double giaTien) { this.giaTien = giaTien; }

    // Getter Setter cho TrangThai
    public String getTrangThai() { return trangThai; }
    public void setTrangThai(String trangThai) { this.trangThai = trangThai; }

	public String getTenCombo() {
		return tenCombo;
	}

	public void setTenCombo(String tenCombo) {
		this.tenCombo = tenCombo;
	}

	public String getTenDichVu() {
		return tenDichVu;
	}

	public void setTenDichVu(String tenDichVu) {
		this.tenDichVu = tenDichVu;
	}

	public String getHoTen() {
		return hoTen;
	}

	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	public String getNgayLap() {
		return ngayLap;
	}

	public void setNgayLap(String ngayLap) {
		this.ngayLap = ngayLap;
	}

	public double getThanhTien() {
		return thanhTien;
	}

	public void setThanhTien(double thanhTien) {
		this.thanhTien = thanhTien;
	}
    
    
}
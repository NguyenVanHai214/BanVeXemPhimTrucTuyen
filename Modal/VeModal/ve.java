package VeModal;

public class ve {
    private long maVe;
    private String maLichChieu;
    private String maGhe;
    private int maTK;
    private String ngayDat;
    private String maPhong;

    public ve() {
		super();
		// TODO Auto-generated constructor stub
	}

	public ve(long maVe, String maLichChieu, String maGhe, int maTK, String ngayDat, String maPhong) {
        this.maVe = maVe;
        this.maLichChieu = maLichChieu;
        this.maGhe = maGhe;
        this.maTK = maTK;
        this.ngayDat = ngayDat;
        this.maPhong = maPhong;
    }

	public long getMaVe() {
		return maVe;
	}

	public void setMaVe(long maVe) {
		this.maVe = maVe;
	}

	public String getMaLichChieu() {
		return maLichChieu;
	}

	public void setMaLichChieu(String maLichChieu) {
		this.maLichChieu = maLichChieu;
	}

	public String getMaGhe() {
		return maGhe;
	}

	public void setMaGhe(String maGhe) {
		this.maGhe = maGhe;
	}

	public int getMaTK() {
		return maTK;
	}

	public void setMaTK(int maTK) {
		this.maTK = maTK;
	}

	public String getNgayDat() {
		return ngayDat;
	}

	public void setNgayDat(String ngayDat) {
		this.ngayDat = ngayDat;
	}

	public String getMaPhong() {
		return maPhong;
	}

	public void setMaPhong(String maPhong) {
		this.maPhong = maPhong;
	}
    
    
}

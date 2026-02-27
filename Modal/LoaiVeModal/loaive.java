package LoaiVeModal;

public class loaive {
    private String maLoaiVe;
    private String maPhim;
    private String tenLoaiVe;
    private int gia;
    private int soLuong; // thêm vào để dễ quản lý giỏ vé

    public loaive() {}

    public loaive(String maLoaiVe, String maPhim, String tenLoaiVe, int gia) {
        this.maLoaiVe = maLoaiVe;
        this.maPhim = maPhim;
        this.tenLoaiVe = tenLoaiVe;
        this.gia = gia;
        this.soLuong = 0; // mặc định
    }

    // Getter Setter
    public String getMaLoaiVe() { return maLoaiVe; }
    public void setMaLoaiVe(String maLoaiVe) { this.maLoaiVe = maLoaiVe; }

    public String getMaPhim() { return maPhim; }
    public void setMaPhim(String maPhim) { this.maPhim = maPhim; }

    public String getTenLoaiVe() { return tenLoaiVe; }
    public void setTenLoaiVe(String tenLoaiVe) { this.tenLoaiVe = tenLoaiVe; }

    public int getGia() { return gia; }
    public void setGia(int gia) { this.gia = gia; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    // 👉 Tính thành tiền động
    public int getThanhTien() {
        return this.soLuong * this.gia;
    }
}

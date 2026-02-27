package GheModal;

public class ghe {
    private String maGhe;
    private String maPhong;
    private String loaiGhe;
    private String trangThai;

    public ghe(String maGhe, String maPhong, String loaiGhe, String trangThai) {
        this.maGhe = maGhe;
        this.maPhong = maPhong;
        this.loaiGhe = loaiGhe;
        this.trangThai = trangThai;
    }

    public String getMaGhe() { return maGhe; }
    public String getMaPhong() { return maPhong; }
    public String getLoaiGhe() { return loaiGhe; }
    public String getTrangThai() { return trangThai; }
}

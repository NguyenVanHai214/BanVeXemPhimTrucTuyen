package BapNuocModal;

public class bapnuoc {
    private String maCombo;
    private String tenCombo;
    private String moTa;
    private int gia;
    private String hinhAnh;
    private int soLuong;

    public bapnuoc() {}

    public bapnuoc(String maCombo, String tenCombo, String moTa, int gia, String hinhAnh) {
        this.maCombo = maCombo;
        this.tenCombo = tenCombo;
        this.moTa = moTa;
        this.gia = gia;
        this.hinhAnh = hinhAnh;
        this.soLuong = 0; // mặc định = 0
    }

    public String getMaCombo() {
        return maCombo;
    }

    public void setMaCombo(String maCombo) {
        this.maCombo = maCombo;
    }

    public String getTenCombo() {
        return tenCombo;
    }

    public void setTenCombo(String tenCombo) {
        this.tenCombo = tenCombo;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public int getGia() {
        return gia;
    }

    public void setGia(int gia) {
        this.gia = gia;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    // Tính tổng tiền cho combo này
    public int getThanhTien() {
        return gia * soLuong;
    }
}

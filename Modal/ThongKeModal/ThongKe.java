package ThongKeModal;

public class ThongKe {
    private long doanhThuNgay;
    private long doanhThuThang;
    
    public ThongKe() {
        super();
    }
    public ThongKe(long doanhThuNgay, long doanhThuThang) {
        super();
        this.doanhThuNgay = doanhThuNgay;
        this.doanhThuThang = doanhThuThang;
    }
    public long getDoanhThuNgay() {
        return doanhThuNgay;
    }

    public void setDoanhThuNgay(long doanhThuNgay) {
        this.doanhThuNgay = doanhThuNgay;
    }

    public long getDoanhThuThang() {
        return doanhThuThang;
    }

    public void setDoanhThuThang(long doanhThuThang) {
        this.doanhThuThang = doanhThuThang;
    }
}
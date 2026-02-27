package VeModal;

public class VeBo {
    VeDao dao = new VeDao();

    public long themVe(String maLichChieu, String maGhe, int maTK, String maPhong) throws Exception {
        return dao.themVe(maLichChieu, maGhe, maTK, maPhong);
    }
}

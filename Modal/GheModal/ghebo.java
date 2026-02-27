package GheModal;

import java.util.ArrayList;

public class ghebo {
    ghedao dao = new ghedao();

    // Lấy ghế theo phòng
    public ArrayList<ghe> getGheTheoLichChieu(String maPhong, String maLichChieu) throws Exception {
        return dao.getGheTheoLichChieu(maPhong, maLichChieu);
    }
    //Lấy ds ghế
    public ArrayList<ghe> getGhe() throws Exception{
    	return dao.getGhe();
    }
    public boolean ThemGhe(String MaGhe, String MaPhong, String LoaiGhe, String TrangThai) throws Exception{
    	return dao.ThemGhe(MaGhe, MaPhong, LoaiGhe, TrangThai);
    }
    public int XoaGhe(String MaGhe) throws Exception{
    	return dao.XoaGhe(MaGhe);
    }
    public int CapNhatGhe(String MaGhe, String MaPhong, String LoaiGhe, String TrangThai) throws Exception{
    	return dao.CapNhatGhe(MaGhe, MaPhong, LoaiGhe, TrangThai);
    }
    public ArrayList<ghe> TimKiemGheTheoMa(String key) throws Exception{
    	return dao.TimKiemGheTheoMa(key);
    }
    public boolean capNhatTrangThai(String maGhe, String trangThai) throws Exception {
    	return dao.capNhatTrangThai(maGhe, trangThai);
    }

}

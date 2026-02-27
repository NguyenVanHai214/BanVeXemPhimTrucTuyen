package LichChieuModal;

import java.util.ArrayList;

public class lichchieubo {
	lichchieudao dao = new lichchieudao();
	public ArrayList<lichchieu> getLichChieu() throws Exception{
		return dao.getLichChieu();
	}
    public ArrayList<lichchieu> getLichChieuTheoMaPhim(String maPhim) throws Exception {
        return dao.getLichChieuTheoMaPhim(maPhim);
    }
    public boolean ThemLichChieu(String MaLichChieu, String MaPhim, String NgayChieu, String GioChieu, String MaPhong) throws Exception {
        return dao.ThemLichChieu(MaLichChieu, MaPhim, NgayChieu, GioChieu, MaPhong);
    }

    public void XoaLichChieu(String MaLichChieu) throws Exception{
    	dao.XoaLichChieu(MaLichChieu);
    }
    
    public boolean CapNhatLichChieu(String MaLichChieu, String MaPhim, String NgayChieu, String GioChieu, String MaPhong) throws Exception {
        return dao.CapNhatLichChieu(MaLichChieu, MaPhim, NgayChieu, GioChieu, MaPhong);
    }
    public lichchieu getLichChieuTheoMa(String maLichChieu) throws Exception {
        return dao.getLichChieuTheoMa(maLichChieu);
    }

}

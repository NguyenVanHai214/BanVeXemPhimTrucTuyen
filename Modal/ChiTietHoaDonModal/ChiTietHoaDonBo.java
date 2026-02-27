package ChiTietHoaDonModal;

import java.util.ArrayList;

public class ChiTietHoaDonBo {
	ChiTietHoaDonDao ctdao = new ChiTietHoaDonDao();
	public boolean themChiTiet(long maHoaDon, Long maVe, String tenCombo, int soLuong, double giaTien)
			throws Exception {
		return ctdao.themChiTiet(maHoaDon, maVe, tenCombo, soLuong, giaTien);
	}
	public ArrayList<ChiTietHoaDon> getChiTietByMaHD(String maHD) {
		return ctdao.getChiTietByMaHD(maHD);
	}
	public int xacNhanChiTiet(String maHoaDon) throws Exception {
		return ctdao.xacNhanChiTiet(maHoaDon);
	}
	public int xacNhanMotChiTiet(String maCTHD) throws Exception {
		return ctdao.xacNhanMotChiTiet(maCTHD);
	}
	public int demChiTietChuaXacNhan(String maHD) throws Exception {
		return ctdao.demChiTietChuaXacNhan(maHD);
	}
	public int xoaMotChiTiet(String maCTHD) throws Exception {
	    return ctdao.xoaMotChiTiet(maCTHD);
	}


}

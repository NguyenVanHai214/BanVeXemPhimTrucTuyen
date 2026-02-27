package HoaDonModal;

import java.util.ArrayList;

public class HoaDonBo {
	HoaDonDao hdao = new HoaDonDao();

	public long ThemHoaDon(int MaTK, String SoHoaDon, String TenPhim, String NgayChieu, String ThoiGian, String Phong,
			String Ghe, String LoaiVe, String BapNuoc, long TongTien) throws Exception {
		return hdao.ThemHoaDon(MaTK, SoHoaDon, TenPhim, NgayChieu, ThoiGian, Phong, Ghe, LoaiVe, BapNuoc, TongTien);
	}

	public ArrayList<hoadon> getHoaDon() throws Exception {
		return hdao.getHoaDon();
	}
	public boolean capNhatTrangThai(String soHoaDon, String trangThai) throws Exception {
	    return hdao.capNhatTrangThai(soHoaDon, trangThai);
	}
	public boolean xoaHoaDon(String soHoaDon) throws Exception {
		return hdao.xoaHoaDon(soHoaDon);
	}
	public ArrayList<hoadon> timKiemHoaDon(String keyword) throws Exception {
		return hdao.timKiemHoaDon(keyword);
	}
	public ArrayList<hoadon> getLichSuMuaHang(int maTK) {
		return hdao.getLichSuMuaHang(maTK);
	}
	public ArrayList<hoadon> getHoaDonChuaXacThuc() {
		return hdao.getHoaDonChuaXacThuc();
	}
	public int xacNhanHoaDon(String mahoadon) throws Exception {
		return hdao.xacNhanHoaDon(mahoadon);
	}

}

package PhongChieuModel;

import java.util.ArrayList;

public class phongchieubo {
	phongchieudao pcdao = new phongchieudao();
	public ArrayList<phongchieu> getPhong() throws Exception{
		return pcdao.getPhong();
	}
	public boolean ThemPhongChieu(String MaPhong, String TenPhong, int SoLuongGhe) {
		return pcdao.ThemPhongChieu(MaPhong, TenPhong, SoLuongGhe);
	}
	public boolean XoaPhongChieu(String MaPhong) throws Exception{
		return pcdao.XoaPhongChieu(MaPhong);
	}
	public boolean CapNhatPhongChieu (String MaPhong, String TenPhong, int SoLuongGhe) throws Exception{
		return pcdao.CapNhatPhongChieu(MaPhong, TenPhong, SoLuongGhe);
	}
}

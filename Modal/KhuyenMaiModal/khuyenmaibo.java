package KhuyenMaiModal;

import java.util.ArrayList;

public class khuyenmaibo {
	khuyenmaidao kdao = new khuyenmaidao();
	ArrayList<khuyenmai> ds;
	public ArrayList<khuyenmai> getKhuyenMai()throws Exception{
		ds=kdao.getKhuyenMai();
		return ds;
	}
	public int ThemKhuyenMai (String Anh) throws Exception{
		return kdao.ThemKhuyenMai(Anh);
	}
	public void XoaKhuyenMai (String id) throws Exception{
		kdao.XoaKhuyenMai(id);
	}
}

package LoaiVeModal;

import java.util.ArrayList;

public class loaivebo {
	loaivedao lvdao = new loaivedao();
	public ArrayList<loaive> getLoaiVe(String MaPhim) throws Exception{
		return lvdao.getLoaiVe(MaPhim);
	}
	public ArrayList<loaive> getVe() throws Exception{
		return lvdao.getVe();
	}
	public boolean ThemLoaiVe(String MaLoaiVe, String MaPhim, String TenLoaiVe, int Gia) throws Exception {
        return lvdao.ThemLoaiVe(MaLoaiVe, MaPhim, TenLoaiVe, Gia);
    }
	public void XoaLoai(String MaLoaiVe) throws Exception{
		lvdao.XoaLoai(MaLoaiVe);
	}
	public boolean CapNhatLoaiVe(String MaLoaiVe, String MaPhim, String TenLoaiVe, int Gia) throws Exception {
	    return lvdao.CapNhatLoaiVe(MaLoaiVe, MaPhim, TenLoaiVe, Gia);
	}

}

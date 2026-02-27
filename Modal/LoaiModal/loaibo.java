package LoaiModal;

import java.util.ArrayList;

public class loaibo {
	loaidao ldao = new loaidao();
	public ArrayList<loai> getLoai() throws Exception{
		return ldao.getLoai();
	}
	public loai getLoaiTheoMa(String matheloai)throws Exception{
		return ldao.getLoaiTheoMa(matheloai);
	}
}

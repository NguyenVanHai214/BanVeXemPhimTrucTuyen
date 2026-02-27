package BapNuocModal;

import java.util.ArrayList;

public class bapnuocbo {
	bapnuocdao bndao = new bapnuocdao();
	public ArrayList<bapnuoc> getBapNuoc() throws Exception{
		return bndao.getBapNuoc();
	}
	public int themBapNuoc(String maCombo, String tenCombo, String moTa, int gia, String hinhAnh) throws Exception {
        return bndao.themBapNuoc(maCombo, tenCombo, moTa, gia, hinhAnh);
    }
	public int xoaBapNuoc(String maCombo) throws Exception {
	    return bndao.xoaBapNuoc(maCombo);
	}
	public int capNhatBapNuoc(String macombo, String tencombo, String mota, int gia, String hinhanh) throws Exception {
        return bndao.capNhatBapNuoc(macombo, tencombo, mota, gia, hinhanh);
    }
	public long getGiaTienByTen(String tenCombo) {
		return bndao.getGiaTienByTen(tenCombo);
	}

}

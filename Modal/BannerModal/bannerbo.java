package BannerModal;

import java.util.ArrayList;

public class bannerbo {
	bannerdao bdao = new bannerdao();
	ArrayList<banner> ds;
	public ArrayList<banner> getBanner() throws Exception{
		ds = bdao.getBanner();
		return ds;
		
	}
	public int ThemBanner(String Anh) throws Exception {
        return bdao.ThemBanner(Anh);
    }
	public void XoaBanner(long id) throws Exception {
	    bdao.XoaBanner(id);
	}

}

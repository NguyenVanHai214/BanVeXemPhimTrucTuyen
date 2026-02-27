package BannerModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import ketnoiModal.KetNoi;

public class bannerdao {
	public ArrayList<banner> getBanner() throws Exception {
	    ArrayList<banner> ds = new ArrayList<>();
	    KetNoi kn = new KetNoi();
	    kn.ketNoi();
	    String sql = "select * from Banner";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);
	    ResultSet rs = cmd.executeQuery();
	    while (rs.next()) {
	        long id = rs.getLong("id"); 
	        String Anh = rs.getString("Anh");
	        ds.add(new banner(id, Anh)); 
	    }
	    rs.close();
	    kn.cn.close();
	    return ds;
	}
	public int ThemBanner(String Anh) throws Exception{
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "insert into Banner values(?)";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, Anh);
        int kq = cmd.executeUpdate();
        kn.cn.close();
        return kq;
	}
	public void XoaBanner(long id) throws Exception {
	    KetNoi kn = new KetNoi();
	    kn.ketNoi();
	    String sql = "DELETE FROM banner WHERE id = ?";
	    PreparedStatement cmd = kn.cn.prepareStatement(sql);
	    cmd.setLong(1, id);
	    cmd.executeUpdate();
	    kn.cn.close();
	}

}

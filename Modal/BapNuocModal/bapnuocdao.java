package BapNuocModal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import ketnoiModal.KetNoi;

public class bapnuocdao {
    public ArrayList<bapnuoc> getBapNuoc() throws Exception {
        ArrayList<bapnuoc> ds = new ArrayList<>();
        KetNoi kn = new KetNoi();
        kn.ketNoi();

        String sql = "SELECT * FROM BapNuoc";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
        ResultSet rs = cmd.executeQuery();

        while (rs.next()) {
            String ma = rs.getString("MaCombo");
            String ten = rs.getString("TenCombo");
            String mota = rs.getString("MoTa");
            int gia = rs.getInt("Gia");
            String hinhanh = rs.getString("HinhAnh");

            ds.add(new bapnuoc(ma, ten, mota, gia, hinhanh));
        }

        rs.close();
        kn.cn.close();
        return ds;
    }
    //Thêm
    public int themBapNuoc(String maCombo, String tenCombo, String moTa, int gia, String hinhAnh) throws Exception {
        KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "INSERT INTO BapNuoc (MaCombo, TenCombo, MoTa, Gia, HinhAnh) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, maCombo);
        cmd.setString(2, tenCombo);
        cmd.setString(3, moTa);
        cmd.setInt(4, gia);
        cmd.setString(5, hinhAnh);

        int kq = cmd.executeUpdate();
        kn.cn.close();
        return kq;
    }
    // Xóa 
    public int xoaBapNuoc(String maCombo) throws Exception {
        KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "DELETE FROM BapNuoc WHERE MaCombo = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, maCombo);

        int kq = cmd.executeUpdate();
        kn.cn.close();
        return kq;
    }
    //cập nhật
    public int capNhatBapNuoc(String macombo, String tencombo, String mota, int gia, String hinhanh) throws Exception {
    	KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "UPDATE BapNuoc SET TenCombo=?, MoTa=?, Gia=?, HinhAnh=? WHERE MaCombo=?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, tencombo);
        cmd.setString(2, mota);
        cmd.setInt(3, gia);
        cmd.setString(4, hinhanh);
        cmd.setString(5, macombo);

        int kq = cmd.executeUpdate();

        cmd.close();
        kn.cn.close();
        return kq; 
    }
    public long getGiaTienByTen(String tenCombo) {
        long gia = 0;
        try {
            KetNoi kn = new KetNoi();
            kn.ketNoi();
            String sql = "SELECT Gia FROM BapNuoc WHERE TenCombo = ?";      
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setString(1, tenCombo);  
            ResultSet rs = cmd.executeQuery();
            if (rs.next()) {
                gia = rs.getLong(1);
            }

            rs.close();
            kn.cn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return gia;
    }



}

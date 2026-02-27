package HoaDonModal;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.Statement; // Nhớ import cái này
import java.text.SimpleDateFormat;

import ketnoiModal.KetNoi;

public class HoaDonDao {
	public long ThemHoaDon(int MaTK, String SoHoaDon, String TenPhim, String NgayChieu, String ThoiGian, String Phong,
			String Ghe, String LoaiVe, String BapNuoc, long TongTien) throws Exception {
		long idHoaDon = 0;
		try {
			KetNoi kn = new KetNoi();
			kn.ketNoi();
			// Thêm cột TrangThai mặc định là "Chờ thanh toán"
			String sql = "INSERT INTO HoaDon (MaTK, SoHoaDon, TenPhim, NgayChieu, ThoiGian, Phong, Ghe, LoaiVe, BapNuoc, TongTien, TrangThai) "
					+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, N'Chưa thanh toán')";
			// QUAN TRỌNG: Thêm Statement.RETURN_GENERATED_KEYS
			PreparedStatement cmd = kn.cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			cmd.setInt(1, MaTK);
			cmd.setString(2, SoHoaDon);
			cmd.setString(3, TenPhim);
			cmd.setString(4, NgayChieu);
			cmd.setString(5, ThoiGian);
			cmd.setString(6, Phong);
			cmd.setString(7, Ghe);
			cmd.setString(8, LoaiVe);
			cmd.setString(9, BapNuoc);
			cmd.setLong(10, TongTien);
			int kq = cmd.executeUpdate();
			// Lấy ID tự tăng vừa sinh ra
			if (kq > 0) {
				ResultSet rs = cmd.getGeneratedKeys();
				if (rs.next()) {
					idHoaDon = rs.getLong(1);
				}
			}
			kn.cn.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return idHoaDon; // Trả về ID (nếu = 0 là lỗi)
	}
	public boolean capNhatTrangThai(String soHoaDon, String trangThai) throws Exception {
		KetNoi kn = new KetNoi();
		kn.ketNoi();
		String sql = "UPDATE HoaDon SET TrangThai = ? WHERE SoHoaDon = ?";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		cmd.setString(1, trangThai);
		cmd.setString(2, soHoaDon);
		int kq = cmd.executeUpdate();
		kn.cn.close();
		return kq > 0;
	}

	public ArrayList<hoadon> getHoaDon() throws Exception {
		ArrayList<hoadon> ds = new ArrayList<>();
		KetNoi kn = new KetNoi();
		kn.ketNoi();

		String sql = "SELECT hd.MaHoaDon, hd.MaTK, hd.SoHoaDon, hd.TenPhim, hd.NgayChieu, hd.ThoiGian, "
				+ "hd.Phong, hd.Ghe, hd.LoaiVe, hd.BapNuoc, hd.TongTien, hd.NgayLap, "
				+ "hd.TrangThai, tk.HoTen AS TenKhachHang " + "FROM HoaDon hd JOIN TaiKhoan tk ON hd.MaTK = tk.MaTK";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();

		while (rs.next()) {
			int maHoaDon = rs.getInt("MaHoaDon");
			int maTK = rs.getInt("MaTK");
			String soHoaDon = rs.getString("SoHoaDon");
			String tenPhim = rs.getString("TenPhim");
			String ngayChieu = rs.getString("NgayChieu");
			String thoiGian = rs.getString("ThoiGian");
			String phong = rs.getString("Phong");
			String ghe = rs.getString("Ghe");
			String loaiVe = rs.getString("LoaiVe");
			String bapNuoc = rs.getString("BapNuoc");
			double tongTien = rs.getDouble("TongTien");
			String ngayLap = rs.getString("NgayLap");
			String tenKhachHang = rs.getString("TenKhachHang");
			String trangThai = rs.getString("TrangThai");
			ds.add(new hoadon(maHoaDon, maTK, soHoaDon, tenPhim, ngayChieu, thoiGian, phong, ghe, loaiVe, bapNuoc,
					tongTien, ngayLap, tenKhachHang, trangThai));
		}
		rs.close();
		kn.cn.close();
		return ds;
	}

	public boolean xoaHoaDon(String soHoaDon) throws Exception {
		try {
			KetNoi kn = new KetNoi();
			kn.ketNoi();

			String sql = "DELETE FROM HoaDon WHERE SoHoaDon = ?";
			PreparedStatement cmd = kn.cn.prepareStatement(sql);
			cmd.setString(1, soHoaDon);

			int kq = cmd.executeUpdate();
			kn.cn.close();
			return kq > 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	public ArrayList<hoadon> timKiemHoaDon(String keyword) throws Exception {
		ArrayList<hoadon> ds = new ArrayList<>();
		KetNoi kn = new KetNoi();
		kn.ketNoi();

		String sql = "SELECT hd.MaHoaDon, hd.MaTK, hd.SoHoaDon, hd.TenPhim, hd.NgayChieu, hd.ThoiGian, hd.Phong, hd.Ghe, hd.LoaiVe, hd.BapNuoc, hd.TongTien, hd.NgayLap, tk.HoTen AS TenKhachHang, hd.TrangThai FROM HoaDon hd JOIN TaiKhoan tk ON hd.MaTK = tk.MaTK WHERE hd.SoHoaDon LIKE ? OR tk.HoTen LIKE ? OR hd.TenPhim LIKE ?";
		PreparedStatement cmd = kn.cn.prepareStatement(sql);
		String key = "%" + keyword + "%";
		cmd.setString(1, key);
		cmd.setString(2, key);
		cmd.setString(3, key);

		ResultSet rs = cmd.executeQuery();
		while (rs.next()) {
			int maHoaDon = rs.getInt("MaHoaDon");
			int maTK = rs.getInt("MaTK");
			String soHoaDon = rs.getString("SoHoaDon");
			String tenPhim = rs.getString("TenPhim");
			String ngayChieu = rs.getString("NgayChieu");
			String thoiGian = rs.getString("ThoiGian");
			String phong = rs.getString("Phong");
			String ghe = rs.getString("Ghe");
			String loaiVe = rs.getString("LoaiVe");
			String bapNuoc = rs.getString("BapNuoc");
			double tongTien = rs.getDouble("TongTien");
			String ngayLap = rs.getString("NgayLap");
			String tenKhachHang = rs.getString("TenKhachHang");
			String trangThai = rs.getString("TrangThai");

			ds.add(new hoadon(maHoaDon, maTK, soHoaDon, tenPhim, ngayChieu, thoiGian, phong, ghe, loaiVe, bapNuoc,
					tongTien, ngayLap, tenKhachHang, trangThai));
		}
		rs.close();
		kn.cn.close();
		return ds;
	}
	public ArrayList<hoadon> getLichSuMuaHang(int maTK) {
        ArrayList<hoadon> ds = new ArrayList<>();
        try {
            KetNoi kn = new KetNoi();
            kn.ketNoi();
            String sql = "SELECT * FROM V_LichSu WHERE MaTK = ? ORDER BY MaHoaDon DESC"; // Sắp xếp mới nhất lên đầu
            PreparedStatement cmd = kn.cn.prepareStatement(sql);
            cmd.setInt(1, maTK);
            ResultSet rs = cmd.executeQuery();

            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

            while (rs.next()) {
                String tenPhim = rs.getString("TenPhim");
                String phong = rs.getString("PhongChieu");
                String ngayChieu = rs.getString("NgayChieu");
                String gio = rs.getString("GioChieu");
                String ghe = rs.getString("GheDaDat");
                String loaiVe = rs.getString("LoaiVe");
                String combo = rs.getString("ComboDaMua");
                // SỬA 1: Lấy kiểu double cho khớp với constructor
                double tongTien = rs.getDouble("TongTien"); 
                // SỬA 2: Lấy Timestamp để có cả giờ phút, sau đó format thành String
                java.sql.Timestamp ts = rs.getTimestamp("ThoiGianThanhToan");
                String ngayLap = "";
                if (ts != null) {
                    ngayLap = sdf.format(ts); // Chuyển Date thành String "dd/MM/yyyy HH:mm"
                }

                String trangThai = rs.getString("TrangThai");

                // Dòng này bây giờ sẽ hết lỗi vì thứ tự và kiểu dữ liệu đã khớp 100%
                ds.add(new hoadon(tenPhim, phong, ngayChieu, gio, ghe, loaiVe, combo, tongTien, ngayLap, trangThai));
            }
            rs.close();
            kn.cn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ds;
    }
	public ArrayList<hoadon> getHoaDonChuaXacThuc() {
	    ArrayList<hoadon> ds = new ArrayList<>();
	    try {
	        KetNoi kn = new KetNoi();
	        kn.ketNoi();
	        String sql = "SELECT * FROM V_HoaDon ORDER BY NgayLap DESC"; 
	        PreparedStatement cmd = kn.cn.prepareStatement(sql);
	        ResultSet rs = cmd.executeQuery();
	        while (rs.next()) {

	            int MaHoaDon = rs.getInt("MaHoaDon");
	            String Hoten = rs.getString("HoTen");
	            int SoLuong = rs.getInt("SoLuong");
	            long TongTien = rs.getLong("TongTien");
	            String NgayLap = rs.getString("NgayLap");
	            String TrangThai = rs.getString("TrangThai");
	            ds.add(new hoadon(MaHoaDon, Hoten, SoLuong, TongTien, NgayLap, TrangThai));
	        }
	        rs.close();
	        kn.cn.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return ds;
	}
	public int xacNhanHoaDon(String mahoadon) throws Exception {
        KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "UPDATE HoaDon SET TrangThai = N'Đã thanh toán' WHERE MaHoaDon = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, mahoadon);
        int kq = cmd.executeUpdate();
        cmd.close();
        kn.cn.close();
        return kq;
    }

}

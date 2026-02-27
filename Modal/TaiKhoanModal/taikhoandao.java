package TaiKhoanModal;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;

import ketnoiModal.KetNoi;
import mahoa.MaHoa;

public class taikhoandao {
	//Kiểm tra đăng nhập
    public taikhoan KtDangNhap(String TenDangNhap, String MatKhau) throws Exception {
        KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "SELECT * FROM TaiKhoan WHERE TenDangNhap=?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, TenDangNhap);
        ResultSet rs = cmd.executeQuery();
        taikhoan tk = null;
        if (rs.next()) {
            int MaTK = rs.getInt("MaTK");
            String HoTen = rs.getString("HoTen");
            String Email = rs.getString("Email");
            String matkhau = rs.getString("MatKhau");
            String VaiTro = rs.getString("VaiTro");
            java.sql.Date NgayDangKy = rs.getDate("NgayDangKy");
            
            String passMD5 = MaHoa.ecrypt(MatKhau);
            if(passMD5.equalsIgnoreCase(matkhau)) {
            	tk = new taikhoan(MaTK, TenDangNhap, HoTen, Email, MatKhau, VaiTro, NgayDangKy);
            }
        }
        rs.close();
        kn.cn.close();
        return tk;
    }
    // Thêm tài khoản mới (đăng ký)
    public int dangKy(String tenDangNhap, String hoTen, String email, String matKhau, String vaiTro) throws Exception {
        KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "INSERT INTO TaiKhoan (TenDangNhap, HoTen, Email, MatKhau, VaiTro) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, tenDangNhap);
        cmd.setString(2, hoTen);
        cmd.setString(3, email);
        cmd.setString(4, matKhau);
        cmd.setString(5, vaiTro);
        int kq = cmd.executeUpdate();
        kn.cn.close();
        return kq;
    }
    //Kiểm tra tài khoản trùng
    public boolean KiemTraTaiKhoan(String TenDangNhap) throws Exception{
    	KetNoi kn = new KetNoi();
    	kn.ketNoi();
    	String sql = "select count(*) from TaiKhoan where TenDangNhap = ?";
    	PreparedStatement cmd = kn.cn.prepareStatement(sql);
    	cmd.setString(1, TenDangNhap); 
    	ResultSet rs = cmd.executeQuery();
    	rs.next();
    	int count = rs.getInt(1);
    	kn.cn.close();
    	return count>0;
    }
    //Lấy danh sách tài khoản
    public ArrayList<taikhoan> getTaiKhoan() throws Exception{
    	ArrayList<taikhoan> ds = new ArrayList<taikhoan>();
    	KetNoi kn = new KetNoi();
    	kn.ketNoi();
    	String sql = "select * from TaiKhoan";
    	PreparedStatement cmd = kn.cn.prepareStatement(sql);
		ResultSet rs = cmd.executeQuery();
		while(rs.next()) {
			String MaTk = rs.getString("MaTk");
			String TenDangNhap = rs.getString("TenDangNhap");
			String HoTen = rs.getString("HoTen");
			String Email = rs.getString("Email");
			String MatKhau = rs.getString("MatKhau");
			String VaiTro = rs.getString("VaiTro");
			java.sql.Date NgayDangKy = rs.getDate("NgayDangKy");
			ds.add(new taikhoan(0, TenDangNhap, HoTen, Email, MatKhau, VaiTro, NgayDangKy));
		}
		rs.close();
		kn.cn.close();
		return ds;
    }
    //Xóa tài khoản
    public void XoaTaiKhoan(String TenDangNhap) throws Exception{
    	KetNoi kn = new KetNoi();
    	kn.ketNoi();
    	String sql = "delete from TaiKhoan where TenDangNhap = ?";
    	PreparedStatement cmd= kn.cn.prepareStatement(sql);
    	cmd.setString(1, TenDangNhap);
    	cmd.executeUpdate();
    	kn.cn.close();
    }
    //Cập nhật tài khoản
    public boolean CapNhatTaiKhoan(String TenDangNhap, String Hoten, String Email, String MatKhau, String VaiTro, java.sql.Date NgayDangKy) throws Exception {
    	KetNoi kn = new KetNoi();
    	try {
			kn.ketNoi();
			String sql = "UPDATE TaiKhoan SET HoTen = ?, Email = ?, MatKhau = ?, VaiTro = ?, NgayDangKy = ? WHERE TenDangNhap = ?";
			PreparedStatement cmd = kn.cn.prepareStatement(sql);
			cmd.setString(1, Hoten);
			cmd.setString(2, Email);
			cmd.setString(3, MatKhau);
			cmd.setString(4, VaiTro);
			cmd.setDate(5, NgayDangKy);
			cmd.setString(6, TenDangNhap);

			int kq = cmd.executeUpdate();
			kn.cn.close();
			return kq > 0;
		} catch (Exception e) {
			// TODO: handle exception
		}
		return false;
    }
    //Tìm tài khoản theo tên đăng nhập
    public taikhoan TimTaiKhoan(String TenDangNhap) throws Exception{
    	KetNoi kn = new KetNoi();
    	kn.ketNoi();
    	String sql = "select * from TaiKhoan where TenDangNhap = ?";
    	PreparedStatement cmd= kn.cn.prepareStatement(sql);
		cmd.setString(1, TenDangNhap);
		ResultSet rs= cmd.executeQuery();
		taikhoan tk = null;
		if(rs.next()) {
			String HoTen = rs.getString("HoTen");
			String Email = rs.getString("Email");
			String MatKhau = rs.getString("MatKhau");
			String VaiTro = rs.getString("VaiTro");
			java.sql.Date NgayDangKi = rs.getDate("NgayDangKy");
			tk = new taikhoan(0, TenDangNhap, HoTen, Email, MatKhau, VaiTro, NgayDangKi);
		}
		rs.close();
	    kn.cn.close();
	    return tk;
    }
    
    public void CapNhatMatKhau(String email, String matKhauMoi) throws Exception {
        KetNoi kn = new KetNoi();
        kn.ketNoi();
        // Cập nhật mật khẩu dựa vào Email
        String sql = "UPDATE TaiKhoan SET MatKhau = ? WHERE Email = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, matKhauMoi); // Lưu ý: matKhauMoi phải được mã hóa MD5 trước khi truyền vào
        cmd.setString(2, email);
        cmd.executeUpdate();
        kn.cn.close();
    }
    
    public boolean KiemTraEmail(String email) throws Exception {
        KetNoi kn = new KetNoi();
        kn.ketNoi();
        String sql = "SELECT COUNT(*) FROM TaiKhoan WHERE Email = ?";
        PreparedStatement cmd = kn.cn.prepareStatement(sql);
        cmd.setString(1, email);
        ResultSet rs = cmd.executeQuery();
        rs.next();
        int count = rs.getInt(1);
        rs.close();
        kn.cn.close();
        return count > 0;
    }
    
}

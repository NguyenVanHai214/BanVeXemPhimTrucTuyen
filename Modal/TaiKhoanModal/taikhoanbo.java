package TaiKhoanModal;

import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;

public class taikhoanbo {
    public taikhoandao tkdao = new taikhoandao();
    ArrayList<taikhoan> ds;
    

    // Kiểm tra đăng nhập
    public taikhoan KtDangNhap(String TenDangNhap, String MatKhau) throws Exception {
        return tkdao.KtDangNhap(TenDangNhap, MatKhau);
    }

    // Kiểm tra tài khoản trùng
    public boolean KtTaiKhoan(String TenDangNhap) throws Exception {
        return tkdao.KiemTraTaiKhoan(TenDangNhap);
    }

    // Thêm tài khoản mới
    public int dangKy(String tenDangNhap, String hoTen, String email, String matKhau, String vaiTro) throws Exception {
        return tkdao.dangKy(tenDangNhap, hoTen, email, matKhau, vaiTro);
    }
    
    public ArrayList<taikhoan> getTaiKhoan() throws Exception{
    	return tkdao.getTaiKhoan();
    }
    public void XoaTaiKhoan(String TenDangNhap) throws Exception{
    	tkdao.XoaTaiKhoan(TenDangNhap);
    }
    
    public boolean CapNhatTaiKhoan(String TenDangNhap, String Hoten, String Email, String MatKhau, String VaiTro, Date ngaydangki) throws Exception {
    	return tkdao.CapNhatTaiKhoan(TenDangNhap, Hoten, Email, MatKhau, VaiTro, ngaydangki);
    }
    //Tìm kiếm tài khoản
    public ArrayList<taikhoan> TimKiem(String key) throws Exception{
    	ds = getTaiKhoan();
    	ArrayList<taikhoan> tam = new ArrayList<taikhoan>();
    	for(taikhoan tk : ds)
    		if(tk.getTenDangNhap().toLowerCase().trim().contains(key.toLowerCase().trim()))
    			tam.add(tk);
    	return tam;
    }
    public void CapNhatMatKhau(String email, String matKhauMoi) throws Exception {
    	tkdao.CapNhatMatKhau(email, matKhauMoi);
    }
    public boolean KiemTraEmail(String email) throws Exception {
    	return tkdao.KiemTraEmail(email);
    }
}

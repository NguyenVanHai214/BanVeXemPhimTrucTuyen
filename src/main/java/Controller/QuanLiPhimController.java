package Controller;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import LoaiModal.loai;
import LoaiModal.loaibo;
import PhimModal.phim;
import PhimModal.phimbo;

/**
 * Servlet implementation class QuanLiPhimController
 */
@WebServlet("/QuanLiPhimController")
public class QuanLiPhimController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public QuanLiPhimController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			phimbo pbo = new phimbo();
			ArrayList<phim> dsPhim = pbo.getTatCaPhim();
			request.setAttribute("dsPhim", dsPhim);
			
			
			String thongbao = (String) request.getSession().getAttribute("thongbao");
			if (thongbao != null) {
			    request.setAttribute("thongbao", thongbao);
			    request.getSession().removeAttribute("thongbao");
			}
			RequestDispatcher rd = request.getRequestDispatcher("quanliPhim.jsp");
			rd.forward(request, response);
		} catch (Exception e) {
			// TODO: handle exception
		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
		response.setCharacterEncoding("utf-8");
		response.setContentType("text/html; charset=utf-8");
		phimbo pbo = new phimbo();
		
		//Xóa
		String putXoa = request.getParameter("putXoa");
		String Maphim = request.getParameter("maphim");
		if(putXoa != null && Maphim != null) {
	        try {
	            // BƯỚC 1: Lấy thông tin phim trước khi xóa để lấy tên ảnh
	            phim p = pbo.getPhimTheoMa(Maphim);
	            
	            if (p != null) {
	                String tenAnh = p.getAnh(); // Ví dụ: image/abc.jpg
	                
	                // BƯỚC 2: Kiểm tra và xóa ảnh trong thư mục
	                if (tenAnh != null && !tenAnh.trim().isEmpty()) {
	                    // Lấy đường dẫn gốc của ứng dụng
	                    String rootPath = request.getServletContext().getRealPath("");
	                    // Tạo đường dẫn file (Cần cẩn thận xử lý dấu / nếu tenAnh đã có sẵn "image/")
	                    String fullPath = rootPath + File.separator + tenAnh;
	                    
	                    File file = new File(fullPath);
	                    
	                    if (file.exists()) {
	                        file.delete();
	                        System.out.println("Đã xóa ảnh vật lý: " + fullPath);
	                    } else {
	                        System.out.println("Không tìm thấy ảnh để xóa hoặc đường dẫn sai: " + fullPath);
	                    }
	                }
	            }
	            // BƯỚC 3: Xóa dữ liệu trong Database
	            pbo.xoaPhim(Maphim);
	            request.getSession().setAttribute("thongbao", "Xóa phim và ảnh thành công!");
	            
	        } catch (Exception e) {
	            e.printStackTrace();
	            request.getSession().setAttribute("thongbao", "Xóa thất bại: " + e.getMessage());
	        }
	        response.sendRedirect("QuanLiPhimController");
	        return;
	    }
		
		//Thêm hoặc sửa
		String maphim = null, tenphim = null, thoiluong = null, daodien = null, dienvien= null, ngonngu = null, matheloai = null, quocgia = null, noidung = null, trangthai = null, anh = null, anhcu = null;
		Date ngaykhoichieu = null;
		String ngayKhoiChieuStr = null;
		boolean isUpdate = false;
		DiskFileItemFactory factory = new DiskFileItemFactory();
		DiskFileItemFactory fileItemFactory = new DiskFileItemFactory();
		ServletFileUpload upload = new ServletFileUpload(fileItemFactory);
		String dirUrl1 = request.getServletContext().getRealPath("") +  File.separator + "image";
		response.getWriter().println(dirUrl1);
		try {
			List<FileItem> fileItems = upload.parseRequest(request);//Lấy về các đối tượng gửi lên
			//duyệt qua các đối tượng gửi lên từ client gồm file và các control
			for (FileItem fileItem : fileItems) {
		 		if (!fileItem.isFormField()) {//Nếu ko phải các control=>upfile lên
				// xử lý file
					String nameimg = fileItem.getName();
					if (!nameimg.equals("")) {
					    //Lấy đường dẫn hiện tại, chủ ý xử lý trên dirUrl để có đường dẫn đúng
						String dirUrl = request.getServletContext().getRealPath("") +  File.separator + "image";
						File dir = new File(dirUrl);
						if (!dir.exists()) {//nếu ko có thư mục thì tạo ra
							dir.mkdir();
						}	
							anh = "image/" + nameimg;
						    String fileImg = dirUrl + File.separator + nameimg;
						    File file = new File(fileImg);//tạo file
						    try {
						    	fileItem.write(file);//lưu file
						        System.out.println("UPLOAD THÀNH CÔNG...!");
						        System.out.println("Đường dẫn lưu file là: "+dirUrl);
						 } catch (Exception e) {
						    e.printStackTrace();
						}
					}
				 }
				else//Neu la control
				{
					String thongtin=fileItem.getFieldName();
					if(thongtin.equals("maphim"))
						maphim = fileItem.getString("UTF-8");
					if(thongtin.equals("tenphim"))
						tenphim = fileItem.getString("UTF-8");
					if(thongtin.equals("thoiluong"))
			 			thoiluong = fileItem.getString("UTF-8");
			 		if(thongtin.equals("daodien"))
			 			daodien = fileItem.getString("UTF-8");
			 		if(thongtin.equals("dienvien"))
			 		    dienvien = fileItem.getString("UTF-8");
			 		if(thongtin.equals("ngaykhoichieu"))
			 			 ngayKhoiChieuStr = fileItem.getString("UTF-8");
				 	    if (ngayKhoiChieuStr != null && !ngayKhoiChieuStr.isEmpty()) {
				 	        // Chuyển chuỗi yyyy-MM-dd sang java.sql.Date
				 	        ngaykhoichieu = java.sql.Date.valueOf(ngayKhoiChieuStr);
				 	    }
			 		if(thongtin.equals("ngonngu"))
			 			ngonngu = fileItem.getString("UTF-8");
			 		if(thongtin.equals("matheloai"))
			 			matheloai = fileItem.getString("UTF-8");
			 		if(thongtin.equals("quocgia"))
			 			quocgia = fileItem.getString("UTF-8");
			 		if(thongtin.equals("noidung"))
			 			noidung = fileItem.getString("UTF-8");
			 		if(thongtin.equals("trangthai"))
			 			trangthai = fileItem.getString("UTF-8");
			 		if (thongtin.equals("anhcu"))
			 		    anhcu = fileItem.getString("UTF-8");
					}
		 		
				}
				if(matheloai != null) {
					phim p = null;
					loaibo lbo = new loaibo();
					loai check = null;
					try {
						check = lbo.getLoaiTheoMa(matheloai);
					} catch (Exception e) {
						e.printStackTrace();
					}
					try {
						p = pbo.getPhimTheoMa(maphim);
					} catch (Exception e) {
						e.printStackTrace();
					}
					// Xác định là update hay thêm mới
					if (p != null) {
					    isUpdate = true;
					} else {
					    isUpdate = false;
					}
					if(isUpdate) {
					    if (anh == null || anh.trim().isEmpty()) {
					        anh = anhcu;
					    }
					    pbo.CapNhatPhim(maphim, tenphim, thoiluong, daodien, dienvien, ngayKhoiChieuStr, ngonngu, anh, matheloai, quocgia, noidung, trangthai);
					    request.getSession().setAttribute("thongbao", "Cập nhật phim thành công!");
					}

					 else if (p == null && check != null) {
						boolean kq = pbo.themPhim(maphim, tenphim, thoiluong, daodien, dienvien, ngayKhoiChieuStr, ngonngu, anh, matheloai, quocgia, noidung, trangthai);
						if(kq) {
							request.getSession().setAttribute("thongbao", "Thêm phim thành công!");
						}
						else
                            request.getSession().setAttribute("thongbao", "Thêm phim thất bại!");
					}
				}

		        ArrayList<phim> dsPhim = pbo.getTatCaPhim();
		        request.setAttribute("dsPhim", dsPhim);
		        
				} catch (FileUploadException e) {
					e.printStackTrace();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		response.sendRedirect("QuanLiPhimController");
	}

}

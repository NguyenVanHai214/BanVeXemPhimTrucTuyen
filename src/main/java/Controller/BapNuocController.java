package Controller;

import java.io.File;
import java.io.IOException;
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

import BapNuocModal.bapnuoc;
import BapNuocModal.bapnuocbo;

/**
 * Servlet implementation class BapNuocController
 */
@WebServlet("/BapNuocController")
public class BapNuocController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BapNuocController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		bapnuocbo bnbo = new bapnuocbo();
		
	    try {
	        // Lấy danh sách
	        ArrayList<bapnuoc> dsBapNuoc = bnbo.getBapNuoc();
	        request.setAttribute("dsBapNuoc", dsBapNuoc);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    RequestDispatcher rd = request.getRequestDispatcher("BapNuoc.jsp");
	    rd.forward(request, response);
	}
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    request.setCharacterEncoding("utf-8");
	    response.setCharacterEncoding("utf-8");
	    bapnuocbo bnbo = new bapnuocbo();

	    //Xóa
	    String putXoa = request.getParameter("putXoa");
	    String MaComBo = request.getParameter("macombo");
	    if (putXoa != null && MaComBo != null) {
	        try {
	            bnbo.xoaBapNuoc(MaComBo);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        response.sendRedirect("BapNuocController");
	        return;
	    }

	    //Thêm hoặc sửa
	    String macombo = null, tencombo = null, mota = null, hinhanh = null, anhcu = null;
	    int gia = 0;
	    boolean isUpdate = false;

	    DiskFileItemFactory fileItemFactory = new DiskFileItemFactory();
	    ServletFileUpload upload = new ServletFileUpload(fileItemFactory);

	    try {
	        List<FileItem> fileItems = upload.parseRequest(request);
	        for (FileItem item : fileItems) {
	            if (item.isFormField()) {
	                String fieldName = item.getFieldName();
	                String value = item.getString("UTF-8");
	                if ("macombo".equals(fieldName)) {
	                    macombo = value;

	                } else if ("tencombo".equals(fieldName)) {
	                    tencombo = value;

	                } else if ("mota".equals(fieldName)) {
	                    mota = value;

	                } else if ("gia".equals(fieldName)) {
	                    if (!value.isEmpty()) {
	                        gia = Integer.parseInt(value);
	                    }

	                } else if ("anhcu".equals(fieldName)) {
	                	anhcu = value;

	                } else if ("putCapNhat".equals(fieldName)) {
	                    isUpdate = true;
	                }
	            } else {
	                String filename = item.getName();
	                if (filename != null && !filename.trim().isEmpty()) {
	                    String dirUrl = request.getServletContext().getRealPath("") + File.separator + "image";
	                    File dir = new File(dirUrl);
	                    if (!dir.exists()) dir.mkdir();

	                    hinhanh = "image/" + filename;
	                    File saveFile = new File(dirUrl + File.separator + filename);
	                    item.write(saveFile);
	                }
	            }
	        }

	        if (isUpdate) {
	            // Không upload mới → giữ ảnh cũ
	            if (hinhanh == null || hinhanh.trim().isEmpty()) {
	                hinhanh = anhcu;
	            }
	            bnbo.capNhatBapNuoc(macombo, tencombo, mota, gia, hinhanh);
	        } else {
	            if (hinhanh != null) {
	                bnbo.themBapNuoc(macombo, tencombo, mota, gia, hinhanh);
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    response.sendRedirect("BapNuocController");
	}

}

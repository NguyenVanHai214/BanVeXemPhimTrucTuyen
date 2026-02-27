package Controller;

import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import BannerModal.bannerbo;

/**
 * Servlet implementation class BannerController
 */
@WebServlet("/BannerController")
public class BannerController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public BannerController() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String putXoa = request.getParameter("putXoa");
		bannerbo bnbo = new bannerbo();
		if(putXoa !=null) {
			try {
				bnbo.XoaBanner(Long.parseLong(putXoa));
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			response.sendRedirect("BannerController");
            return;
		}
		try {
			request.setAttribute("ds", bnbo.getBanner());
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		request.getRequestDispatcher("Banner.jsp").forward(request, response);


	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("utf-8");
	    response.setCharacterEncoding("utf-8");

	    String anh = null;
	    DiskFileItemFactory fileItemFactory = new DiskFileItemFactory();
	    ServletFileUpload upload = new ServletFileUpload(fileItemFactory);

	    try {
	        List<FileItem> fileItems = upload.parseRequest(request);
	        for (FileItem fileItem : fileItems) {
	            if (!fileItem.isFormField()) {//Nếu ko phải các control=>upfile lên
	            	// xử lý file
	                String nameimg = fileItem.getName();
	                if (!nameimg.equals("")) {
	                    String dirUrl = request.getServletContext().getRealPath("") + File.separator + "image";
	                    File dir = new File(dirUrl);
	                    if (!dir.exists()) {//nếu ko có thư mục thì tạo ra
	                    	dir.mkdir();
	                    }
	                    anh = "image/" + nameimg;
	                    String fileImg = dirUrl + File.separator + nameimg;
	                    File file = new File(fileImg);
	                    fileItem.write(file);
	                }
	            }
	        }
	        if (anh != null) {
	            bannerbo bnbo = new bannerbo();
	            bnbo.ThemBanner(anh);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    response.sendRedirect("BannerController");
	}
	

}

package KhuyenMaiModal;

public class khuyenmai {
	private String id;
	private String Anh;

	public khuyenmai() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public khuyenmai(String id, String anh) {
		super();
		this.id = id;
		this.Anh = anh;
	}

	public String getAnh() {
		return Anh;
	}

	public void setAnh(String anh) {
		Anh = anh;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}
	
	
	
}

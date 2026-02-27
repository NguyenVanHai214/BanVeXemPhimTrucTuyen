package BannerModal;

public class banner {
    private long id;
    private String anh;

    public banner(long id, String anh) {
        this.id = id;
        this.anh = anh;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getAnh() {
        return anh;
    }

    public void setAnh(String anh) {
        this.anh = anh;
    }
}

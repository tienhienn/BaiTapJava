package QuanLyTaiLieu;

public class TaiLieu {
    private String maTaiLieu216;
    private String tenNXB216;
    private int soBanPH216;

    public TaiLieu(String maTaiLieu216, String tenNXB216, int soBanPH216) {
        this.maTaiLieu216 = maTaiLieu216;
        this.tenNXB216 = tenNXB216;
        this.soBanPH216 = soBanPH216;
    }

    public String getMaTaiLieu() {
        return maTaiLieu216;
    }

    public String getTenNXB() {
        return tenNXB216;
    }

    public int getSoBanPH() {
        return soBanPH216;
    }

    public void hienThiThongTin() {
        System.out.println("Mã TL: " + maTaiLieu216);
        System.out.println("NXB: "+tenNXB216);
        System.out.println("Số bản PH: "+soBanPH216);
    }
}
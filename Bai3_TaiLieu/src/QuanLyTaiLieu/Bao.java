package QuanLyTaiLieu;

public class Bao extends TaiLieu {
    private String ngayPH216;

    public Bao(String maTaiLieu216, String tenNXB216, int soBanPH216, String ngayPH216) {
        super(maTaiLieu216, tenNXB216, soBanPH216);
        this.ngayPH216 = ngayPH216;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Ngày PH: " + ngayPH216);
    }
}
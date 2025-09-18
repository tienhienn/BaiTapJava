package QuanLyTaiLieu;

public class Sach extends TaiLieu {
    private String tenTacGia216;
    private int soTrang216;

    public Sach(String maTaiLieu216, String tenNXB216, int soBanPH216, String tenTacGia216, int soTrang216) {
        super(maTaiLieu216, tenNXB216, soBanPH216);
        this.tenTacGia216 = tenTacGia216;
        this.soTrang216 = soTrang216;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Tác giả: " + tenTacGia216);
        System.out.println("Số trang: "+soTrang216);
    }
}

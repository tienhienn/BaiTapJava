package QuanLyCanBo;

public class CongNhan extends CanBo {
    private String bac216;

    public CongNhan() {}

    public CongNhan(String hoTen216, String ngaySinh216, String gioiTinh216, String diaChi216, String bac216) {
        super(hoTen216, ngaySinh216, gioiTinh216, diaChi216);
        this.bac216 = bac216;
    }

    public String getBac216() {
        return bac216;
    }

    public void setBac216(String bac216) {
        this.bac216 = bac216;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Bậc công nhân: " + bac216);
    }
}

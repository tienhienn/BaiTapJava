package QuanLyCanBo;

public class KySu extends CanBo {
    private String nganhDaoTao216;

    public KySu() {}

    public KySu(String hoTen216, String ngaySinh216, String gioiTinh216, String diaChi216, String nganhDaoTao216) {
        super(hoTen216, ngaySinh216, gioiTinh216, diaChi216);
        this.nganhDaoTao216 = nganhDaoTao216;
    }

    public String getNganhDaoTao216() {
        return nganhDaoTao216;
    }

    public void setNganhDaoTao216(String nganhDaoTao216) {
        this.nganhDaoTao216 = nganhDaoTao216;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Ngành đào tạo: " + nganhDaoTao216);
    }
}

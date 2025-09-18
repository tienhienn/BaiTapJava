package QuanLyCanBo;

public class CanBo {
    private String hoTen216;
    private String ngaySinh216;
    private String gioiTinh216;
    private String diaChi216;

    public CanBo() {}

    public CanBo(String hoTen216, String ngaySinh216, String gioiTinh216, String diaChi216) {
        this.hoTen216 = hoTen216;
        this.ngaySinh216 = ngaySinh216;
        this.gioiTinh216 = gioiTinh216;
        this.diaChi216 = diaChi216;
    }

    public String getHoTen216() {
        return hoTen216;
    }

    public void setHoTen216(String hoTen216) {
        this.hoTen216 = hoTen216;
    }
    public String getNgaySinh216() {
        return ngaySinh216;
    }
    public void setNgaySinh216(String ngaySinh216) {
        this.ngaySinh216 = ngaySinh216;
    }
    public String getGioiTinh216() {
        return gioiTinh216;
    }
    public void setGioiTinh216(String gioiTinh216) {
        this.gioiTinh216 = gioiTinh216;
    }
    public String getDiaChi216() {
        return diaChi216;
    }
    public void setDiaChi216(String diaChi216) {
        this.diaChi216 = diaChi216;
    }

    public void hienThi() {
        System.out.println("Họ tên: " + hoTen216);
        System.out.println("Ngày sinh: " + ngaySinh216);
        System.out.println("Giới tính: " + gioiTinh216);
        System.out.println("Địa chỉ: " + diaChi216);
    }
}

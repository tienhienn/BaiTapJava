public class Nguoi {
    private String hoTen216;
    private String ngaySinh216;
    private String cmnd216;

    public Nguoi(String hoTen216, String ngaySinh216, String cmnd216) {
        this.hoTen216 = hoTen216;
        this.ngaySinh216 = ngaySinh216;
        this.cmnd216 = cmnd216;
    }

    public String getCmnd216() {
        return cmnd216;
    }

    @Override
    public String toString() {
        return "Họ tên: " + hoTen216 +
                ", Ngày sinh: " + ngaySinh216 +
                ", CMND: " + cmnd216;
    }
}

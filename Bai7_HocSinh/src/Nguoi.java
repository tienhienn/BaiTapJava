public class Nguoi {
    private String hoTen216;
    private String ngaySinh216;
    private String queQuan216;

    public Nguoi(String hoTen216, String ngaySinh216, String queQuan216) {
        this.hoTen216 = hoTen216;
        this.ngaySinh216 = ngaySinh216;
        this.queQuan216 = queQuan216;
    }

    public String getNgaySinh216() {
        return ngaySinh216;
    }

    public String getQueQuan216() {
        return queQuan216;
    }

    @Override
    public String toString() {
        return "Họ tên: " + hoTen216 +
                ", Ngày sinh: " + ngaySinh216 +
                ", Quê quán: " + queQuan216;
    }
}

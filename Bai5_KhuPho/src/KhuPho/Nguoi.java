package KhuPho;

public class Nguoi {
    private String hoTen216;
    private int namSinh216;
    private String ngheNghiep216;

    public Nguoi(String hoTen216, int namSinh216, String ngheNghiep216) {
        this.hoTen216 = hoTen216;
        this.namSinh216 = namSinh216;
        this.ngheNghiep216 = ngheNghiep216;
    }

    public int getNamSinh216() {
        return namSinh216;
    }

    public void hienThi() {
        System.out.println("Họ tên: " + hoTen216 +
                           ", Năm sinh: " + namSinh216 +
                           ", Nghề nghiệp: " + ngheNghiep216);
    }
}

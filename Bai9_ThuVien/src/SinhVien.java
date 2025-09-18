import java.util.Scanner;

public class SinhVien {
    protected String hoTen216;
    protected String maSV216;
    protected String ngaySinh216;
    protected String lop216;

    public SinhVien() {
    }

    public SinhVien(String hoTen216, String maSV216, String ngaySinh216, String lop216) {
        this.hoTen216 = hoTen216;
        this.maSV216 = maSV216;
        this.ngaySinh216 = ngaySinh216;
        this.lop216 = lop216;
    }

    public void nhapThongTin(Scanner sc) {
        System.out.print("Nhap ho ten: ");
        this.hoTen216 = sc.nextLine();
        System.out.print("Nhap ma sinh vien: ");
        this.maSV216 = sc.nextLine();
        System.out.print("Nhap ngay sinh: ");
        this.ngaySinh216 = sc.nextLine();
        System.out.print("Nhap lop: ");
        this.lop216 = sc.nextLine();
    }

    public void hienThiThongTin() {
        System.out.println("Ho ten: " + this.hoTen216);
        System.out.println("Ngay sinh: " + this.ngaySinh216);
        System.out.println("Ma sinh vien: " + this.maSV216);
        System.out.println("Lop: " + this.lop216);
    }
}

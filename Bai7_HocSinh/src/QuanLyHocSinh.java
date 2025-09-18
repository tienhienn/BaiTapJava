import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyHocSinh {
    private ArrayList<HSHocSinh> dsHocSinh216 = new ArrayList<>();

    public void nhapHocSinh216() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng học sinh: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("== Nhập thông tin học sinh thứ " + (i + 1) + " ==");

            System.out.print("Họ tên: ");
            String hoTen = sc.nextLine();
            System.out.print("Ngày sinh (yyyy): ");
            String ngaySinh = sc.nextLine();
            System.out.print("Quê quán: ");
            String queQuan = sc.nextLine();
            Nguoi nguoi = new Nguoi(hoTen, ngaySinh, queQuan);

            System.out.print("Lớp: ");
            String lop = sc.nextLine();
            System.out.print("Khóa học: ");
            String khoaHoc = sc.nextLine();
            System.out.print("Kỳ học: ");
            String kyHoc = sc.nextLine();

            HSHocSinh hs = new HSHocSinh(nguoi, lop, khoaHoc, kyHoc);
            dsHocSinh216.add(hs);
        }
    }

    public void hienThi216() {
        if (dsHocSinh216.isEmpty()) {
            System.out.println("Không có học sinh nào.");
        } else {
            System.out.println("== Danh sách học sinh ==");
            for (HSHocSinh hs : dsHocSinh216) {
                System.out.println(hs);
            }
        }
    }
    public void timHocSinh1985ThaiNguyen216() {
        boolean timThay = false;
        for (HSHocSinh hs : dsHocSinh216) {
            if (hs.getNguoi216().getNgaySinh216().contains("1985") &&
                hs.getNguoi216().getQueQuan216().equalsIgnoreCase("Thái Nguyên")) {
                System.out.println(hs);
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Không có học sinh nào sinh năm 1985 và quê ở Thái Nguyên.");
        }
    }
    public void timHocSinhLop10A1216() {
        boolean timThay = false;
        for (HSHocSinh hs : dsHocSinh216) {
            if (hs.getLop216().equalsIgnoreCase("10A1")) {
                System.out.println(hs);
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Không có học sinh nào thuộc lớp 10A1.");
        }
    }
}

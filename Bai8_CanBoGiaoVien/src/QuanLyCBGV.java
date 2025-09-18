import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyCBGV {
    private ArrayList<CBGV> ds216 = new ArrayList<>();

    public void nhap216() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng cán bộ giáo viên: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("== Nhập thông tin CBGV thứ " + (i + 1) + " ==");

            System.out.print("Họ tên: ");
            String hoTen = sc.nextLine();
            System.out.print("Ngày sinh: ");
            String ngaySinh = sc.nextLine();
            System.out.print("Quê quán: ");
            String queQuan = sc.nextLine();
            Nguoi nguoi = new Nguoi(hoTen, ngaySinh, queQuan);

            System.out.print("Lương cứng: ");
            double luongCung = Double.parseDouble(sc.nextLine());
            System.out.print("Thưởng: ");
            double thuong = Double.parseDouble(sc.nextLine());
            System.out.print("Phạt: ");
            double phat = Double.parseDouble(sc.nextLine());

            CBGV cbgv = new CBGV(nguoi, luongCung, thuong, phat);
            ds216.add(cbgv);
        }
    }

    public void hienThi216() {
        if (ds216.isEmpty()) {
            System.out.println("Chưa có cán bộ giáo viên nào.");
        } else {
            System.out.println("== Danh sách cán bộ giáo viên ==");
            for (CBGV cbgv : ds216) {
                System.out.println(cbgv);
            }
        }
    }

    public void hienThiLuongTren8Tr216() {
        boolean timThay = false;
        for (CBGV cbgv : ds216) {
            if (cbgv.tinhLuongThucLinh216() >= 8000000) {
                System.out.println(cbgv);
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Không có cán bộ nào có lương thực lĩnh >= 8 triệu.");
        }
    }
}

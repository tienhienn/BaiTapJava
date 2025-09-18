import QuanLyTaiLieu.QuanLySach;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QuanLySach ql216 = new QuanLySach();
        Scanner sc216 = new Scanner(System.in);
        while (true) {
            System.out.println("===== MENU QUẢN LÝ TÀI LIỆU =====");
            System.out.println("1. Nhập tài liệu");
            System.out.println("2. Tìm theo loại (sách/báo/tạp chí)");
            System.out.println("3. Tìm theo mã tài liệu");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int chon216 = Integer.parseInt(sc216.nextLine());

            switch (chon216) {
                case 1:
                    ql216.nhapTaiLieu();
                    break;
                case 2:
                    System.out.print("Nhập loại cần tìm (sach/tapchi/bao): ");
                    String loai216 = sc216.nextLine();
                    ql216.timTheoLoai(loai216);
                    break;
                case 3:
                    System.out.print("Nhập mã tài liệu cần tìm: ");
                    String ma216 = sc216.nextLine();
                    ql216.timTheoMa(ma216);
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}

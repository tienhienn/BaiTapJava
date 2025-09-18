import ThiSinh.QuanLyThiSinh;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QuanLyThiSinh ql216 = new QuanLyThiSinh();
        Scanner sc216 = new Scanner(System.in);

        while (true) {
            System.out.println("===== MENU TUYỂN SINH =====");
            System.out.println("1. Nhập thí sinh");
            System.out.println("2. Hiển thị thông tin thí sinh theo SBD");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int chon216 = Integer.parseInt(sc216.nextLine());

            switch (chon216) {
                case 1:
                    ql216.nhapThiSinh();
                    break;
                case 2:
                    System.out.print("Nhập SBD cần tìm: ");
                    String sbd216 = sc216.nextLine();
                    ql216.hienThiThiSinh(sbd216);
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}

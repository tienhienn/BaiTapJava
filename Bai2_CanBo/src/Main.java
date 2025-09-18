import QuanLyCanBo.QLCB;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QLCB ql216 = new QLCB();
        Scanner sc216 = new Scanner(System.in);

        while (true) {
            System.out.println("===== MENU =====");
            System.out.println("1. Nhập cán bộ");
            System.out.println("2. Tìm kiếm theo họ tên");
            System.out.println("3. Hiển thị toàn bộ cán bộ");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int chon216 = Integer.parseInt(sc216.nextLine());

            switch (chon216) {
                case 1:
                    ql216.nhapCanBo();
                    break;
                case 2:
                    System.out.print("Nhập họ tên cần tìm: ");
                    String ten216 = sc216.nextLine();
                    ql216.timKiemTheoTen(ten216);
                    break;
                case 3:
                    ql216.hienThiTatCa();
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}

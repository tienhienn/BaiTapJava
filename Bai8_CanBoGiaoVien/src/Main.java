import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QuanLyCBGV ql216 = new QuanLyCBGV();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("===== MENU =====");
            System.out.println("1. Nhập danh sách cán bộ giáo viên");
            System.out.println("2. Hiển thị toàn bộ cán bộ giáo viên");
            System.out.println("3. Hiển thị cán bộ có lương >= 8 triệu");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    ql216.nhap216();
                    break;
                case 2:
                    ql216.hienThi216();
                    break;
                case 3:
                    ql216.hienThiLuongTren8Tr216();
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}

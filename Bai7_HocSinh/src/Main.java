import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QuanLyHocSinh qlhs216 = new QuanLyHocSinh();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("===== MENU =====");
            System.out.println("1. Nhập danh sách học sinh");
            System.out.println("2. Hiển thị toàn bộ học sinh");
            System.out.println("3. Tìm học sinh sinh năm 1985 và quê ở Thái Nguyên");
            System.out.println("4. Tìm học sinh lớp 10A1");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    qlhs216.nhapHocSinh216();
                    break;
                case 2:
                    qlhs216.hienThi216();
                    break;
                case 3:
                    qlhs216.timHocSinh1985ThaiNguyen216();
                    break;
                case 4:
                    qlhs216.timHocSinhLop10A1216();
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        KhachSan ks216 = new KhachSan();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("===== MENU =====");
            System.out.println("1. Nhập khách trọ");
            System.out.println("2. Hiển thị toàn bộ khách trọ");
            System.out.println("3. Xóa khách trọ theo CMND");
            System.out.println("4. Tính tiền khách trọ theo CMND");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1:
                    ks216.nhapKhachTro216();
                    break;
                case 2:
                    ks216.hienThi216();
                    break;
                case 3:
                    System.out.print("Nhập CMND khách cần xóa: ");
                    String cmndXoa = sc.nextLine();
                    ks216.xoaKhachTro216(cmndXoa);
                    break;
                case 4:
                    System.out.print("Nhập CMND khách cần tính tiền: ");
                    String cmndTien = sc.nextLine();
                    ks216.tinhTien216(cmndTien);
                    break;
                case 0:
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}

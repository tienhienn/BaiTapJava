package ThiSinh;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyThiSinh {
    private ArrayList<ThiSinh> ds216 = new ArrayList<>();
    private Scanner sc216 = new Scanner(System.in);

    public void nhapThiSinh() {
        System.out.print("Nhập số báo danh: ");
        String sbd216 = sc216.nextLine();
        System.out.print("Nhập họ tên: ");
        String hoTen216 = sc216.nextLine();
        System.out.print("Nhập địa chỉ: ");
        String diaChi216 = sc216.nextLine();
        System.out.print("Nhập diện ưu tiên: ");
        String uuTien216 = sc216.nextLine();

        System.out.print("Chọn khối (A/B/C): ");
        String khoi216 = sc216.nextLine().toUpperCase();

        ThiSinh ts216 = null;
        switch (khoi216) {
            case "A":
                ts216 = new ThiSinhKhoiA(sbd216, hoTen216, diaChi216, uuTien216);
                break;
            case "B":
                ts216 = new ThiSinhKhoiB(sbd216, hoTen216, diaChi216, uuTien216);
                break;
            case "C":
                ts216 = new ThiSinhKhoiC(sbd216, hoTen216, diaChi216, uuTien216);
                break;
            default:
                System.out.println("Khối không hợp lệ!");
        }

        if (ts216 != null) {
            ds216.add(ts216);
        }
    }

    public void hienThiThiSinh(String sbd216) {
        for (ThiSinh ts216 : ds216) {
            if (ts216.getSoBaoDanh216().equalsIgnoreCase(sbd216)) {
                ts216.hienThi();
                return;
            }
        }
        System.out.println("Không tìm thấy thí sinh có SBD: " + sbd216);
    }
}

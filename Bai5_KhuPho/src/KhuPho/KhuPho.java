package KhuPho;

import java.util.ArrayList;
import java.util.Scanner;
public class KhuPho {
    private ArrayList<HoDan> dsHoDan216 = new ArrayList<>();
    private Scanner sc216 = new Scanner(System.in);

    public void nhapHoDan() {
        System.out.print("Nhập số hộ dân: ");
        int n = Integer.parseInt(sc216.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("Nhập thông tin hộ dân thứ " + (i + 1));
            System.out.print("Số nhà: ");
            String soNha216 = sc216.nextLine();
            System.out.print("Số thành viên: ");
            int soThanhVien216 = Integer.parseInt(sc216.nextLine());

            HoDan ho216 = new HoDan(soThanhVien216, soNha216);

            for (int j = 0; j < soThanhVien216; j++) {
                System.out.println("  Nhập thành viên thứ " + (j + 1));
                System.out.print("  Họ tên: ");
                String hoTen216 = sc216.nextLine();
                System.out.print("  Năm sinh: ");
                int namSinh216 = Integer.parseInt(sc216.nextLine());
                System.out.print("  Nghề nghiệp: ");
                String ngheNghiep216 = sc216.nextLine();

                ho216.themNguoi216(new Nguoi(hoTen216, namSinh216, ngheNghiep216));
            }

            dsHoDan216.add(ho216);
        }
    }

    public void hienThiNguoi80Tuoi(int namHienTai216) {
        System.out.println("Các hộ có người 80 tuổi:");
        for (HoDan ho216 : dsHoDan216) {
            if (ho216.coNguoi80Tuoi(namHienTai216)) {
                ho216.hienThi();
            }
        }
    }
}

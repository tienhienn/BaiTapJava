package Main;

import Class.PhanSo;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc216 = new Scanner(System.in);

        System.out.print("Nhập tử số phân số 1: ");
        int tu1216 = sc216.nextInt();
        System.out.print("Nhập mẫu số phân số 1: ");
        int mau1216 = sc216.nextInt();
        PhanSo sp1216 = new PhanSo(tu1216, mau1216);

        System.out.print("Nhập tử số phân số 2: ");
        int tu2216 = sc216.nextInt();
        System.out.print("Nhập mẫu số phân số 2: ");
        int mau2216 = sc216.nextInt();
        PhanSo sp2216 = new PhanSo(tu2216, mau2216);
        System.out.println("Phân số 1: " + sp1216.hienThi());
        System.out.println("Phân số 2: " + sp2216.hienThi());
        PhanSo spTong216 = sp1216.cong(sp2216);
        System.out.println("Tổng: " + spTong216.hienThi());

        PhanSo spHieu216 = sp1216.tru(sp2216);
        System.out.println("Hiệu: " + spHieu216.hienThi());

        PhanSo spTich216 = sp1216.nhan(sp2216);
        System.out.println("Tích: " + spTich216.hienThi());

        PhanSo spThuong216 = sp1216.chia(sp2216);
        System.out.println("Thương: " + spThuong216.hienThi());

        System.out.println("sp1 tối giản? " + sp1216.laToiGian());
        System.out.println("sp2 tối giản? " + sp2216.laToiGian());

        sc216.close();
    }
}

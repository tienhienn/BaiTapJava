import KhuPho.KhuPho;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        KhuPho khu216 = new KhuPho();
        Scanner sc216 = new Scanner(System.in);

        khu216.nhapHoDan();

        System.out.print("Nhập năm hiện tại: ");
        int namHienTai216 = Integer.parseInt(sc216.nextLine());

        khu216.hienThiNguoi80Tuoi(namHienTai216);
    }
}

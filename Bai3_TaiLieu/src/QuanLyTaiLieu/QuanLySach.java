package QuanLyTaiLieu;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySach {
    private ArrayList<TaiLieu> dsTaiLieu216 = new ArrayList<>();
    private Scanner sc216 = new Scanner(System.in);

    public void nhapTaiLieu() {
        System.out.println("1. Sách | 2. Tạp chí | 3. Báo");
        int chon216 = Integer.parseInt(sc216.nextLine());
        System.out.print("Mã TL: ");
        String ma216 = sc216.nextLine();
        System.out.print("NXB: ");
        String nxb216 = sc216.nextLine();
        System.out.print("Số bản PH: ");
        int soban216 = Integer.parseInt(sc216.nextLine());

        switch (chon216) {
            case 1:
                System.out.print("Tác giả: ");
                String tg216 = sc216.nextLine();
                System.out.print("Số trang: ");
                int trang216 = Integer.parseInt(sc216.nextLine());
                dsTaiLieu216.add(new Sach(ma216, nxb216, soban216, tg216, trang216));
                break;
            case 2:
                System.out.print("Số PH: ");
                int soPH216 = Integer.parseInt(sc216.nextLine());
                System.out.print("Tháng PH: ");
                int thang216 = Integer.parseInt(sc216.nextLine());
                dsTaiLieu216.add(new TapChi(ma216, nxb216, soban216, soPH216, thang216));
                break;
            case 3:
                System.out.print("Ngày PH: ");
                String ngay216 = sc216.nextLine();
                dsTaiLieu216.add(new Bao(ma216, nxb216, soban216, ngay216));
                break;
        }
    }

    public void timTheoLoai(String loai216) {
        for (TaiLieu tl216 : dsTaiLieu216) {
            if ((loai216.equalsIgnoreCase("sach") && tl216 instanceof Sach)
                || (loai216.equalsIgnoreCase("tapchi") && tl216 instanceof TapChi)
                || (loai216.equalsIgnoreCase("bao") && tl216 instanceof Bao)) {
                tl216.hienThiThongTin();
            }
        }
    }

    public void timTheoMa(String ma216) {
        for (TaiLieu tl216 : dsTaiLieu216) {
            if (tl216.getMaTaiLieu().equalsIgnoreCase(ma216)) {
                tl216.hienThiThongTin();
            }
        }
    }
}
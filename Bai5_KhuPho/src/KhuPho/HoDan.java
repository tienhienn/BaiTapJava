package KhuPho;

import java.util.ArrayList;

public class HoDan {
    private int soThanhVien216;
    private String soNha216;
    private ArrayList<Nguoi> dsNguoi216 = new ArrayList<>();

    public HoDan(int soThanhVien216, String soNha216) {
        this.soThanhVien216 = soThanhVien216;
        this.soNha216 = soNha216;
    }

    public void themNguoi216(Nguoi n216) {
        dsNguoi216.add(n216);
    }

    public void hienThi() {
        System.out.println("Số nhà: " + soNha216 + ", Số thành viên: " + soThanhVien216);
        for (Nguoi n216 : dsNguoi216) {
            n216.hienThi();
        }
    }

    public boolean coNguoi80Tuoi(int namHienTai216) {
        for (Nguoi n216 : dsNguoi216) {
            if (namHienTai216 - n216.getNamSinh216() == 80) {
                return true;
            }
        }
        return false;
    }
}

package QuanLyCanBo;

import java.util.ArrayList;
import java.util.Scanner;

public class QLCB {
    private ArrayList<CanBo> danhSach216 = new ArrayList<>();
    private Scanner sc216 = new Scanner(System.in);

    public void nhapCanBo() {
        System.out.println("Chọn loại cán bộ: 1. Công nhân | 2. Kỹ sư | 3. Nhân viên");
        int chon216 = sc216.nextInt();
        sc216.nextLine();

        System.out.print("Nhập họ tên: ");
        String hoTen216 = sc216.nextLine();
        System.out.print("Nhập ngày sinh: ");
        String ngaySinh216 = sc216.nextLine();
        System.out.print("Nhập giới tính: ");
        String gioiTinh216 = sc216.nextLine();
        System.out.print("Nhập địa chỉ: ");
        String diaChi216 = sc216.nextLine();

        switch (chon216) {
            case 1:
                System.out.print("Nhập bậc công nhân: ");
                String bac216 = sc216.nextLine();
                danhSach216.add(new CongNhan(hoTen216, ngaySinh216, gioiTinh216, diaChi216, bac216));
                break;
            case 2:
                System.out.print("Nhập ngành đào tạo: ");
                String nganhDaoTao216 = sc216.nextLine();
                danhSach216.add(new KySu(hoTen216, ngaySinh216, gioiTinh216, diaChi216, nganhDaoTao216));
                break;
            case 3:
                System.out.print("Nhập công việc: ");
                String congViec216 = sc216.nextLine();
                danhSach216.add(new NhanVien(hoTen216, ngaySinh216, gioiTinh216, diaChi216, congViec216));
                break;
            default:
                System.out.println("Lựa chọn không hợp lệ!");
        }
    }

    public void timKiemTheoTen(String ten216) {
        boolean found216 = false;
        for (CanBo cb216 : danhSach216) {
            if (cb216.getHoTen216().equalsIgnoreCase(ten216)) {
                cb216.hienThi();
                found216 = true;
            }
        }
        if (!found216) {
            System.out.println("Không tìm thấy cán bộ có tên: " + ten216);
        }
    }

    public void hienThiTatCa() {
        for (CanBo cb : danhSach216) {
            cb.hienThi();
            System.out.println("---------------------");
        }
    }
}

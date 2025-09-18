import java.util.ArrayList;
import java.util.Scanner;

public class KhachSan {
    private ArrayList<KhachTro> dsKhachTro216 = new ArrayList<>();

    public void nhapKhachTro216() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng khách trọ: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("== Nhập thông tin khách trọ thứ " + (i + 1) + " ==");

            System.out.print("Họ tên: ");
            String hoTen = sc.nextLine();
            System.out.print("Ngày sinh: ");
            String ngaySinh = sc.nextLine();
            System.out.print("CMND: ");
            String cmnd = sc.nextLine();
            Nguoi nguoi = new Nguoi(hoTen, ngaySinh, cmnd);

            System.out.print("Số ngày trọ: ");
            int soNgay = Integer.parseInt(sc.nextLine());
            System.out.print("Loại phòng: ");
            String loaiPhong = sc.nextLine();
            System.out.print("Giá phòng/ngày: ");
            double giaPhong = Double.parseDouble(sc.nextLine());

            KhachTro kt = new KhachTro(nguoi, soNgay, loaiPhong, giaPhong);
            dsKhachTro216.add(kt);
        }
    }

    public void hienThi216() {
        if (dsKhachTro216.isEmpty()) {
            System.out.println("Không có khách nào trong khách sạn.");
        } else {
            System.out.println("== Danh sách khách trọ ==");
            for (KhachTro kt : dsKhachTro216) {
                System.out.println(kt);
            }
        }
    }

    public void xoaKhachTro216(String cmnd) {
        KhachTro xoa = null;
        for (KhachTro kt : dsKhachTro216) {
            if (kt.getNguoi216().getCmnd216().equals(cmnd)) {
                xoa = kt;
                break;
            }
        }
        if (xoa != null) {
            dsKhachTro216.remove(xoa);
            System.out.println("Đã xóa khách trọ có CMND " + cmnd);
        } else {
            System.out.println("Không tìm thấy khách trọ có CMND này.");
        }
    }

    public void tinhTien216(String cmnd) {
        for (KhachTro kt : dsKhachTro216) {
            if (kt.getNguoi216().getCmnd216().equals(cmnd)) {
                System.out.println("Khách hàng có CMND " + cmnd +
                        " phải trả: " + kt.tinhTien216() + " VND");
                return;
            }
        }
        System.out.println("Không tìm thấy khách trọ có CMND này.");
    }
}

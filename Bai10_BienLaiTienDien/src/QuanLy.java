import java.util.ArrayList;
import java.util.Scanner;

public class QuanLy {
    private ArrayList<BienLai> ds216 = new ArrayList<>(10);

    public QuanLy() {
    }

    public void themBienLai(BienLai bienLai) {
        this.ds216.add(bienLai);
    }

    public void nhapDanhSach(Scanner sc) {
        System.out.print("Nhap vao so luong bien lai: ");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("Nhap vao danh sach bien lai:");

        for (int i = 0; i < n; ++i) {
            System.out.println("Bien lai thu " + (i + 1) + " la:");
            BienLai bienLai = new BienLai();
            bienLai.nhapThongTin(sc);
            this.themBienLai(bienLai);
        }
    }

    public void hienThiDanhSach() {
        for (int i = 0; i < this.ds216.size(); ++i) {
            System.out.println("Bien lai thu " + (i + 1) + " la:");
            this.ds216.get(i).hienThiThongTin();
            System.out.println();
        }
    }
}

//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class QuanLy {
    private ArrayList<TheMuon> ds216 = new ArrayList(10);

    public QuanLy() {
    }

    public void themTheMuon(TheMuon theMuon) {
        this.ds216.add(theMuon);
    }

    public void nhapDanhSach(Scanner sc) {
        System.out.print("Nhap vao so luong the muon: ");
        int n = sc.nextInt();
        sc.nextLine();
        System.out.println("Nhap vao danh sach:");

        for(int i = 0; i < n; ++i) {
            System.out.println("Thue muon thu " + (i + 1) + " la:");
            TheMuon theMuon = new TheMuon();
            theMuon.nhapThongTin(sc);
            this.themTheMuon(theMuon);
        }

    }

    public void hienThiDanhSachTraCuoiThang() {
        Iterator var1 = this.ds216.iterator();

        while(true) {
            TheMuon the;
            do {
                if (!var1.hasNext()) {
                    return;
                }

                the = (TheMuon)var1.next();
            } while(the.getHanTra().getDate() != 31 && the.getHanTra().getDate() != 30);

            the.hienThiThongTin();
        }
    }
}

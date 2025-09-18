import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TheMuon extends SinhVien {
    private int soMuon216;
    private Date ngayMuon216;
    private Date hanTra216;
    private String soHieu216;

    public TheMuon() {
    }

    public TheMuon(int soMuon216, Date ngayMuon216, String soHieu216) {
        this.soMuon216 = soMuon216;
        this.ngayMuon216 = ngayMuon216;
        this.soHieu216 = soHieu216;
    }
    public void nhapThongTin(Scanner sc) {
        super.nhapThongTin(sc);
        System.out.print("Nhap so muon: ");
        this.soMuon216 = sc.nextInt();
        sc.nextLine();
        System.out.print("Nhap ngay muon: ");
        String strNgayMuon = sc.nextLine();
        this.ngayMuon216 = this.strToDate(strNgayMuon);
        String strNgayTra = "31-12-2020";
        this.hanTra216 = this.strToDate(strNgayTra);
        System.out.println("Nhap so hieu: ");
        this.soHieu216 = sc.nextLine();
    }
    private Date strToDate(String strNgayMuon) {
        Date date = null;
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

        try {
            date = sdf.parse(strNgayMuon);
        } catch (ParseException var5) {
            System.out.println("Loi dinh dang ngay thang!");
        }

        return date;
    }

    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("So phieu muon: " + this.soMuon216);
        System.out.println("Ngay muon: " + String.valueOf(this.ngayMuon216));
        System.out.println("Han tra: " + String.valueOf(this.hanTra216));
        System.out.println("So hieu: " + this.soHieu216);
    }

    public Date getHanTra() {
        return this.hanTra216;
    }
}

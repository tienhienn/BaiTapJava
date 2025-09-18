package QuanLyTaiLieu;

public class TapChi extends TaiLieu {
    private int soPhatHanh216;
    private int thangPH216;

    public TapChi(String maTaiLieu216, String tenNXB216, int soBanPH216, int soPhatHanh216, int thangPH216) {
        super(maTaiLieu216, tenNXB216, soBanPH216);
        this.soPhatHanh216 = soPhatHanh216;
        this.thangPH216 = thangPH216;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Số PH: " + soPhatHanh216);
        System.out.println("Tháng PH: "+thangPH216);
    }
}
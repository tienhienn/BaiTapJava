public class CBGV {
    private Nguoi thongTin216;
    private double luongCung216;
    private double thuong216;
    private double phat216;

    public CBGV(Nguoi thongTin216, double luongCung216, double thuong216, double phat216) {
        this.thongTin216 = thongTin216;
        this.luongCung216 = luongCung216;
        this.thuong216 = thuong216;
        this.phat216 = phat216;
    }

    public double tinhLuongThucLinh216() {
        return luongCung216 + thuong216 - phat216;
    }

    @Override
    public String toString() {
        return thongTin216.toString() +
                ", Lương cứng: " + luongCung216 +
                ", Thưởng: " + thuong216 +
                ", Phạt: " + phat216 +
                ", Lương thực lĩnh: " + tinhLuongThucLinh216();
    }
}

package Class;

public class PhanSo {
    private int tu216;
    private int mau216;

    public PhanSo() {
        this.tu216 = 0;
        this.mau216 = 1;
    }

    public PhanSo(int tu216, int mau216) {
        if (mau216 == 0) {
            throw new IllegalArgumentException("Mẫu số không được bằng 0");
        }
        this.tu216 = tu216;
        this.mau216 = mau216;
    }

    public String hienThi() {
        return tu216 + "/" + mau216;
    }

    private int uscln(int a216, int b216) {
        if (b216 == 0) return a216;
        return uscln(b216, a216 % b216);
    }

    public boolean laToiGian() {
        return uscln(Math.abs(tu216), Math.abs(mau216)) == 1;
    }

    public PhanSo toiGian() {
        int u216 = uscln(Math.abs(tu216), Math.abs(mau216));
        return new PhanSo(tu216 / u216, mau216 / u216);
    }

    public PhanSo cong(PhanSo ps216) {
        int tuMoi216 = this.tu216 * ps216.mau216 + ps216.tu216 * this.mau216;
        int mauMoi216 = this.mau216 * ps216.mau216;
        return new PhanSo(tuMoi216, mauMoi216).toiGian();
    }

    public PhanSo tru(PhanSo ps216) {
        int tuMoi216 = this.tu216 * ps216.mau216 - ps216.tu216 * this.mau216;
        int mauMoi216 = this.mau216 * ps216.mau216;
        return new PhanSo(tuMoi216, mauMoi216).toiGian();
    }

    public PhanSo nhan(PhanSo ps216) {
        int tuMoi216 = this.tu216 * ps216.tu216;
        int mauMoi216 = this.mau216 * ps216.mau216;
        return new PhanSo(tuMoi216, mauMoi216).toiGian();
    }

    public PhanSo chia(PhanSo ps216) {
        int tuMoi216 = this.tu216 * ps216.mau216;
        int mauMoi216 = this.mau216 * ps216.tu216;
        return new PhanSo(tuMoi216, mauMoi216).toiGian();
    }
}

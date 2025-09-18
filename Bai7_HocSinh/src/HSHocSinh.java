public class HSHocSinh {
    private Nguoi nguoi216;
    private String lop216;
    private String khoaHoc216;
    private String kyHoc216;

    public HSHocSinh(Nguoi nguoi216, String lop216, String khoaHoc216, String kyHoc216) {
        this.nguoi216 = nguoi216;
        this.lop216 = lop216;
        this.khoaHoc216 = khoaHoc216;
        this.kyHoc216 = kyHoc216;
    }

    public Nguoi getNguoi216() {
        return nguoi216;
    }

    public String getLop216() {
        return lop216;
    }

    @Override
    public String toString() {
        return nguoi216.toString() +
                ", Lớp: " + lop216 +
                ", Khóa học: " + khoaHoc216 +
                ", Kỳ học: " + kyHoc216;
    }
}

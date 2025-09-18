public class KhachTro {
    private Nguoi nguoi216;
    private int soNgayTro216;
    private String loaiPhong216;
    private double giaPhong216;

    public KhachTro(Nguoi nguoi216, int soNgayTro216, String loaiPhong216, double giaPhong216) {
        this.nguoi216 = nguoi216;
        this.soNgayTro216 = soNgayTro216;
        this.loaiPhong216 = loaiPhong216;
        this.giaPhong216 = giaPhong216;
    }

    public Nguoi getNguoi216() {
        return nguoi216;
    }

    public double tinhTien216() {
        return soNgayTro216 * giaPhong216;
    }

    @Override
    public String toString() {
        return nguoi216.toString() +
                ", Loại phòng: " + loaiPhong216 +
                ", Số ngày trọ: " + soNgayTro216 +
                ", Giá phòng/ngày: " + giaPhong216;
    }
}

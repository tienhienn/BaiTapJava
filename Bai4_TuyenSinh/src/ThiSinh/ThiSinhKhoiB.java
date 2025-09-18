package ThiSinh;

public class ThiSinhKhoiB extends ThiSinh {
    private final String mon216 = "Toán, Hóa, Sinh";

    public ThiSinhKhoiB(String soBaoDanh216, String hoTen216, String diaChi216, String uuTien216) {
        super(soBaoDanh216, hoTen216, diaChi216, uuTien216);
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Khối B - Môn thi: " + mon216);
    }
}

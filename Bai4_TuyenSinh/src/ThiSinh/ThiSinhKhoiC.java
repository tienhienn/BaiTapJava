package ThiSinh;

public class ThiSinhKhoiC extends ThiSinh {
    private final String mon216 = "Văn, Sử, Địa";

    public ThiSinhKhoiC(String soBaoDanh216, String hoTen216, String diaChi216, String uuTien216) {
        super(soBaoDanh216, hoTen216, diaChi216, uuTien216);
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Khối C - Môn thi: " + mon216);
    }
}

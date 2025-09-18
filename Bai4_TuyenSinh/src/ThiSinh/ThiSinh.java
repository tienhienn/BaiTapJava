package ThiSinh;

public class ThiSinh {
    protected String soBaoDanh216;
    protected String hoTen216;
    protected String diaChi216;
    protected String uuTien216;

    public ThiSinh(String soBaoDanh216, String hoTen216, String diaChi216, String uuTien216) {
        this.soBaoDanh216 = soBaoDanh216;
        this.hoTen216 = hoTen216;
        this.diaChi216 = diaChi216;
        this.uuTien216 = uuTien216;
    }

    public String getSoBaoDanh216() {
        return soBaoDanh216;
    }

    public void hienThi() {
        System.out.println("SBD: " + soBaoDanh216);
        System.out.println("Họ tên: "+hoTen216);
        System.out.println("Địa chỉ: "+diaChi216);
        System.out.println("Ưu tiên: "+uuTien216);
    }
}

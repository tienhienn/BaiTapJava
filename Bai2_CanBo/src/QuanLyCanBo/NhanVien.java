package QuanLyCanBo;

public class NhanVien extends CanBo {
    private String congViec216;

    public NhanVien() {}

    public NhanVien(String hoTen216, String ngaySinh216, String gioiTinh216, String diaChi216, String congViec216) {
        super(hoTen216, ngaySinh216, gioiTinh216, diaChi216);
        this.congViec216 = congViec216;
    }

    public String getCongViec216() {
        return congViec216;
    }

    public void setCongViec216(String congViec216) {
        this.congViec216 = congViec216;
    }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Công việc: " + congViec216);
    }
}

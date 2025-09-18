import java.util.Scanner;

public class KhachHang {
	protected String tenChuHo216;
	protected int soNha216;
	protected String maCongTo216;

	public KhachHang() {

	}

	public KhachHang(String tenChuHo216, int soNha216, String maCongTo216) {
		this.tenChuHo216 = tenChuHo216;
		this.soNha216 = soNha216;
		this.maCongTo216 = maCongTo216;
	}

	public void nhapThongTin(Scanner sc) {
		System.out.print("Nhap ten chu ho: ");
		tenChuHo216 = sc.nextLine();
		System.out.print("Nhap so nha: ");
		soNha216 = sc.nextInt();
		sc.nextLine();
		System.out.print("Nhap ma cong to: ");
		maCongTo216 = sc.nextLine();
	}

	public void hienThiThongTin() {
		System.out.println("Ten chu ho: " + tenChuHo216);
		System.out.println("So nha: " + soNha216);
		System.out.println("Ma cong to: " + maCongTo216);
	}
}

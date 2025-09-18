import java.util.Scanner;
public class BienLai extends KhachHang {
	private int chiSoMoi216;
	private int chiSoCu216;
	private double tien216;

	public BienLai() {}
	public BienLai(int chiSoMoi216, int chiSoCu216, double tien216) {
		this.chiSoMoi216 = chiSoMoi216;
		this.chiSoCu216 = chiSoCu216;
		this.tien216 = tien216;
	}
	public BienLai(String tenChuHo216, int chiSoMoi216, int chiSoCu216, double tien216) {
		this.tenChuHo216 = tenChuHo216;
		this.chiSoMoi216 = chiSoMoi216;
		this.chiSoCu216 = chiSoCu216;
		this.tien216 = tien216;
	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("Nhap chi so moi: ");
		chiSoMoi216 = sc.nextInt();
		sc.nextLine();
		System.out.print("Nhap chi so cu: ");
		chiSoCu216 = sc.nextInt();
		sc.nextLine();
		tien216 = (chiSoMoi216 - chiSoCu216) * 750;
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("Chi so moi: " + chiSoMoi216);
		System.out.println("Chi so cu: " + chiSoCu216);
		System.out.println("Tien: " + tien216);
	}
}

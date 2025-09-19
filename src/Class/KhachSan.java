package Class;

import java.util.Scanner;

public class KhachSan extends Nguoi {
    private int soNgayTro241;
    private double giaPhong241;

    public KhachSan() {
        super();
    }

    public void nhap(Scanner sc) {
        super.nhap(sc);

        System.out.print("Nhap so ngay tro: ");
        soNgayTro241 = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap gia phong 1 ngay: ");
        giaPhong241 = Double.parseDouble(sc.nextLine());
    }

    public void hienThi() {
        super.hienThi();
        System.out.println("So ngay tro: " + soNgayTro241);
        System.out.println("Gia phong: " + giaPhong241);
    }

    public double tinhTien() {
        return soNgayTro241 * giaPhong241;
    }
}



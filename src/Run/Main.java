package Run;

import java.util.Scanner;

import Class.QuanLyKhachSan;

public class Main {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		    QuanLyKhachSan ql = new QuanLyKhachSan();

		    while (true) {
		        System.out.println("\n--- MENU ---");
		        System.out.println("1. Nhap danh sach khach");
		        System.out.println("2. Xoa khach theo CMND");
		        System.out.println("3. Tinh tien khach tra phong ");
		        System.out.println("0. Thoat");
		        System.out.print("Chon: ");
		        int chon = Integer.parseInt(sc.nextLine());

		        switch (chon) {
		            case 1:
		                ql.nhapDS(sc);
		                ql.hienThiDS();
		                break;
		           
		            case 2:
		                System.out.print("Nhap CMND khach can xoa: ");
		                String cmndXoa = sc.nextLine();
		                ql.xoaKhach(cmndXoa);
		                ql.hienThiDS();
		                break;
		            case 3:
		                System.out.print("Nhap CMND khach can tinh tien: ");
		                String cmndTinh = sc.nextLine();
		                ql.tinhTienKhach(cmndTinh);
		                break;
		            case 0:
		                System.out.println("Thoat");
		                sc.close();
		                return;
		            default:
		                System.out.println("Lua chon khong hop le!");
		        }
		    }
		}
	}


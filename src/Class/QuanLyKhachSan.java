package Class;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
public class QuanLyKhachSan {
    private ArrayList<KhachSan> dsKhach;
    public QuanLyKhachSan() {
        dsKhach = new ArrayList<>();
    }
    public void nhapDS(Scanner sc) {
        System.out.print("Nhap so khach tro: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin khach thu " + (i + 1));
            KhachSan ks = new KhachSan();
            ks.nhap(sc);
            dsKhach.add(ks);
        }
    }
    public void hienThiDS() {
        System.out.println("Danh sach khach tro");
        for (KhachSan ks : dsKhach) {
            ks.hienThi();        
        }
    }
    public void xoaKhach(String cmnd) {
        Iterator<KhachSan> it = dsKhach.iterator();
        boolean timThay = false;
        while (it.hasNext()) {
            KhachSan ks = it.next();
            if (ks.getCmnd().equals(cmnd)) {
                it.remove();
                timThay = true;
                System.out.println("Da xoa khach co CMND: " + cmnd);
                break;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay khach co CMND: " + cmnd);
        }
    }
    public void tinhTienKhach(String cmnd) {
        for (KhachSan ks : dsKhach) {
            if (ks.getCmnd().equals(cmnd)) {
                System.out.println("So tien: " + ks.tinhTien());
                return;
            }
        }
        System.out.println("Khong tim thay khach co CMND: " + cmnd);
    }
  }

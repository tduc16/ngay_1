package org.example;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Sinh_vien> danhSach = new ArrayList<>();
        int chon;
        do {
            System.out.println("1. Them sv");
            System.out.println("2. Xoa sv");
            System.out.println("3. Tim sv theo ten");
            System.out.println("4. In danh sach sv");
            System.out.println("5. Loc sv co diem tren 5");
            System.out.println("0. Thoat");
            System.out.print("Nhap lua chon: ");
            String input = sc.nextLine();
            if (input.isEmpty()) {
                System.out.println("nhap lua chon");
                chon = -1;
                continue;
            }
            try {
                chon = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Lua chon phai la mot so!");
                chon = -1;
                continue;
            }
            switch (chon) {
                case 1:
                    System.out.print("Nhap ma sv: ");
                    String ma = sc.nextLine();
                    System.out.print("Nhap ten sv: ");
                    String ten = sc.nextLine();
                    System.out.print("Nhap lop: ");
                    String lop = sc.nextLine();
                    System.out.print("Nhap dia chi: ");
                    String diaChi = sc.nextLine();
                    System.out.print("Nhap tuoi: ");
                    String tuoi = sc.nextLine();
                    System.out.print("Nhap diem: ");
                    double diem = Double.parseDouble(sc.nextLine());
                    Sinh_vien sv = new Sinh_vien(ten, lop, ma, diaChi, tuoi, diem);
                    danhSach.add(sv);
                    System.out.println("Them thanh cong");
                    break;
                case 2:
                    System.out.print("Nhap ma sv xoa: ");
                    String maXoa = sc.nextLine();
                    boolean daXoa = false;
                    for (int i = 0; i < danhSach.size(); i++) {
                        if (danhSach.get(i).getMa_sv().equals(maXoa)) {
                            danhSach.remove(i);
                            daXoa = true;
                            System.out.println("Xoa thanh cong");
                            break;
                        }
                    }
                    if (!daXoa) {
                        System.out.println("Khong tim thay sv!");
                    }
                    break;
                case 3:
                    System.out.print("Nhap ten sv: ");
                    String tenTim = sc.nextLine();

                    boolean timThay = false;

                    for (Sinh_vien s : danhSach) {
                        if (s.getTen_sinh_vien().equalsIgnoreCase(tenTim)) {
                            s.hienThi();
                            timThay = true;
                        }
                    }
                    if (!timThay) {
                        System.out.println("Khong tim thay sv");
                    }
                    break;

                case 4:
                    if (danhSach.isEmpty()) {
                        System.out.println("Danh sach trong");
                    } else {
                        for (Sinh_vien s : danhSach) {
                            s.hienThi();
                        }
                    }
                    break;
                case 5:
                    System.out.println("Danh sach sinh vien co diem tren 5:");

                    danhSach.stream()
                            .filter(s -> s.getDiem() > 5)
                            .forEach(s -> s.hienThi());
                    break;
                case 0:
                    System.out.println("Thoat chuong trinh");
                    break;

                default:
                    System.out.println("Lua chon loi");
            }
        } while (chon != 0);
        sc.close();
    }
}
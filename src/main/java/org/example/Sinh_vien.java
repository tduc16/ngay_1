package org.example;

public class Sinh_vien {
    private String ten_sinh_vien;
    private String lop;
    private String ma_sv;
    private String dia_chi;
    private String tuoi;
    private double diem;

    public Sinh_vien(String ten_sinh_vien, String lop, String ma_sv, String dia_chi, String tuoi, double diem) {
        this.ten_sinh_vien = ten_sinh_vien;
        this.lop = lop;
        this.ma_sv = ma_sv;
        this.dia_chi = dia_chi;
        this.tuoi = tuoi;
        this.diem = diem;
    }
    public String getTen_sinh_vien() {
        return ten_sinh_vien;
    }
    public String getMa_sv() {
        return ma_sv;
    }
    public double getDiem() {
        return diem;
    }
    public void hienThi() {
        System.out.println("Ma sv: " + ma_sv);
        System.out.println("Ten sv: " + ten_sinh_vien);
        System.out.println("Lop: " + lop);
        System.out.println("Dia chi: " + dia_chi);
        System.out.println("Tuoi: " + tuoi);
        System.out.println("Diem: " + diem);
    }
}
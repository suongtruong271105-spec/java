/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
public class SinhVien {
     private String hoTen;
    private DiemHP hp1, hp2;

    public SinhVien(String hoTen, DiemHP hp1, DiemHP hp2) {
        this.hoTen = hoTen;
        this.hp1 = hp1;
        this.hp2 = hp2;
    }

    public double tinhDTB() {
        double diemHP1 = hp1.tinhDiem();
        double diemHP2 = hp2.tinhDiem();
        int soTC1 = hp1.laySoTinChi();
        int soTC2 = hp2.laySoTinChi();
        return (diemHP1 * soTC1 + diemHP2 * soTC2) / (soTC1 + soTC2);
    }

    public void inThongTin() {
        System.out.printf("Họ tên: %s%n", hoTen);
        System.out.printf("Học phần 1: %s, Điểm: %.2f%n", hp1.layTenHP(), hp1.tinhDiem());
        System.out.printf("Học phần 2: %s, Điểm: %.2f%n", hp2.layTenHP(), hp2.tinhDiem());
        System.out.printf("Điểm trung bình: %.2f%n", tinhDTB());
        System.out.println();
    }
}



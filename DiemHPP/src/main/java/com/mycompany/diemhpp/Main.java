/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.diemhpp;

/**
 *
 * @author admin
 */
abstract class DiemHP {
    protected String tenHP;
    protected int soTinChi;

    public DiemHP(String tenHP, int soTinChi) {
        this.tenHP = tenHP;
        this.soTinChi = soTinChi;
    }

    public String layTenHP() {
        return tenHP;
    }

    public int laySoTinChi() {
        return soTinChi;
    }

    public abstract double tinhDiem();
}
class HPLyThuyet extends DiemHP {
    private int chuyenCan;
    private int giuaKy;
    private int cuoiKy;

    public HPLyThuyet(String tenHP, int soTinChi, int chuyenCan, int giuaKy, int cuoiKy) {
        super(tenHP, soTinChi);
        this.chuyenCan = chuyenCan;
        this.giuaKy = giuaKy;
        this.cuoiKy = cuoiKy;
    }

    @Override
    public double tinhDiem() {
        return chuyenCan * 0.1 + giuaKy * 0.2 + cuoiKy * 0.7;
    }
}

class HPThucHanh extends DiemHP {
    private double db1, db2, db3;

    public HPThucHanh(String tenHP, int soTinChi, double db1, double db2, double db3) {
        super(tenHP, soTinChi);
        this.db1 = db1;
        this.db2 = db2;
        this.db3 = db3;
    }

    @Override
    public double tinhDiem() {
        return (db1 + db2 + db3) / 3;
    }
}

class SinhVien {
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

public class Main {
    public static void main(String[] args) {
        // Khởi tạo các học phần
        HPLyThuyet hpLyThuyet1 = new HPLyThuyet("Toán cao cấp", 3, 8, 7, 9);
        HPThucHanh hpThucHanh1 = new HPThucHanh("Thực hành lập trình", 2, 9.0, 8.5, 7.0);

        HPLyThuyet hpLyThuyet2 = new HPLyThuyet("Hóa học đại cương", 3, 6, 8, 7);
        HPThucHanh hpThucHanh2 = new HPThucHanh("Thực hành hóa học", 2, 7.5, 8.0, 9.0);

        HPLyThuyet hpLyThuyet3 = new HPLyThuyet("Vật lý đại cương", 3, 9, 8, 10);
        HPThucHanh hpThucHanh3 = new HPThucHanh("Thực hành vật lý", 2, 8.0, 7.5, 9.5);

        // Tạo mảng sinh viên
        SinhVien[] sinhViens = new SinhVien[3];
        sinhViens[0] = new SinhVien("Nguyễn Văn A", hpLyThuyet1, hpThucHanh1);
        sinhViens[1] = new SinhVien("Trần Thị B", hpLyThuyet2, hpThucHanh2);
        sinhViens[2] = new SinhVien("Lê Văn C", hpLyThuyet3, hpThucHanh3);

        // In thông tin sinh viên
        for (SinhVien sv : sinhViens) {
            sv.inThongTin();
        }
    }
}
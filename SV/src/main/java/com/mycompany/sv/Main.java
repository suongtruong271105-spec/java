/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sv;
import java.util.Date;
import java.util.Calendar;
import java.util.Arrays;

/**
 *
 * @author admin
 */
 class SV {
 private  String hoTen;
    private  Date  ngaySinh;
    private double dtb;
    public SV(String ht,Date ns,double d ){
        this.hoTen=ht;
        this.ngaySinh=ns;
        this.dtb=d;
    }
    public String layHoTen(){
        return hoTen;
    }
    public void ganHoTen(String hoTen){
        this.hoTen=hoTen;
    }
    public Date layNgaySinh(){
        return ngaySinh;
    }
    public void ganNgaySinh(){
        this.ngaySinh=ngaySinh;
    }
    public double layDTB(){
        return dtb;
    }
    public void ganDTB(double par){
        this.dtb=dtb;
    }
    public void hienThi(){
        System.out.print(hoTen+" "+ngaySinh+" "+dtb);
    }
    public String layHo(){
         String[] parts = hoTen.split(" ");
        return parts[0];
    }
    public String layTen() {
        String[] parts = hoTen.split(" ");
        return parts[parts.length - 1];
    }
     public String layDem() {
        String[] parts = hoTen.split(" ");
        if (parts.length > 2) {
            StringBuilder dem = new StringBuilder();
            for (int i = 1; i < parts.length - 1; i++) {
                dem.append(parts[i]).append(" ");
            }
            return dem.toString().trim();
        }
        return "";
    }
      public int layTuoi() {
        Calendar now = Calendar.getInstance();
        int currentYear = now.get(Calendar.YEAR);
        Calendar birthDate = Calendar.getInstance();
        birthDate.setTime(ngaySinh);
        return currentYear - birthDate.get(Calendar.YEAR);
    }
      public String layXepLoai() {
        if (dtb >= 8) return "Giỏi";
        else if (dtb >= 7) return "Khá";
        else if (dtb >= 5) return "Trung bình";
        else return "Yếu";
        
    }
    public boolean lonHon(SV other){
        return this.layTuoi()> other.layTuoi();
    }
    public boolean gioiHon(SV other) {
        return this.dtb > other.layDTB();
    }
      public boolean giongNhau(SV other) {
        return this.hoTen.equalsIgnoreCase(other.hoTen) && this.ngaySinh.equals(other.ngaySinh);
    }
    public void chuanHoTen() {
        String[] parts = hoTen.trim().split("\\s+");
        for (int i = 0; i < parts.length; i++) {
            parts[i] = parts[i].substring(0, 1).toUpperCase() + parts[i].substring(1).toLowerCase();
        }
        hoTen = String.join(" ", parts);
    }
}
 class DSSV {
    private final SV[] svArray;
    private int soSV;
    public DSSV(int capacity) {
        svArray = new SV[capacity];
        soSV = 0;
    }

    public void them(SV sv) {
        if (soSV < svArray.length) {
            svArray[soSV++] = sv;
        }
    }

    public SV laySV(int index) {
        if (index < soSV) return svArray[index];
        return null;
    }

    public void hienThi() {
        for (int i = 0; i < soSV; i++) {
            svArray[i].hienThi();
        }
    }

    public void sapHoten() {
        Arrays.sort(svArray, 0, soSV, (a, b) -> {
            String s1 = a.layTen() + " " + a.layHo() + " " + a.layDem();
            String s2 = b.layTen() + " " + b.layHo() + " " + b.layDem();
            return s1.compareTo(s2);
        });
    }

    public void lietKeXepLoai(String xepLoai) {
        for (SV sv : svArray) {
            if (sv != null && sv.layXepLoai().equals(xepLoai)) {
                sv.hienThi();
            }
        }
    }

    public SV timTen(String ten) {
        for (SV sv : svArray) {
            if (sv != null && sv.layTen().equalsIgnoreCase(ten)) {
                return sv;
            }
        }
        return null;
    }

    public void xoa(String ten) {
        for (int i = 0; i < soSV; i++) {
            if (svArray[i].layTen().equalsIgnoreCase(ten)) {
                for (int j = i; j < soSV - 1; j++) {
                    svArray[j] = svArray[j + 1];
                }
                svArray[--soSV] = null; 
                break;
            }
        }
    }

    public double tinhTuoiTrungBinh() {
        double tongTuoi = 0;
        for (SV sv : svArray) {
            if (sv != null) {
                tongTuoi += sv.layTuoi();
            }
        }
        return soSV > 0 ? tongTuoi / soSV : 0;
    }

    public void tangDTBChoSVTruoc1980(double tang) {
        for (int i = 0; i < soSV; i++) {
            Calendar birthDate = Calendar.getInstance();
            birthDate.setTime(svArray[i].layNgaySinh());
            if (birthDate.get(Calendar.YEAR) < 1980) {
                svArray[i].ganDTB(svArray[i].layDTB() + 0.5);
            }
        }
    }
    
     public void chuanHoTen() {
        for (SV sv : svArray) {
            if (sv != null) {
                sv.chuanHoTen();
            }
        }
    }
      public void trungSV() {
        for (int i = 0; i < soSV; i++) {
            for (int j = i + 1; j < soSV; j++) {
                if (svArray[i].giongNhau(svArray[j])) {
                    System.out.println("Sinh viên trùng nhau: ");
                    svArray[i].hienThi();
                }
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        DSSV dssv = new DSSV(5);
       
        dssv.them(new SV("Nguyen Van A", new Date(80, 1, 1), 8.5));
        dssv.them(new SV("Tran Thi B", new Date(85, 5, 15), 7.5));
        dssv.them(new SV("Le Van C", new Date(75, 3, 10), 6.0));
        dssv.them(new SV("Hoang Van D", new Date(90, 7, 20), 9.0));
        dssv.them(new SV("Nguyen Huu Hoa", new Date(82, 8, 5), 4.5));

        // Sắp xếp danh sách theo họ tên
        dssv.sapHoten();

        // Liệt kê sinh viên giỏi
        System.out.println("Danh sách sinh viên giỏi:");
        dssv.lietKeXepLoai("Giỏi");

        // Tìm sinh viên tên Nam
        SV svNam = dssv.timTen("Nam");
        if (svNam != null) {
            System.out.println("Tìm thấy sinh viên tên Nam:");
            svNam.hienThi();
        } else {
            System.out.println("Không tìm thấy sinh viên tên Nam.");
        }

        // Xóa sinh viên đầu tiên tên Hòa
        dssv.xoa("Hoa");

        // Tính tuổi trung bình
        double tuoiTrungBinh = dssv.tinhTuoiTrungBinh();
        System.out.println("Tuổi trung bình: " + tuoiTrungBinh);

        // Tăng DTB lên 0.5 cho những SV sinh trước năm 1980
        dssv.tangDTBChoSVTruoc1980(0.5);
        System.out.println("Danh sách sinh viên trùng nhau:");
        dssv.trungSV();
    
    }
}

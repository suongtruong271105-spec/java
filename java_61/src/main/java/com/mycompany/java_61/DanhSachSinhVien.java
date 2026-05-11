/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.java_61;

import java.util.ArrayList;

/**
 *
 * @author admin
 */
public class DanhSachSinhVien {
    private ArrayList<SinhVien> danhsach;

    public DanhSachSinhVien() {
        this.danhsach = new ArrayList<SinhVien>();
    }

    public DanhSachSinhVien(ArrayList<SinhVien> danhsach) {
        this.danhsach = danhsach;
    }
    public void themSV(SinhVien sv){
        this.danhsach.add(sv);
    }
    public void inDanhSach(){
        for (SinhVien sinhVien : danhsach) {
            System.out.println(sinhVien);
        }
    }
    
}

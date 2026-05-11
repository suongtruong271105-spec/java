/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

/**
 *
 * @author admin
 */
public class SinhVien {
    private String hoTen;
    private Diemhp hp1,hp2;

    public SinhVien(String hoTen, Diemhp hp1, Diemhp hp2) {
        this.hoTen = hoTen;
        this.hp1 = hp1;
        this.hp2 = hp2;
    }

    
    public double tinhDTB(){
        double diemHP1=hp1.tinhDiem();
        double diemHP2=hp2.tinhDiem();
        int soTC1=hp1.laySotc();
        int soTC2=hp2.laySotc();
        return (diemHP1*soTC1+diemHP2*soTC2)/(soTC1+soTC2);
    }
    public void intt(){
        System.out.println("ten:"+hoTen);
        System.out.println("diem hp li thuyet"+hp1.tinhDiem());
        System.out.println("diem hp thuc hanh"+hp2.tinhDiem());
        System.out.println("diem tb"+tinhDTB());
    }
}

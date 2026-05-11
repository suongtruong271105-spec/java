 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.java_61;
import java.util.Scanner;

/**
 *
 * @author admin
 */
public class test {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        DanhSachSinhVien dssv =new DanhSachSinhVien();
        int luachon=0;
        do{
            System.out.println("lua chon:");
            System.out.println("1.them sv"+"2.in dssv"+"3.kiem tra");
             luachon=sc.nextInt();
             sc.nextLine();
        if(luachon==1){
            System.out.println("nhap msv");
            String msv =sc.nextLine();
            System.out.println("nhap ten");
            String ten=sc.nextLine();
            System.out.println("nhap diem");
            double diem=sc.nextDouble();
            SinhVien sv =new SinhVien(msv, ten, luachon);
            dssv.themSV(sv);
        }else if(luachon==2){
             dssv.inDanhSach();
        }else if(luachon==3){
            System.out.println("");
        }
    }while(luachon!=0);
}
}


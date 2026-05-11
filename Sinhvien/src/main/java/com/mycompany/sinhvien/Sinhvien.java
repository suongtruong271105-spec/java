/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sinhvien;

import java.util.Scanner;

/**
 *
 * @author admin
 */
public class Sinhvien {
String masv;
String hoten;
double diem;
int age;

    public Sinhvien(String masv, String hoten, double diem, int age) {
        this.masv = masv;
        this.hoten = hoten;
        this.diem = diem;
        this.age = age;
    }

    public String getMasv() {
        return masv;
    }

    public void setMasv(String masv) {
        this.masv = masv;
    }

    public String getHoten() {
        return hoten;
    }

    public void setHoten(String hoten) {
        this.hoten = hoten;
    }

    public double getDiem() {
        return diem;
    }

    public void setDiem(double diem) {
        this.diem = diem;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Sinhvien{" + "masv=" + masv + ", hoten=" + hoten + ", diem=" + diem + ", age=" + age + '}';
    }
    public static String nhap(){
        System.out.println("nhap msv");
     Scanner sc= new Scanner(System.in);
        String result;
        while(true){
            try {
                
                 result=sc.nextLine()
                        ;
                 
                 break;
                 
            } catch (Exception e) {
                System.out.println("nhap lai masv");
                sc.next();
            }
        }sc.close();
        return result;
    }

    public static void main(String[] args) {
       
       
        
       String msv=nhap();
       System.out.println("msv "+msv);
       
        
    }
}

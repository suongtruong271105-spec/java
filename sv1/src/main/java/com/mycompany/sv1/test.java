/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sv1;
/**
 *
 * @author admin
 */
public class test {
     public static void main(String[] args) {
        DSSV danhSach = new DSSV();

        Sv1 sp1 = new SVSP ("Nguyen Van A", 2000, 8.5,"GVG",9.0);
        Sv1 sp2 = new SVSP("Tran Thi B", 2001, 7.0,"YTY",8.0);
        Sv1 th1 = new SVTH("Le Van C", 1999, 9.0,"UGHG",9.0);

        danhSach.them(sp1);
        danhSach.them(sp2);
        danhSach.them(th1);

        

        System.out.println("\nTìm sinh viên 'Nguyen Van A':");
        Sv1 foundStudent = danhSach.tim("Nguyen Van A");
        if (foundStudent != null) {
            System.out.println("Tìm thấy: " + foundStudent.layHoten());
        } else {
            System.out.println("Không tìm thấy.");
        }

        
}
}

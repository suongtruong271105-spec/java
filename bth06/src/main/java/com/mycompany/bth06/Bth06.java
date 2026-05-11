/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bth06;

/**
 *
 * @author admin
 */
public class Bth06 {

    
    private String hoTen;
    private int namSinh;
    private float dtb;

    public Bth06(String hoTen, int namSinh, float dtb) {
        this.hoTen = hoTen;
        this.namSinh = namSinh;
        this.dtb = dtb;
    }

    public boolean equals(Object s) {
        if (s instanceof Bth06) {
            Bth06 ss = (Bth06) s;
            return hoTen.equals(ss.hoTen) && namSinh == ss.namSinh && dtb == ss.dtb;
        }
        else return false;
    }

    public static void main(String[] args) {
        Bth06 sv1 = new Bth06("Nguyen A", 2000, 8.5f);
        Bth06 sv2 = new Bth06("Nguyen A", 2000, 8.5f);
        Bth06 sv3 = new Bth06("Tran B", 2001, 7.5f);

        System.out.println(sv1.equals(sv2));  // true
        System.out.println(sv1.equals(sv3));  // false
    }


}

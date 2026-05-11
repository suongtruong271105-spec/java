/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.java_61;

/**
 *
 * @author admin
 */
public class SinhVien {

    private String msv;
    private String ten;
    private int dtb;

    public SinhVien(String msv, String ten, int dtb) {
        this.msv = msv;
        this.ten = ten;
        this.dtb = dtb;
    }

    public String getMsv() {
        return msv;
    }

    public void setMsv(String msv) {
        this.msv = msv;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getDtb() {
        return dtb;
    }

    public void setDtb(int dtb) {
        this.dtb = dtb;
    }

    @Override
    public String toString() {
        return "SinhVien{" + "msv=" + msv + ", ten=" + ten + ", dtb=" + dtb + '}';
    }
    


}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.test;

/**
 *
 * @author admin
 */
public class Sv1 {

    protected String hoTen;
   protected int namSinh ;
   protected double dtb;

    public Sv1(String hoTen, int namSinh, double dtb) {
        this.hoTen = hoTen;
        this.namSinh = namSinh;
        this.dtb = dtb;
    }

    public String getHoTen() {
        return hoTen;
    }

    public int getNamSinh() {
        return namSinh;
    }

    public double getDtb() {
        return dtb;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setNamSinh(int namSinh) {
        this.namSinh = namSinh;
    }

    public void setDtb(double dtb) {
        this.dtb = dtb;
    }
  
   public void hienThi(){
       System.out.print(hoTen+" "+namSinh+" "+dtb);
   }
    public String loaiSV(){
        return " ";
    }
    public boolean diemTN(){
        return true;
    }
    public String layHoten() {
        return hoTen;
    }

    /**
     *
     * @param s
     * @return
     */
    @Override
    public boolean equals(Object s)
{
if (s instanceof Sv1 ss)
{
return hoTen.equals(ss.hoTen) && namSinh==ss.namSinh &&dtb==ss.dtb;
}
else return false;
}
}

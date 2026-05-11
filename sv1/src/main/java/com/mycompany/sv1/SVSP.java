/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sv1;

/**
 *
 * @author admin
 */
public class SVSP extends Sv1 {
    protected String noiTT;
    protected double diemTT;
    public SVSP(String hoTen,int namSinh,double dtb,
            String noiTT,double diemTT){
        super(hoTen,namSinh,dtb);
        this.diemTT=diemTT;
        this.noiTT=noiTT;
    }
    @Override
     public void hienThi(){
         super.hienThi();
       System.out.print(diemTT+" "+noiTT);}
        
    @Override
      public String loaiSV(){
        return " SP";
    }
      public boolean equals(Object s)
{
if (s instanceof Sv1 ss)
{
return hoTen.equals(ss.hoTen) && namSinh==ss.namSinh &&dtb==ss.dtb;
}
else return false;
}

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sv1;

/**
 *
 * @author admin
 */
public class SVTH extends Sv1 {
    protected String tenDT;
    protected double diemDT;
    public SVTH(String hoTen,int namSinh,double dtb,
            String tenDT,double diemDT){
        super(hoTen,namSinh,dtb);
        this.diemDT=diemDT;
        this.tenDT=tenDT;
    }
    @Override
    public void hienThi(){
         super.hienThi();
       System.out.print(tenDT+" "+diemDT);
    }

    /**
     *
     * @return
     */
    @Override
    public String loaiSV(){
        return "TH"; 
    }
    @Override
     public boolean diemTN(){
        return dtb>=5.0 && diemDT>=7.0;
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

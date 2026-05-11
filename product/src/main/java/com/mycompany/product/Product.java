/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.product;
import java.util.Date;
/**
 *
 * @author admin
 */
public class Product {
    private String hoTen;
    private int ngaySinh;
    private double dtb;
    public  Product( String hoTen,int ngaySinh,double dtb){
        this.hoTen=hoTen;
        this.ngaySinh=ngaySinh;
        this.dtb=dtb;
    }
    public String layHoTen(){
        return hoTen;
    }
    public void ganHoTen(String hoTen){
            this.hoTen=hoTen;
        
}
    public int layNgaySinh(){
        return ngaySinh;
    }
    public void ganNgaySinh(int ngaySinh ){
        this.ngaySinh=ngaySinh;
    }
    public double layDTB(){
        return dtb;
    }
    public void ganDTB(double dtb){
        this.dtb=dtb;
    }
    public void hienthi(){
   System.out.println(hoTen+" "+ngaySinh+" "+dtb);}
    
}
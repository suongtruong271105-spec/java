/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bai4sv;

import java.util.Calendar;
import java.util.Date;

/**
 *
 * @author admin
 */
public class SV {
    
    private String hoTen;
    private Date ngaySinh;
    private double dtb;

    public SV(String hoTen, Date ngaySinh, double dtb) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.dtb = dtb;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public Date getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(Date ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public double getDtb() {
        return dtb;
    }

    public void setDtb(double dtb) {
        this.dtb = dtb;
    }
    
    public void hienthi(){
        System.out.println("ten: "+hoTen+"ngay sinh: "+ngaySinh+ "diem "+dtb);  
    }
    
    public String layHo(){
        
        String[] part=hoTen.split("\\s+");
        return part[0];
    }
    public String layTen(){
        String[] part=hoTen.split("\\s+");
        return part[part.length-1];
    }
    public String layDem(){
        
        String[] part=hoTen.split("\\s+");
        if(part.length>2){
            StringBuilder dem=new  StringBuilder();
            for(int i=1;i<part.length-1;i++){
                dem.append(part[i]).append(" ");
            }return dem.toString().trim();
        }return " ";
        
    }
    public int layTuoi(){
       Calendar now=Calendar.getInstance();
       int namhientai =now.get(Calendar.YEAR);
       Calendar birthDate= Calendar.getInstance();
       birthDate.setTime(ngaySinh);
       return namhientai-birthDate.get(Calendar.YEAR);
    }
   
    public String layXepLoai(){
        if(dtb>=8){
            return "Giỏi";
        }else if (dtb>=7 && dtb<8){
            return "khá";
        }else if (dtb>=5 && dtb<7){
            return "trung binh";
        }else return "yếu";
        
    }

    
}


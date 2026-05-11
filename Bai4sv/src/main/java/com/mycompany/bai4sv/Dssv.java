/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai4sv;

import java.util.Arrays;
import java.util.Calendar;

/**
 *
 * @author admin
 */
class Dssv {
    private SV[] sv4;
    private int soSV;
    public Dssv(int abc){
        sv4=new SV[abc];
        soSV =0;
    }
    public void them(SV sv){
        if (soSV<sv4.length){
            sv4[soSV++]=sv;
        }
    }
    public SV laySV(int index){
        if(index>=0 && index<soSV){
            return sv4[index];
        }return null;
    }
    public void hienthi(){
        for(int i=0;i<soSV;i++){
            sv4[i].hienthi();
        }
    }
    public void saphoten(){
        Arrays.sort(sv4,0,soSV,(a,b)->{
            String s1=a.layTen() + " " + a.layHo() + " " + a.layDem();
            String s2 = b.layTen() + " " + b.layHo() + " " + b.layDem();
            return s1.compareTo(s2);
        });
    }
    public void sapTuoi(){
        Arrays.sort(sv4,(a,b)->Integer.compare(a.layTuoi(), b.layTuoi()) );
    }
    
        
    
    public SV timTen(String ten){
        for(SV sv: sv4){
            if(sv.layTen().equals(ten)){
                return sv;
            }
        
    }return null;
        
    }
    public void lietkexeploai(String xl){
        for(SV sv : sv4){
            if(sv.layXepLoai().equals(xl)){
                sv.hienthi();
            }
        }
    }
    
    public void xoa(String ten){
        int index=-1;
        for(int i=0;i<soSV;i++){
            if(sv4[i].layTen().equals(ten)){
                index=i;
                break;
            }
            if(index!=-1){
                for(i=index;i<soSV -1;i++){
                    sv4[i]=sv4[i+1];
                }soSV--;
                sv4[soSV]=null;
                
            }
        }
    }
    public double tuoitb(){
        double tong=0;
        for(SV sv:sv4){
            tong+=sv.layTuoi();
        }
        return tong/soSV;
    }
    public void tangDTBChoSinhVienTruoc1980() {
       for (int i = 0; i < soSV; i++) {
            Calendar birthDate = Calendar.getInstance();
           birthDate.setTime(sv4[i].getNgaySinh());
            if (birthDate.get(Calendar.YEAR) < 1980) {
                sv4[i].setDtb(sv4[i].getDtb()+ 0.5);
            }
        }}
    
    
}

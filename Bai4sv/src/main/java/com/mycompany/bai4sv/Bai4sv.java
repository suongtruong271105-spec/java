/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai4sv;

import java.util.Date;

/**
 *
 * @author admin
 */
public class Bai4sv {
    public static void main (String[] args){
        Dssv o = new Dssv(5);
        o.them(new SV ("Nguyen Van Hoa",new Date(80,5,6),5.));
        o.them(new SV("Hoang Van Thu",new Date(88,12,7),9.3));
        o.them(new SV("Le Van Nghi",new Date(85,1,9),7.3));
        o.them(new SV("Tran Van Nam",new Date(88,10,3),3));
        o.them(new SV("Ton thi linh",new Date(98,2,25),6.5));
        o.saphoten();
        System.out.println("danh sach sau khi xep:");
        o.hienthi();
        System.out.println("những sinh vien gioi: ");
        o.lietkexeploai("Giỏi");
        System.out.println("sinh vien ten Nam:");
        SV svnam=o.timTen("Nam");
        if(svnam!=null){
            svnam.hienthi();
        }
        o.xoa("Hòa");
        System.out.println("danh sach sau khi xoa");
        o.hienthi();
        System.out.println("tuoi tb la:");
        o.tuoitb();
        o.tangDTBChoSinhVienTruoc1980();
        o.hienthi();
    
        
        
        
        
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.minhh;

/**
 *
 * @author admin
 */
public class TDHocanhan extends Tiendien{

    public TDHocanhan(String tenKH, int soLuong) {
        super(tenKH, soLuong);
    }
    public String loaiTD(){
        return "CN";
    }
    public String toString(){
return super.toString();
    }
    public long tinhTien(){
        long sum=0;
        if(this.getSoLuong()>100){
            sum=(this.getSoLuong()-100)*800+100*500;
        }else sum=this.getSoLuong()*500;
               return sum;
    }
    
}
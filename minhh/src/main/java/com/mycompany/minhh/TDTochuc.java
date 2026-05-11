/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.minhh;

/**
 *
 * @author admin
 */
public class TDTochuc extends Tiendien{
    private int mucDo;

    public TDTochuc( String tenKH, int soLuong,int mucDO) {
        super(tenKH, soLuong);
        this.mucDo = mucDo;
    }
    public String loaiTD(){
        return "TC";
    }

    @Override
    public String toString() {
        return super.toString()+ "mucDo=" + mucDo + '}';
    }
    public long tinhTien(){
        long sum=0;
        switch(mucDo){
            case 1:{
                if (this.getSoLuong()>1000){
                    sum=(this.getSoLuong()-1000)*1000+1000*400;
                }else sum=this.getSoLuong()*400;
            }break;
            case 2:{
                if(this.getSoLuong()>2000){
                    sum=(this.getSoLuong()-2000)*1000+2000*400;
                }else sum=this.getSoLuong()*400;
            }break;
            case 3:{
                if (this.getSoLuong()>5000){
                    sum=(this.getSoLuong()-5000)*1000+5000*400;
                }else sum=this.getSoLuong()*400;
            }break;
            }
        return sum;
        }
    }
    


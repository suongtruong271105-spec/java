/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.minhh;

/**
 *
 * @author admin
 */
public abstract class Tiendien implements IThanhtoan{
    protected String tenKH;
    protected int soLuong;

    public String getTenKH() {
        return tenKH;
    }

    public void setTenKH(String tenKH) {
        this.tenKH = tenKH;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
    

    public Tiendien(String tenKH, int soLuong) {
        this.tenKH = tenKH;
        this.soLuong = soLuong;
    }
    public abstract String loaiTD();

    @Override
    public String toString() {
        return "Tiendien{" + "tenKH=" + tenKH + ", soLuong=" + soLuong + '}';
    }
    public long tinhTien(){
        return 0;
    }    
    
} 

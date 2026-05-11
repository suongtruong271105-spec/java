/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

/**
 *
 * @author admin
 */
public class HPlythuyet extends Diemhp {
    private double chuyenCan;
    private double giuaKy;
    private double cuoiKy;
   

    public HPlythuyet(String tenHP,int soTC,double chuyenCan, double giuaKy, double cuoiKy) {
        super(tenHP, soTC);
        this.chuyenCan = chuyenCan;
        this.giuaKy = giuaKy;
        this.cuoiKy = cuoiKy;
    }
    public    double tinhDiem(){    
    return (chuyenCan*0.1+giuaKy *0.2+cuoiKy*0.7);
}}

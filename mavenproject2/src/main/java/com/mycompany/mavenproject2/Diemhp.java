/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

/**
 *
 * @author admin
 */
public abstract class Diemhp {
    protected String tenHP;
    protected int soTC;

    public Diemhp(String tenHP, int soTC) {
        this.tenHP = tenHP;
        this.soTC = soTC;
    }
    public String layTenhp(){
        return tenHP;
    }
    public int laySotc(){
        return soTC;
    }
    public abstract double tinhDiem();
        
    
}

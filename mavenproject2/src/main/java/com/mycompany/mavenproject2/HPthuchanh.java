/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject2;

/**
 *
 * @author admin
 */
public class HPthuchanh extends Diemhp {
    private double db1,db2,db3;

    public HPthuchanh(String tenHP, int soTC,double db1, double db2, double db3) {
        super(tenHP, soTC);
        this.db1 = db1;
        this.db2 = db2;
        this.db3 = db3;
    }
    public double tinhDiem(){
        return (db1+db2+db3)/3;
    }
}

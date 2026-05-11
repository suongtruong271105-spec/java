/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.svv;

/**
 *
 * @author admin
 */
public class SVCOKHI extends SINHVIEN{
    double scoreCNC;
    double scorePLC;

   
    

    @Override
    double getdiem() {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    return (this.scoreCNC+this.scorePLC)/2;
    }
     public SVCOKHI(double scoreCNC, double scorePLC) {
        this.scoreCNC = scoreCNC;
        this.scorePLC = scorePLC;
    }
}

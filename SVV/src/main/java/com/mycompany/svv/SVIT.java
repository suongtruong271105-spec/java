/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.svv;

/**
 *
 * @author admin
 */
public class SVIT extends SINHVIEN{
    double scoreJava;
    double scoreHTML;

  

    @Override
    double getdiem() {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    return (this.scoreJava*2+this.scoreHTML)/3;
    }
      public SVIT(double scoreJava, double scoreHTML) {
        this.scoreJava = scoreJava;
        this.scoreHTML = scoreHTML;
    }

    
    
}

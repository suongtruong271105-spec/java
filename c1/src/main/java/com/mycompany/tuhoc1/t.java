/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tuhoc1;

/**
 *
 * @author admin
 */
public class t {
    public String name;
    public double price;
    public double tax;
    public t(String name,double price,double tax){
        this.name=name;
        this.price=price;
        this.tax=tax;
    }
    public void nhapthongtin(){
    }
    public void xuatthongtin(){
    }
    public double getTaxprice(double price,double tax){
     return   price*tax;
    }

 public static void main(String[] args) {
    System.out.println("run");}
}


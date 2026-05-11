/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bai08;

import java.util.Scanner;

/**
 *
 * @author admin
 */
public class Bai08 {

    public static void main(String[] args) {
      TD tudien=new TD();
      int luachon=0;
        Scanner sc=new Scanner(System.in);
      do{
          System.out.println("menu\n"
                  +"1.them tu\n"
                  +"2.tra tu\n"
          +"3.xoa tu\n" 
                  +"4.in danh sach\n"
                  + "0.thoat");
     luachon=sc.nextInt();sc.nextLine();
     
     if(luachon==1){
         System.out.println("nhap tu khoa");
     
         String tu=sc.nextLine();
         System.out.println("nhap nghia");
         String nghia =sc.nextLine();
         System.out.println("nhap pl");
         String phanloai=sc.nextLine();
         System.out.println("nhap vd");
         String viDu=sc.nextLine();
         Nghia ng= new Nghia(nghia,phanloai,viDu);
         tudien.themtu(tu, ng);
                 }
     else if(luachon==2){
         System.out.println("nhap tu khoa");
         String tu =sc.nextLine();
         tudien.tra(tu);
     }
     else if(luachon==3){
         System.out.println("nhap tu khoa");
         String tu =sc.nextLine();
         tudien.xoatu(tu);
     }
     else if(luachon==4){
         tudien.inds();
     }
     
    }while(luachon!=0);
}
}
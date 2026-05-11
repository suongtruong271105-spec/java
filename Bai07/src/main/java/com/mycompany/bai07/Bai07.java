/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bai07;

 import java.io.*;
import java.util.Scanner;

/**
 *
 * @author admin
 */
public class Bai07 {
public  static void taovb(){
    try {
         FileOutputStream fo= new FileOutputStream("songuyen.txt"); 
         PrintWriter pw=new PrintWriter(fo);
         for(int i=1;i<=100;i++){
             int k=(int)(Math.random()*100);
             pw.print(k+" ");
             if(i%10==0){
                 pw.println();
             }
         }pw.close();
         
    } catch (Exception e) {
    }}
public static void doctep(){
    try {
        FileInputStream f =new FileInputStream("songuyen.txt");
        FileOutputStream sc=new FileOutputStream("sochan..txt");
        PrintWriter psc=new PrintWriter(sc);
        Scanner scc=new Scanner(f);
        int d=0;
        for(int i=1;i<=100;i++){
            int l=scc.nextInt();
        if( l%2==0){
            psc.print(i+" ");
            d++;}
            if(d%10==0){
                psc.println();
            }
}sc.close();
f.close();
            
            
        }catch(IOException e){}
        
        
}
    public static void main(String args[]){
        

taovb();
doctep();
}
}
    


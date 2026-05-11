/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject2;

/**
 *
 * @author admin
 */
public class Mavenproject2 {
   

    public static void main(String[] args) {
        HPlythuyet lt1=new HPlythuyet("toan cao cap",5,6,7,8);
        HPlythuyet lt2=new HPlythuyet("toan roi rac",3,10,10,10);
        HPlythuyet lt3=new HPlythuyet("giai tich",2,8,9,7);
        HPthuchanh th1=new HPthuchanh("nnmmt",3,10,9.7,8);
        HPthuchanh th2=new HPthuchanh("java",3,10,9.7,8);
        HPthuchanh th3=new HPthuchanh("laptrinh",3,10,9.7,8);
        SinhVien[] sv= new SinhVien[3];
        sv[0]=new SinhVien("A",lt1,th1);
        sv[1]=new SinhVien("B",lt2,th2);
       sv[2]=new SinhVien("A",lt1,th1);
        
        for(SinhVien o: sv){
       o.intt();
        }
        
    }
}

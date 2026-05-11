/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.b3vd;

/**
 *
 * @author admin
 */
public class B3vd {
 public static int dem(String s,char c){
int dem=0;
for(int i=0;i<s.length();i++){
    if(s.charAt(i)==c){
        dem++;
    }
}return dem;
 }
 
 public static int dem(String s1,String s2){
  int n,dem=0;
  n=s1.indexOf(s2);
  while(n>=0){
       dem++;
      n=s1.indexOf(s2,n+s2.length());
     
  }return dem;
 }
 
 public static int demTu(String s){
     int dem =0,n;
     n=s.indexOf(' ');
     if (s.length()>0) dem=1;
     while(n>=0){
         dem++;
     
     n=s.indexOf(' ',n+1);
     
 }return dem;}
 
 public static String ten(String ht) {
ht=ht.trim();
        if (ht == null || ht.isEmpty()) {
            return "";
        }
        String[] parts = ht.split("\\s+");
        return parts[0];
    }

    // Phương thức lấy họ (từ cuối chuỗi đến khoảng trắng cuối cùng)
    public static String ho(String ht) {
ht=ht.trim();
        if (ht == null || ht.isEmpty()) {
            return "";
        }
        String[] parts = ht.split("\\s+");
        return parts[parts.length - 1];
    }
 
    public static void main(String[] args) {
        String s= "Nguyễn Van anh";
        System.out.println("số chữ n trong chuỗi là: "+B3vd.dem(s, 'n'));
        String s1="an";
        System.out.println("số chuỗi con trong chuỗi là: "+B3vd.dem(s, s1));
        System.out.println("số tu trong chuỗi là: "+B3vd.demTu(s));
        System.out.println("ten trong chuỗi là: "+B3vd.ten(s));
        System.out.println("ho trong chuỗi là: "+B3vd.ho(s));
        
    }
}

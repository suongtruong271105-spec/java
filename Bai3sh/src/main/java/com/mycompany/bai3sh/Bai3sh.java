/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bai3sh;

/**
 *
 * @author admin
 */
public class Bai3sh {
public static void l(int n){
        if (n%2==0){
             System.out.println("la so chan");
       }else System.out.println("la so le");
        
    }
    public static boolean sochan(int n){
        return n%2==0;}
    
    public static int max(int a,int b){
        if(a>b){
            return a;
        }else return b;
    }
    public static double max(double a,double b){
        return Math.max(a,b);
    }
    public static int max(int a,int b,int c){
        return Math.max(a, Math.max(b,c));
    }
    public static int max(int[] a,int n){
        int max=a[0];
        for(int i=1;i<n;i++){
            if(a[i]>max){
                max =a[i];
            }}
            return max;
            
        }
    
    public  static void  sapxep(int[] a,int n){
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if (a[i]>a[j]){
                    int tmp=a[i];
                            
                a[i]=a[j];
                a[j]=tmp;
            }
        }
    }
}
    public static  void inmang(int[] a,int n){
        for(int i=0;i<n;i++){
            System.out.println(a[i]+" ");
        }
    }
    public static void main(String[] args) {
        int n=9;
        if(Bai3sh.sochan(n)){
           System.out.println(n+" la so chan");
       }else System.out.println(n+" la so le");
        Bai3sh.l(9);
        Bai3sh.max(5, 7);
        double x= 5.5,y= 6.6;
        System.out.println("so lon nhat trong "
                + "2 so thuc"+Bai3sh.max(x,y));
        System.out.println("so lon nhat trong 3 so nguyen"+Bai3sh.max(5, 6, 0));
        int[] arr={2,9,7,8,5};
        
        System.out.println("so lon trong mang"+Bai3sh.max(arr, arr.length));
        System.out.println("mang truoc khi sx");
        
        Bai3sh.inmang(arr, arr.length);
        Bai3sh.sapxep(arr, arr.length);
        System.out.println("mang sau khi sx");
        Bai3sh.inmang(arr, arr.length);
        
        
    }
}
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sohoc;

/**
 *
 * @author admin
 */
public class SoHoc {

   


    public static boolean sochan(int n){
        return n%2==0;
    }
   
    public static int max(int a,int b){
        return Math.max(a,b);
    }
   
    public static double max(double a, double b){
        return Math.max(a,b);
    }
   
    public static int max(int a,int b,int c){
        return Math.max(Math.max(a,b),c);
    }
   
    public static int max(int[] a,int n){
        int max = a[0];
        for (int i = 1; i < n; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        return max;
    }
   
    public static void sapxep(int[] a, int n){
        for (int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if (a[i] > a[j]){
                int t= a[i];
                a[i]=a[j];
                a[j]=t;
               
            }
        }
    }
       
}
    public static  void inmang(int[] a,int n){
        for (int i=0 ; i<n ;i++){
            System.out.println(a[i] + " ");
                         
        }

    }
   public static void main (String[] args){
       int number =11;
       if(SoHoc.sochan(number)){
            System.out.println(number + " la so chan.");
        } else {
            System.out.println(number + " la so le.");
        }
       
        int a = 5, b = 7;
        System.out.println("So lon nhat giua " + a + " va " + b + " la: " + SoHoc.max(a, b));

        double x = 4.5, y = 3.2;
        System.out.println("So lon nhat giua " + x + " va " + y + " la: " + SoHoc.max(x, y));


        int c = 2;
        System.out.println("So lon nhat giua " + a + ", " + b + " va " + c + " la: " + SoHoc.max(a, b, c));

        int[] arr = {1, 5, 3, 9, 2};
        int maxInArray = SoHoc.max(arr, arr.length);
        System.out.println("So lon nhat trong mang la: " + maxInArray);

       
        System.out.println("Mang truoc khi sap xep:");
        SoHoc.inmang(arr, arr.length);
        SoHoc.sapxep(arr, arr.length);
        System.out.println("Mang sau khi sap xep:");
        SoHoc.inmang(arr, arr.length);
    }
}
       
       
       




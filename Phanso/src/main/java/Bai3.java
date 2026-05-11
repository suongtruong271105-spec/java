/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
public class Bai3 {
    
    public static void l(int n){
        if (n%2==0){
             System.out.println("la so chan");
       }else System.out.println("la so le");
        
    }
    public static boolean sochan(int n){
        return n%2==0;}
    
    public int max(int a,int b){
        if(a>b){
            return a;
        }else return b;
    }
    public double max(double a,double b){
        return Math.max(a,b);
    }
    public int max(int a,int b,int c){
        return Math.max(a, Math.max(b,c));
    }
    public int max(int[] a,int n){
        int max=a[0];
        for(int i=1;i<n;i++){
            if(a[i]>max){
                max =a[i];
            }}
            return max;
            
        }
    
    public void sapxep(int[] a,int n){
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if (a[i]>a[j]){
                    int tmp=a[i];
                            
                a[i]=a[j];
                a[j]=a[i];
            }
        }
    }
}
    public void inmang(int[] a,int n){
        for(int i=0;i<n;i++){
            System.out.println(a[i]+" ");
        }
    }
    public static void main(String[] args){
       int n=6;
        if(Bai3.sochan(n)){
           System.out.println("la so chan");
       }else System.out.println("la so le");
        Bai3.l(9);
        
    }
}

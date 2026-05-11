/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.hoc;
import java.util.Scanner;
/**
 *
 * @author admin
 */
public class Hoc {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
   //     System.out.print("cr:");
        int cr = scanner.nextInt();
    //    System.out.print("cd:");
        int cd =scanner.nextInt();
        int cv=(cd+cr)*2;
        int dt=cd*cr;
        System.out.println("chu vi la:"+cv+" dien tich la:"+dt);
        System.out.println("nho nhat:"+Math.min(cr, cd));
        scanner.close();
        
        
        
        
    }
}

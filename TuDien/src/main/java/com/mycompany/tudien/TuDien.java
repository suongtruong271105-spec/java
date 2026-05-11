/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tudien;

/**
 *
 * @author admin
 */
import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;

import java.util.Scanner;
import java.util.StringTokenizer;
/**
 *
 * @author may-22
 */



 class Nghia {
    private String nghia;
    private String phanLoai;
    private String viDu;

    public Nghia(String nghia, String phanLoai, String viDu) {
        this.nghia = nghia;
        this.phanLoai = phanLoai;
        this.viDu = viDu;
    }

@Override
public String toString() {
return "Nghia: " + nghia + ", Phan loai: " + phanLoai + ", Vi du: " + viDu;
}
}


  class TD {
private Hashtable<String, Nghia> td;

public TD() {
td = new Hashtable<>();
}

public TD(String tenTep)
{
td = new Hashtable();
try{
FileInputStream f = new FileInputStream(tenTep);
DataInputStream df = new DataInputStream(f);
while(df.available()>0)
{
String s = df.readLine();
StringTokenizer ss = new StringTokenizer(s,":-");
String ta = ss.nextToken();
String loai=ss.nextToken();
String nghia=ss.nextToken();
String vidu = ss.nextToken();
Nghia ng = new Nghia(nghia,loai,vidu);
td.put(ta,ng);
}
df.close();
} catch(IOException e) {}
}

 public void them(String tu, Nghia ng) {
td.put(tu, ng);
 }

 public Nghia tra(String tu) {
return (Nghia) td.get(tu);
 };
 public void hienThi()
{
Enumeration e = td.keys();
while (e.hasMoreElements())
{
String tu = (String) e.nextElement();
Nghia ng = (Nghia) td.get(tu);
System.out.println(tu + ":" + ng);
}
}}



// Chương trình chính
public class TuDien {
public static void main(String[] args) {
TD tuDien = new TD();
Scanner scanner = new Scanner(System.in);

int chon;

do {
           
            System.out.println("1. Them tu");
            System.out.println("2. Tra tu");
            System.out.println("3. Liet ke toan bo tu");
           System.out.println("4. nap tu");
            System.out.println("0. Thoat");
            
            System.out.print("Chon: ");
            chon = scanner.nextInt();
            scanner.nextLine(); 

            switch (chon) {
                case 1:
                    System.out.print("Nhap tu: ");
                    String tu = scanner.nextLine();
                    System.out.print("Nhap nghia: ");
                    String nghia = scanner.nextLine();
                    System.out.print("Nhap pl: ");
                    String phanLoai = scanner.nextLine();
                    System.out.print("Nhap vi du: ");
                    String viDu = scanner.nextLine();
                    Nghia newNghia = new Nghia(nghia, phanLoai, viDu);
                    tuDien.them(tu, newNghia);
                    System.out.println("da them tu thanh cong!");
                    break;

                case 2:
                    System.out.print("Nhap tu can tra: ");
                    String tuTra = scanner.nextLine();
                    Nghia nghiaTra = tuDien.tra(tuTra);
                    if (nghiaTra != null) {
                        System.out.println(tuTra + ": " + nghiaTra);
                    } else {
                        System.out.println("Khong tim thay .");
                    }
                    break;

                case 3:
                    System.out.println("Danh sach tu trong tu dien:");
                    tuDien.hienThi();
                    break;
                
                  case 4:
                    // Nạp từ điển từ tệp
                    System.out.print("Nhap ten tep tu dien: ");
                    String tenTep = scanner.nextLine();
                    tuDien = new TD(tenTep); 
                    System.out.println("NaP thanh cong.");
                    break;   
                    
               

                

                case 0:
                    System.out.println("Thoat .");
                    break;

                default:
                    System.out.println("Chon lai");
                    break;
            }
        } while (chon != 0);

        scanner.close();
    }
}

  

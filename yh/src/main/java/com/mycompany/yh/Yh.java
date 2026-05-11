/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.yh;

/**
 *
 * @author admin
 */
import java.util.Enumeration;
import java.util.Hashtable;

import java.util.Scanner;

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
}
    }

    


// Chương trình chính
public class Yh {
    public static void main(String[] args) {
        TD tuDien = new TD();
        Scanner scanner = new Scanner(System.in);
        int chon;

        do {
           
            System.out.println("1. Them tu");
            System.out.println("2. Tra tu");
            System.out.println("3. Liet ke toan bo tu");
           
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
                    System.out.println("Đa them tu thanh cong!");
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

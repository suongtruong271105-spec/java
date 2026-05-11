/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dssv;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

/**
 *
 * @author admin
 */
class SinhVien
{
private String hoTen;
private int namSinh;
private double dtb;
public SinhVien(){}
public SinhVien(String hoTen, int namSinh, double dtb) {
        this.hoTen = hoTen;
        this.namSinh = namSinh;
        this.dtb=dtb;
    }

public void hienThi(){
    System.out.println("tên"+hoTen+"sinh năm"+namSinh+"dtb"+dtb);}
@Override
public String toString()
{
return hoTen+"-"+namSinh+"-"+dtb;
}
public void ghiTep(String tenTep)
{
 
try (PrintWriter pw = new PrintWriter(new FileWriter(tenTep, true))) {
            pw.println(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
}
   public void docTep(String tenTep) {
        try (BufferedReader br = new BufferedReader(new FileReader(tenTep))) {
            String line;
            while ((line = br.readLine()) != null) {
                StringTokenizer st = new StringTokenizer(line, " - ");
                if (st.countTokens() == 3) {
                    hoTen = st.nextToken();
                    namSinh = Integer.parseInt(st.nextToken());
                    dtb = Double.parseDouble(st.nextToken());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
class DSSV
{
public static void main(String args[])
{ List<SinhVien> danhSachSinhVien = new ArrayList<>();

        
        danhSachSinhVien.add(new SinhVien("Nguyen Van A", 1990, 7.5));
        danhSachSinhVien.add(new SinhVien("Tran Thi B", 1992, 8.0));

        
        String tenTep = "sv.txt";
        for (SinhVien sv : danhSachSinhVien) {
            sv.ghiTep(tenTep);
        }

       
        SinhVien sv2 = new SinhVien();
        sv2.docTep(tenTep);
        System.out.println("Thong tin sinh vien da doc tu tep:");
        sv2.hienThi();
    }
}


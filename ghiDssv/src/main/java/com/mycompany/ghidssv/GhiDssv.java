/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ghidssv;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import static javax.management.Query.gt;

class SinhVien implements Serializable
{
private String hoTen;
private int namSinh;
private double dtb;
public SinhVien(){};

    public SinhVien(String hoTen, int namSinh, double dtb) {
        this.hoTen = hoTen;
        this.namSinh = namSinh;
        this.dtb = dtb;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public int getNamSinh() {
        return namSinh;
    }

    public void setNamSinh(int namSinh) {
        this.namSinh = namSinh;
    }

    public double getDtb() {
        return dtb;
    }

    public void setDtb(double dtb) {
        this.dtb = dtb;
    }
    

public void hienThi(){
    System.out.println(this.toString());
}

    @Override
    public String toString() {
        return "SinhVien{" + "hoTen=" + hoTen + ", namSinh=" + namSinh + ", dtb=" + dtb + '}';
    }}
    
    class DSSV
{
public SinhVien ds[];
public int soSV;
public DSSV(int n)
{ ds = new SinhVien[n]; soSV=0;}
 public void them(SinhVien sv) {
        if (soSV < ds.length) {
            ds[soSV++] = sv;
        } else {
            System.out.println("Danh sách sinh viên đã đầy.");
        }
    }   
public void docTep(String tenTep)
{
try
{
FileInputStream f = new FileInputStream(tenTep);
ObjectInputStream fi = new ObjectInputStream(f);
while (f.available()>0)
{
SinhVien s = (SinhVien) fi.readObject();
ds[soSV++]=s;

}
fi.close();
} catch (IOException e1) {}
catch(ClassNotFoundException e2){}
}
public void ghiTep(String tenTep)

{
try
{
FileOutputStream f = new FileOutputStream(tenTep);
ObjectOutputStream fo = new ObjectOutputStream(f);
for (int i=0; i<soSV; i++)
{
fo.writeObject(ds[i]);

}
fo.close();
} catch (IOException e1) {}
}
 public void taoTepDTBGreaterThan7(String tenTep) {
        try {
            FileOutputStream f = new FileOutputStream(tenTep);
            ObjectOutputStream fo = new ObjectOutputStream(f);
            for (int i = 0; i < soSV; i++) {
                if (ds[i].getDtb() >= 7) {
                    fo.writeObject(ds[i]);
                }
            }
            fo.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
 
  public void hienThi() {
        for (int i = 0; i < soSV; i++) {
            ds[i].hienThi();
        }
    }
   public void timKiemTheoTen(String ten) {
        for (int i = 0; i < soSV; i++) {
            if (ds[i].getHoTen().equalsIgnoreCase(ten)) {
                ds[i].hienThi();
                return;
            }
        }
        System.out.println("Không tìm thấy sinh viên.");
    }
   public void sapXepTheoDTB() {
        Arrays.sort(ds, 0, soSV, new Comparator<SinhVien>() {
            public int compare(SinhVien sv1, SinhVien sv2) {
                return Double.compare(sv2.getDtb(), sv1.getDtb()); // Sắp xếp theo DTB giảm dần
            }
        });
    }
}

public class GhiDssv {

public static void main(String[] args) {
        
        DSSV d = new DSSV(100);

        
        SinhVien s1 = new SinhVien("Nguyen Van A", 1990, 7.5);
        SinhVien s2 = new SinhVien("Tran Thi B", 1995, 8.2);
        SinhVien s3 = new SinhVien("Le Minh C", 2000, 6.5);
        d.them(s1);
        d.them(s2);
        d.them(s3);

      
        d.ghiTep("dssv.dat");

      
        DSSV d2 = new DSSV(100);
        d2.docTep("dssv.dat");
        System.out.println("Danh sách sinh viên đã đọc từ tệp:");
        d2.hienThi();

        // Tạo tệp chứa sinh viên có DTB >= 7
        d2.taoTepDTBGreaterThan7("dssv_dtb_gt_7.dat");

        // Tìm kiếm sinh viên theo tên
        System.out.println("\nTìm kiếm sinh viên 'Nguyen Van A':");
        d2.timKiemTheoTen("Nguyen Van A");

        // Sắp xếp sinh viên theo điểm trung bình và hiển thị
        d2.sapXepTheoDTB();
        System.out.println("\nDanh sách sinh viên sau khi sắp xếp theo DTB giảm dần:");
        d2.hienThi();
    }
 
}

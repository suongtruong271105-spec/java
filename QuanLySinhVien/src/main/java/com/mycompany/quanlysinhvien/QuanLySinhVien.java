package com.mycompany.quanlysinhvien;
import java.util.Vector;

class SV {
    protected String hoTen;
    protected int namSinh;
    protected double dtb;

    public SV(String hoTen, int namSinh, double dtb) {
        this.hoTen = hoTen;
        this.namSinh = namSinh;
        this.dtb = dtb;
    }

    public String layHoten() {
        return hoTen;
    }

    @Override
    public boolean equals(Object s) {
        if (s instanceof SV) {
            SV ss = (SV) s;
            return hoTen.equals(ss.hoTen) && namSinh == ss.namSinh && dtb == ss.dtb;
        }
        else return false;
    }
}

class SVSP extends SV {
    public SVSP(String hoTen, int namSinh, double dtb) {
        super(hoTen, namSinh, dtb);
    }

    @Override
    public boolean equals(Object s) {
        return super.equals(s);
    }
}

class SVTH extends SV {
    public SVTH(String hoTen, int namSinh, double dtb) {
        super(hoTen, namSinh, dtb);
    }

    @Override
    public boolean equals(Object s) {
        return super.equals(s);
    }
}

class DSSV {
    private Vector<SV> ds;

    public DSSV() {
        ds = new Vector<>();
    }

    public void them(SV s) {
        if (!ds.contains(s)) {
            ds.addElement(s);
        
    }}

    public SV tim(String ht) {
        for (SV sv : ds) {
            if (sv.layHoten().equals(ht)) {
                return sv;
            }
        }
        return null;
    }

    public void xoa(String ht) {
        for (int i = 0; i < ds.size(); i++) {
            if (ds.elementAt(i).layHoten().equals(ht)) {
                ds.removeElementAt(i);
                return;
            }
        }
       }

    public void inDanhSach() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach sinh vien rong.");
        } else {
            for (SV sv : ds) {
                System.out.println("Ho ten: " + sv.layHoten() + ", Nam sinh: " + sv.namSinh + ", iem trung binh: " + sv.dtb);
            }
        }
    }

    public void inDanhSachTheoLoai(Class<?> loai) {
        for (SV sv : ds) {
            if (loai.isInstance(sv)) {
                System.out.println("Ho ten: " + sv.layHoten() + ", Nam sinh: " + sv.namSinh + ", Điem trung binh: " + sv.dtb);
            }
        }
    }
}

public class QuanLySinhVien {
    public static void main(String[] args) {
        DSSV danhSach = new DSSV();

        SV sp1 = new SVSP("le hong phong", 2000, 8.5);
        SV sp2 = new SVSP("Tran anh vy", 2001, 7.0);
        SV th1 = new SVTH("Le ngoc han", 1999, 9.0);

        danhSach.them(sp1);
        danhSach.them(sp2);
        danhSach.them(th1);

        System.out.println("Danh sach sinh vien:");
        danhSach.inDanhSach();

        System.out.println("\nTim sinh vien 'le hong phong':");
        SV foundStudent = danhSach.tim("le hong phong");
        if (foundStudent != null) {
            System.out.println("Tim thay: " + foundStudent.layHoten());
        } else {
            System.out.println("Khong.");
        }

        System.out.println("\nXoa sinh vien 'Tran anh vy':");
        danhSach.xoa("Tran anh vy");
        danhSach.inDanhSach();

        System.out.println("\nIn danh sach sinh vien SP:");
        danhSach.inDanhSachTheoLoai(SVSP.class);
    }
}
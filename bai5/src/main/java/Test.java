/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author admin
 */
public class Test{
    
    public static void main(String[] args) {
        // Khởi tạo các học phần
        HPLyThuyet hpLyThuyet1 = new HPLyThuyet("Toán cao cấp", 3, 8, 7, 9);
        HPThucHanh hpThucHanh1 = new HPThucHanh("Thực hành lập trình", 2, 9.0, 8.5, 7.0);

        HPLyThuyet hpLyThuyet2 = new HPLyThuyet("Hóa học đại cương", 3, 6, 8, 7);
        HPThucHanh hpThucHanh2 = new HPThucHanh("Thực hành hóa học", 2, 7.5, 8.0, 9.0);

        HPLyThuyet hpLyThuyet3 = new HPLyThuyet("Vật lý đại cương", 3, 9, 8, 10);
        HPThucHanh hpThucHanh3 = new HPThucHanh("Thực hành vật lý", 2, 8.0, 7.5, 9.5);

        // Tạo mảng sinh viên
        SinhVien[] sinhViens = new SinhVien[3];
        sinhViens[0] = new SinhVien("Nguyễn Văn A", hpLyThuyet1, hpThucHanh1);
        sinhViens[1] = new SinhVien("Trần Thị B", hpLyThuyet2, hpThucHanh2);
        sinhViens[2] = new SinhVien("Lê Văn C", hpLyThuyet3, hpThucHanh3);

        // In thông tin sinh viên
        for (SinhVien sv : sinhViens) {
            sv.inThongTin();
        }
    }
}


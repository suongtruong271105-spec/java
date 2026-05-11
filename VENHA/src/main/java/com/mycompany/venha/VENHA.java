/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.venha;
import java.util.Arrays;
import java.util.Comparator;

/**
 *
 * @author admin
 */
public class VENHA {


class Diem {
    private double x;
    private double y;

    // Constructor to initialize a point
    public Diem(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Method to calculate distance from this point to another point
    public double khoangCach(Diem p) {
        return Math.sqrt(Math.pow((this.x - p.x), 2) + Math.pow((this.y - p.y), 2));
    }

    // Override toString method to represent the point as a string
    @Override
    public String toString() {
        return String.format("(%f, %f)", x, y);
    }
}

class HCN {
    private Diem d1; // Top-left corner
    private Diem d2; // Bottom-right corner

    // Constructor to initialize the rectangle with two points
    public HCN(Diem d1, Diem d2) {
        this.d1 = d1;
        this.d2 = d2;
    }

    // Method to calculate the perimeter of the rectangle
    public double chuVi() {
        double width = Math.abs(d1.khoangCach(new Diem(d2.x, d1.y)));
        double height = Math.abs(d1.khoangCach(new Diem(d1.x, d2.y)));
        return 2 * (width + height);
    }

    // Method to calculate the area of the rectangle
    public double dienTich() {
        double width = Math.abs(d1.khoangCach(new Diem(d2.x, d1.y)));
        double height = Math.abs(d1.khoangCach(new Diem(d1.x, d2.y)));
        return width * height;
    }

    // Override toString method to represent the rectangle as a string
    @Override
    public String toString() {
        return String.format("[%s, %s]", d1.toString(), d2.toString());
    }
}

public class Main {
    public static void main(String[] args) {
        // Create an array of rectangles
        HCN[] hcnArray = new HCN[5];

        hcnArray[0] = new HCN(new Diem(1, 5), new Diem(4, 1));
        hcnArray[1] = new HCN(new Diem(0, 3), new Diem(2, 0));
        hcnArray[2] = new HCN(new Diem(2, 7), new Diem(5, 3));
        hcnArray[3] = new HCN(new Diem(3, 6), new Diem(6, 2));
        hcnArray[4] = new HCN(new Diem(1, 4), new Diem(7, 0));

        // Display rectangles with their perimeter and area
        System.out.println("Danh sách các hình chữ nhật:");
        for (HCN hcn : hcnArray) {
            System.out.printf("Hình chữ nhật: %s, Chu vi: %.2f, Diện tích: %.2f%n", 
                              hcn, hcn.chuVi(), hcn.dienTich());
        }

        // Sort rectangles by area
        Arrays.sort(hcnArray, Comparator.comparingDouble(HCN::dienTich));

        // Display sorted rectangles
        System.out.println("\nHình chữ nhật sau khi sắp xếp theo diện tích:");
        for (HCN hcn : hcnArray) {
            System.out.printf("Hình chữ nhật: %s, Chu vi: %.2f, Diện tích: %.2f%n", 
                              hcn, hcn.chuVi(), hcn.dienTich());
        }
    }
}
}

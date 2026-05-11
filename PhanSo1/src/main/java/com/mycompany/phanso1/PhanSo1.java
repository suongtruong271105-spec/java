/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.phanso1;

/**
 *
 * @author admin
 */
public class PhanSo1 {

    private int tu, mau;
    public PhanSo1() {tu = 0; mau = 1;}
    public PhanSo1(int n) {tu = n; mau = 1;}
    public PhanSo1(int t, int m) {tu = t; mau = m;}
    public PhanSo1(PhanSo1 p) {tu = p.tu; mau = p.mau;}
    public void ganTu(int m){
        this.tu = m;
    }
    public int layTu(){
        return this.tu;
    }
    public void ganMau(int m){
        this.mau = m;
    }
    public int layMau(){
        return this.mau;
    }
    public void hienThi(){
        System.out.println(tu +"/"+ mau);
    }
    private int ucln(int a, int b){
        
	while (b!=0){
		int gtri=b;
		b=a%b;
		a=gtri;
	}
	return a;
}
    private void rutGon(){
        int uc=ucln(tu,mau);
        tu=tu/uc;
        mau=mau/uc;
    }
    
}


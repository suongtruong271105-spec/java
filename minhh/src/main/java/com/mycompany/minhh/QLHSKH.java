/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.minhh;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author admin
 */
public class QLHSKH {
    private List<Tiendien> dskh=new ArrayList<Tiendien>();
    public void addKH(Tiendien kh){
        dskh.add(kh);
    }
    public QLHSKH(){
        
    }
    public void docFile2(String tenFile) throws IOException{
        try {
            BufferedReader br=null;
           br=new BufferedReader(new FileReader(tenFile));
        String line;
        while((line =br.readLine())!= null){
            String[] data= line.split(",");
            switch(data[0]){
                case "CN":{
                    addKH(new TDHocanhan(data[1],Integer.parseInt(data[2])));
                    break;
                }
                case "TC":{
                        addKH(new TDTochuc(data[1],Integer.parseInt(data[2]), Integer.parseInt(data[3])));
                        break;
                    }

            }
        }br.close();
        } catch (FileNotFoundException ex) {
        }
    }
    public void maxTiendien(){
        long max=0;
        
        for(Tiendien kh:dskh){
            long tien=kh.tinhTien();
            if(tien>max){
                max=tien;
                
            }
        }
        for(Tiendien kh: dskh){
            if(kh.tinhTien()==max){
                System.out.println(kh.toString());
            }
        }
    }
    public void ghiFile(String tenFile){
        try {
            BufferedWriter bw=new BufferedWriter(new FileWriter(tenFile));
            for(Tiendien kh:dskh){
                bw.write(kh.toString());
                bw.newLine();
            }bw.close();
                   
        } catch (Exception e) {
        }
    }
   
    
}
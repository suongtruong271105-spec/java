/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bai08;

import java.util.Arrays;
import java.util.Hashtable;
import java.util.Set;

/**
 *
 * @author admin
 */
public class TD {
    private Hashtable<String,Nghia> td;
    public TD(){
        td=new Hashtable<>();
    }public void themtu(String tu,Nghia ng){
        td.put(tu, ng);
    }
    public Nghia tra(String tu){
        Nghia ynghia=td.get(tu);
        return ynghia;
    }
    public Nghia xoatu(String tu){
        return td.remove(tu);
    }
    
    public void inds(){
        Set<String> taphop=td.keySet();
        System.out.println(Arrays.toString(taphop.toArray()));
        
    }
}

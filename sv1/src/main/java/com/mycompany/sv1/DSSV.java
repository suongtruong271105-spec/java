/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sv1;

import java.util.Vector;

/**
 *
 * @author admin
 */
public class DSSV {
    private Vector ds;
    private int soSV;
public DSSV(){ 
    ds = new Vector();
    soSV=0;
}
public void them(Sv1 s)
{
if (!ds.contains(s))
ds.addElement(s);
}
public Sv1 tim(String ht)
{
for(int i=0; i<ds.size(); i++)
if (((Sv1)ds.elementAt(i)).layHoten().equals(ht))
return (Sv1)ds.elementAt(i);
return null;
}

public void xoa(String ht)
{
for(int i=0; i<ds.size(); i++)
if (((Sv1)ds.elementAt(i)).layHoten().equals(ht))
{
ds.removeElementAt(i);
return;
}

}}


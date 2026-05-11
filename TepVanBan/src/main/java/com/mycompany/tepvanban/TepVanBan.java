/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tepvanban;
   import java.io.*;
import java.util.Scanner;
/**
 *
 * @author admin
 */
 class TepVanBan {




public static void taoTep()
{
try
{
 FileOutputStream f = new FileOutputStream("songuyen.txt");

PrintWriter pw = new PrintWriter(f);
for(int i=1;i<=100;i++)
{
int k = (int) (Math.random()*1000);
pw.print(k+" ");

if (i%10==0) pw.println();
}
pw.close();
} catch(IOException e){}
}
public static void docTep()
{
try
{
FileInputStream fin = new FileInputStream("songuyen.txt");
FileOutputStream fout = new FileOutputStream("sochan.txt");
PrintWriter pw = new PrintWriter(fout);
Scanner sc = new Scanner(fin);
int d=0;
for(int i=1; i<=100; i++)
{
int k= sc.nextInt();
if(k%2==0) {pw.print(k+" "); d++;}
if(d%10==0) pw.println();

}
pw.close(); fin.close();
} catch(IOException e){}
}
public static void main(String args[])
{
taoTep();
docTep();
}

}

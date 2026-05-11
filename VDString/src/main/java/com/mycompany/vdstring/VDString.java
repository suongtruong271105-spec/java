/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.vdstring;

/**
 *
 * @author admin
 */
public class VDString {

public static int dem(String s, char c)
{ int d=0;
for(int i=0;i<s.length();i++)
if(s.charAt(i)==c) d++;

return d;
}
public static int dem(String s1, String s2) {
int n,d=0;
n=s1.indexOf(s2);
while (n>=0)
{

d++;
n=s1.indexOf(s2,n+s2.length());

}
return d; }
public static int demTu(String s)
{
s=s.trim();
if(s.isEmpty()){
    return 0;
}
String[] words=s.split("\\s+");
return words.length;
}




public static String ten(String ht)
{
int n; String kq;
ht=ht.trim();
n = ht.lastIndexOf(" ");
kq = ht.substring(n+1);
return kq;
}
public static String ho(String ht)
{
int n; String kq;
ht=ht.trim();
n = ht.indexOf(" ");
kq = ht.substring(0,n);
return kq;
}
public static void main(String args[])
{
String s="Nguyen Van Anh";
System.out.println("So ky tu a trong xau la " +
VDString.dem(s,'a'));
System.out.println("So xau \"an\" trong xau la " +
VDString.dem(s,"an"));
System.out.println("So tu trong xau la " +
VDString.demTu(s));
System.out.println("Ten la " + VDString.ten(s));
System.out.println("Ho la " + VDString.ho(s));
}
}

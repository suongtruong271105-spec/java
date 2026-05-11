/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.e;

/**
 *
 * @author admin
 */
public class E {
  public static void main(String[] args) {
int i, j, temp;
int a[] = { 3, -1, 4, 1, 5, 0};
int arrayLength = 6;
for (i = 0; i <arrayLength - 1; i++) {
for (j = i + 1; j < arrayLength; j++) {
if (a[j] > a[i]) {
temp = a[i];
a[i] = a[j];
a[j] = temp;}}}
for ( i=0;i<arrayLength;i++){
        
      System.out.println(a[i]);}}}
            
      
      
             
       

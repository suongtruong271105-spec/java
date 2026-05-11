/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jpl.l.l301_billmanagement;

import java.io.Serializable;

/**
 *
 * @author admin
 */
public class Item implements Serializable {
 private static final long serialVersionUID = 1L;
 private String productName;
 private String billCode;
 private int quantity;
 private double price;

 public Item() {
 super();
 }

 public Item(String productName, String billCode, int quantity, double price) {
 super();
 this.productName = productName;
 this.billCode = billCode;
this.quantity = quantity;
 this.price = price;
 }}

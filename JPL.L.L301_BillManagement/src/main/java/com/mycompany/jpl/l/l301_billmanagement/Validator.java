/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jpl.l.l301_billmanagement;

import java.util.regex.Pattern;

/**
 *
 * @author admin
 */
public class Validator {
    public static boolean isValidBillCode(String billCode) {
 return Pattern.matches("^(B)[0-9]{4}$", billCode);
 }
    
}

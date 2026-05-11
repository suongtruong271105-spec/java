/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jpl.l.l301_billmanagement;

import java.util.Scanner;

/**
 *
 * @author admin
 */
public class UserInputUtil {
    
public static int inputTypeInt(String value) {
 int intValue = 0;
 do {
 try {
 intValue = Integer.parseInt(value);
 } catch (Exception e) {
 System.out.println("Please input int value!");
 }
 break;
 } while (true);
 return intValue;
 }
/**
38. * Get value type float from console.
39. * 
40. * @method inputTypeFloat 
41. * @param value
42. */
 public static float inputTypeFloat(String value) {
 float floatValue = 0;
 do {
 try {
 floatValue = Float.parseFloat(value);
 } catch (Exception e) {

System.out.println("Please input float value!");

 }
 break;
 } while (true);
 return floatValue;
 }

/**
57. * Get value type double from console.
58. * 
59. * @method inputTypeDouble 
60. * @param value
61. */
 public static double inputTypeDouble(String value) {
 double doubleValue = 0;
 do {
 try {
 doubleValue = Double.parseDouble(value);
 } catch (Exception e) {
 System.out.println("Please input double value!");
}
 break;
 } while (true);
 return doubleValue;
 }

 public static String checkBillCode(Scanner scanner) {
 String billCode;

 System.out.println("Enter bill code:");
billCode = scanner.nextLine();

 while (!Validator.isValidBillCode(billCode)) {
 System.out.println("Invalid bill code: (example: B0000)");
 billCode = scanner.nextLine();
}

 return billCode;
 }
 }

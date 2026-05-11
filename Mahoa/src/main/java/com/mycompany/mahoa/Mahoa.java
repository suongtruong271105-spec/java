/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mahoa;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
/**
 *
 * @author admin
 */
public class Mahoa {
public static String encodeVowels(String text) {
        
        return text.replaceAll("a", "1")
                   .replaceAll("e", "2")
                   .replaceAll("i", "3")
                   .replaceAll("o", "4")
                   .replaceAll("u", "5")
                   .replaceAll("A", "1")
                   .replaceAll("E", "2")
                   .replaceAll("I", "3")
                   .replaceAll("O", "4")
                   .replaceAll("U", "5");
    }

    public static void encodeFile(String inputFile, String outputFile) {
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
             
            String line;
            while ((line = reader.readLine()) != null) {
                String encodedLine = encodeVowels(line);
                writer.write(encodedLine);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        String inputFile = "input.txt";
        String outputFile = "output.txt";
        
        encodeFile(inputFile, outputFile);
        System.out.println("Ma hoa hoan tat " + outputFile);
    }
   
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.minhh;

import java.io.IOException;

/**
 *
 * @author admin
 */
public class Minhh {

    public static void main(String[] args) throws IOException {
       QLHSKH ql=new QLHSKH();
       ql.docFile2("input.txt");
       ql.ghiFile("output.txt");
       ql.maxTiendien();
      
    }
}

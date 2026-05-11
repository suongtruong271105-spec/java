/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.bai4sv;

import java.util.Date;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author admin
 */
public class SVTest {
    
    public SVTest() {
    }

    @org.junit.jupiter.api.BeforeAll
    public static void setUpClass() throws Exception {
    }

    @org.junit.jupiter.api.AfterAll
    public static void tearDownClass() throws Exception {
    }

    @org.junit.jupiter.api.BeforeEach
    public void setUp() throws Exception {
    }

    @org.junit.jupiter.api.AfterEach
    public void tearDown() throws Exception {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of getHoTen method, of class SV.
     */
    @org.junit.jupiter.api.Test
    public void testGetHoTen() {
        System.out.println("getHoTen");
        SV instance = null;
        String expResult = "";
        String result = instance.getHoTen();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setHoTen method, of class SV.
     */
    @org.junit.jupiter.api.Test
    public void testSetHoTen() {
        System.out.println("setHoTen");
        String hoTen = "";
        SV instance = null;
        instance.setHoTen(hoTen);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getNgaySinh method, of class SV.
     */
    @org.junit.jupiter.api.Test
    public void testGetNgaySinh() {
        System.out.println("getNgaySinh");
        SV instance = null;
        Date expResult = null;
        Date result = instance.getNgaySinh();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setNgaySinh method, of class SV.
     */
    @org.junit.jupiter.api.Test
    public void testSetNgaySinh() {
        System.out.println("setNgaySinh");
        Date ngaySinh = null;
        SV instance = null;
        instance.setNgaySinh(ngaySinh);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getDtb method, of class SV.
     */
    @org.junit.jupiter.api.Test
    public void testGetDtb() {
        System.out.println("getDtb");
        SV instance = null;
        double expResult = 0.0;
        double result = instance.getDtb();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setDtb method, of class SV.
     */
    @org.junit.jupiter.api.Test
    public void testSetDtb() {
        System.out.println("setDtb");
        double dtb = 0.0;
        SV instance = null;
        instance.setDtb(dtb);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of hienthi method, of class SV.
     */
    @org.junit.jupiter.api.Test
    public void testHienthi() {
        System.out.println("hienthi");
        SV instance = null;
        instance.hienthi();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of layHo method, of class SV.
     */
    @org.junit.jupiter.api.Test
    public void testLayHo() {
        System.out.println("layHo");
        SV instance = null;
        String expResult = "";
        String result = instance.layHo();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of layTen method, of class SV.
     */
    @org.junit.jupiter.api.Test
    public void testLayTen() {
        System.out.println("layTen");
        SV instance = null;
        String expResult = "";
        String result = instance.layTen();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of layDem method, of class SV.
     */
    @org.junit.jupiter.api.Test
    public void testLayDem() {
        System.out.println("layDem");
        SV instance = null;
        String expResult = "";
        String result = instance.layDem();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of layTuoi method, of class SV.
     */
    @org.junit.jupiter.api.Test
    public void testLayTuoi() {
        System.out.println("layTuoi");
        SV instance = null;
        int expResult = 0;
        int result = instance.layTuoi();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of layXepLoai method, of class SV.
     */
    @org.junit.jupiter.api.Test
    public void testLayXepLoai() {
        System.out.println("layXepLoai");
        SV instance = null;
        String expResult = "";
        String result = instance.layXepLoai();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}

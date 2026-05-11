/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jpl.l.l301_billmanagement;

import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author admin
 */
public class BillDAO {
    
    List<Bill> getAll() throws SQLException;
    boolean saveBill(Bill bill) throws SQLException;
Bill findBillsByBillCode(String billCode) throws SQLException;
List<Bill> findBillsByCustomerName(String customerName) throws SQLException;
}

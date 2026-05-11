/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.jpl.l.l301_billmanagement;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 *
 * @author admin
 */
public class DBUtils {
    private static DBUtils instance;
 private Connection connection;

 private DBUtils() throws IOException, SQLException {
 Properties properties = new Properties();

 try {
 properties.load(
 DBUtils.class.getResourceAsStream("/dbCOnfig.properties"));

 String driver = properties.getProperty("driver");
 String url = properties.getProperty("url");
 String userName = properties.getProperty("userName");
 String password = properties.getProperty("password");

 Class.forName(driver);

 connection = DriverManager.getConnection(url, userName, password);

 } catch (ClassNotFoundException | SQLException | IOException e) {
 e.printStackTrace();
 }
 }
 /**
27. * Get the connection from the instance
28. * 
29. * @return {@link Connection}
30. */
 public Connection getConnection() {
 return connection;
 }

 /**
36. * Create new instance which connects with the database.
37. * 
38. * @return DBUtils
39. * @throws SQLException if connection false.
40. */
 public static DBUtils getInstance() throws SQLException, IOException {
 if (instance == null || instance.getConnection().isClosed()) {
 instance = new DBUtils();
 } return instance;
}

}

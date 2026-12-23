/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package koneksi;
import java.sql.*;

public class koneksi {
    private static Connection conn;

    public static Connection getConnection() throws SQLException {
        if (conn == null) {
            String url = "jdbc:mysql://localhost/cafe";
            String user = "root";
            String pass = "ayamgoreng";

            conn = DriverManager.getConnection(url, user, pass);
        }
        return conn;
    }
}

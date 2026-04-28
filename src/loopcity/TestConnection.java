
package loopcity;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author srilakshmi
 */
import java.sql.*;

public class TestConnection {
    public static void main(String[] args) {
        try {
            Connection c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/loopcity", // change 3307 if needed
                "root",
                "Tejas@005"
            );

            System.out.println("Connected Successfully!");

            c.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}


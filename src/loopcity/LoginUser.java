/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loopcity;

/**
 *
 * @author srilakshmi
 */


import java.sql.*;
import java.util.Scanner;

public class LoginUser {
    public static void main(String[] args) {
        try {
            Connection c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/loopcity",
                "root",
                "Tejas@005"
            );

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            PreparedStatement ps = c.prepareStatement(
                "SELECT * FROM users WHERE email=? AND password=?"
            );

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Login Successful!");
                System.out.println("Welcome " + rs.getString("name"));
                System.out.println("Role: " + rs.getString("role"));
            } else {
                System.out.println("Invalid Credentials!");
            }

            c.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

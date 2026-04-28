

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author srilakshmi
 */
package loopcity;
import java.sql.*;
import java.util.Scanner;


public class RegisterUser {
    public static void main(String[] args) {
        try {
            Connection c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/loopcity",
                "root",
                "Tejas@005"
            );

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            System.out.print("Enter Role (provider/receiver): ");
            String role = sc.nextLine();

            PreparedStatement ps = c.prepareStatement(
                "INSERT INTO users(name,email,password,role) VALUES(?,?,?,?)"
            );

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, role);

            ps.executeUpdate();

            System.out.println("User Registered Successfully!");

            c.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
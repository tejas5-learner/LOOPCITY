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

public class AddMaterial {
    public static void main(String[] args) {
        try {
            Connection c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/loopcity",
                "root",
                "Tejas@005"
            );

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Your User ID: ");
            int userId = sc.nextInt();
            sc.nextLine(); // clear buffer

            System.out.print("Enter Material Name: ");
            String material = sc.nextLine();

            System.out.print("Enter Quantity: ");
            float quantity = sc.nextFloat();
            sc.nextLine();

            System.out.print("Enter Condition: ");
            String condition = sc.nextLine();

            PreparedStatement ps = c.prepareStatement(
                "INSERT INTO materials(user_id, material_name, quantity, condition_type) VALUES(?,?,?,?)"
            );

            ps.setInt(1, userId);
            ps.setString(2, material);
            ps.setFloat(3, quantity);
            ps.setString(4, condition);

            ps.executeUpdate();

            System.out.println("Material Added Successfully!");

            c.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
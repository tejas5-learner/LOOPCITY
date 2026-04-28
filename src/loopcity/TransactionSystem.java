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

public class TransactionSystem {
    public static void main(String[] args) {
        try {
            Connection c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/loopcity",
                "root",
                "Tejas@005"
            );

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Material ID: ");
            int materialId = sc.nextInt();

            System.out.print("Enter Provider ID: ");
            int providerId = sc.nextInt();

            System.out.print("Enter Receiver ID: ");
            int receiverId = sc.nextInt();

            System.out.print("Enter Quantity: ");
            float quantity = sc.nextFloat();

            // Insert transaction
            PreparedStatement ps = c.prepareStatement(
                "INSERT INTO transactions(material_id, provider_id, receiver_id, quantity, status) VALUES(?,?,?,?,?)"
            );

            ps.setInt(1, materialId);
            ps.setInt(2, providerId);
            ps.setInt(3, receiverId);
            ps.setFloat(4, quantity);
            ps.setString(5, "completed");

            ps.executeUpdate();

            // Update material status
            PreparedStatement ps2 = c.prepareStatement(
                "UPDATE materials SET status='unavailable' WHERE material_id=?"
            );

            ps2.setInt(1, materialId);
            ps2.executeUpdate();

            System.out.println("Transaction Successful!");

            c.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

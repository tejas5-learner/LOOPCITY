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

public class CarbonTracking {
    public static void main(String[] args) {
        try {
            Connection c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/loopcity",
                "root",
                "Tejas@005"
            );

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Transaction ID: ");
            int transactionId = sc.nextInt();

            System.out.print("Enter Quantity: ");
            float quantity = sc.nextFloat();
            sc.nextLine(); // clear buffer

            System.out.print("Enter Material Type (plastic/paper/glass/metal/ewaste): ");
            String type = sc.nextLine();

            // Step 1: Get emission factor from DB
            PreparedStatement ps1 = c.prepareStatement(
                "SELECT factor FROM emission_factors WHERE material_type=?"
            );

            ps1.setString(1, type.toLowerCase());

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {
                float factor = rs.getFloat("factor");

                // Step 2: Calculate CO2 saved
                float co2 = quantity * factor;

                // Step 3: Insert into carbon_savings table
                PreparedStatement ps2 = c.prepareStatement(
                    "INSERT INTO carbon_savings(transaction_id, co2_saved) VALUES(?,?)"
                );

                ps2.setInt(1, transactionId);
                ps2.setFloat(2, co2);

                ps2.executeUpdate();

                System.out.println("CO2 Saved: " + co2 + " kg");

            } else {
                System.out.println("Material not found! Please enter valid type.");
            }

            c.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
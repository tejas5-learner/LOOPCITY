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

public class ViewMaterials {
    public static void main(String[] args) {
        try {
            Connection c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/loopcity",
                "root",
                "Tejas@005"
            );

            Statement st = c.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT * FROM materials WHERE status='available'"
            );

            System.out.println("Available Materials:\n");

            while (rs.next()) {
                System.out.println("Material ID: " + rs.getInt("material_id"));
                System.out.println("User ID: " + rs.getInt("user_id"));
                System.out.println("Material: " + rs.getString("material_name"));
                System.out.println("Quantity: " + rs.getFloat("quantity"));
                System.out.println("Condition: " + rs.getString("condition_type"));
                System.out.println("---------------------------");
            }

            c.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

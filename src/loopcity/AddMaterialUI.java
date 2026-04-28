/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package loopcity;

/**
 *
 * @author srilakshmi
 */


import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class AddMaterialUI extends JFrame {

    JTextField materialField, quantityField, conditionField;
    int userId;

    public AddMaterialUI(int userId) {
        this.userId = userId;

        setTitle("Add Material");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(240, 255, 240));

        JLabel title = new JLabel("Add Material");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(130, 20, 200, 30);
        add(title);

        addLabel("Material:", 60, 80);
        materialField = addField(160, 80);

        addLabel("Quantity:", 60, 120);
        quantityField = addField(160, 120);

        addLabel("Condition:", 60, 160);
        conditionField = addField(160, 160);

        JButton addBtn = new JButton("Add");
        addBtn.setBounds(140, 210, 120, 30);
        add(addBtn);

        addBtn.addActionListener(e -> addMaterial());
    }

    void addMaterial() {
        try {
            Connection c = DBConnection.getConnection();

            PreparedStatement ps = c.prepareStatement(
                "INSERT INTO materials(user_id,material_name,quantity,condition_type) VALUES(?,?,?,?)"
            );

            ps.setInt(1, userId);
            ps.setString(2, materialField.getText());
            ps.setFloat(3, Float.parseFloat(quantityField.getText()));
            ps.setString(4, conditionField.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Material Added!");

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    // helper methods
    void addLabel(String text, int x, int y) {
        JLabel label = new JLabel(text);
        label.setBounds(x, y, 100, 25);
        add(label);
    }

    JTextField addField(int x, int y) {
        JTextField field = new JTextField();
        field.setBounds(x, y, 160, 25);
        add(field);
        return field;
    }
}
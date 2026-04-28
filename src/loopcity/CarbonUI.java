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

public class CarbonUI extends JFrame {

    JTextField transIdField, quantityField, typeField;

    public CarbonUI() {

        setTitle("CO2 Tracking");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(240, 255, 240));

        JLabel title = new JLabel("CO2 Tracking");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(130, 20, 200, 30);
        add(title);

        addLabel("Transaction ID:", 50, 80);
        transIdField = addField(180, 80);

        addLabel("Quantity:", 50, 120);
        quantityField = addField(180, 120);

        addLabel("Material Type:", 50, 160);
        typeField = addField(180, 160);

        JButton btn = new JButton("Calculate");
        btn.setBounds(140, 210, 120, 30);
        add(btn);

        btn.addActionListener(e -> calculate());
    }

    void calculate() {
        try {
            Connection c = DBConnection.getConnection();

            PreparedStatement ps = c.prepareStatement(
                "SELECT factor FROM emission_factors WHERE material_type=?"
            );

            ps.setString(1, typeField.getText());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                float factor = rs.getFloat("factor");
                float co2 = Float.parseFloat(quantityField.getText()) * factor;

                JOptionPane.showMessageDialog(this, "CO2 Saved: " + co2 + " kg");
            } else {
                JOptionPane.showMessageDialog(this, "Material not found!");
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    void addLabel(String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 120, 25);
        add(l);
    }

    JTextField addField(int x, int y) {
        JTextField f = new JTextField();
        f.setBounds(x, y, 150, 25);
        add(f);
        return f;
    }
}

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
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ViewMaterialsUI extends JFrame {

    JTable table;

    public ViewMaterialsUI() {
        setTitle("View Materials");
        setSize(500,300);
        setLayout(new BorderLayout());

        table = new JTable();
        JScrollPane scroll = new JScrollPane(table);

        JButton loadBtn = new JButton("Load Materials");

        add(scroll, BorderLayout.CENTER);
        add(loadBtn, BorderLayout.SOUTH);

        loadBtn.addActionListener(e -> loadData());
    }

    void loadData() {
        try {
            Connection c = DBConnection.getConnection();

            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM materials");

            DefaultTableModel model = new DefaultTableModel();
            model.addColumn("ID");
            model.addColumn("User ID");
            model.addColumn("Material");
            model.addColumn("Quantity");
            model.addColumn("Condition");
            model.addColumn("Status");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("material_id"),
                    rs.getInt("user_id"),
                    rs.getString("material_name"),
                    rs.getFloat("quantity"),
                    rs.getString("condition_type"),
                    rs.getString("status")
                });
            }

            table.setModel(model);

            c.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
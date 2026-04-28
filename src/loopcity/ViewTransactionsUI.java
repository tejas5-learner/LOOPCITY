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

public class ViewTransactionsUI extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewTransactionsUI() {

        setTitle("Transaction History");
        setSize(600, 400);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Material ID");
        model.addColumn("Provider");
        model.addColumn("Receiver");
        model.addColumn("Quantity");
        model.addColumn("Status");

        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        add(sp, BorderLayout.CENTER);

        JButton loadBtn = new JButton("Load Transactions");
        add(loadBtn, BorderLayout.SOUTH);

        loadBtn.addActionListener(e -> loadData());
    }

    void loadData() {
        try {
            Connection c = DBConnection.getConnection();

            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM transactions");

            model.setRowCount(0);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("transaction_id"),
                    rs.getInt("material_id"),
                    rs.getInt("provider_id"),
                    rs.getInt("receiver_id"),
                    rs.getFloat("quantity"),
                    rs.getString("status")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

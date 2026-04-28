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

public class ViewUsersUI extends JFrame {

    JTextArea area;

    public ViewUsersUI() {

        setTitle("Users List");
        setSize(400,300);
        setLayout(null);
        setLocationRelativeTo(null);

        area = new JTextArea();
        area.setBounds(20,20,350,200);
        add(area);

        JButton btn = new JButton("Load Users");
        btn.setBounds(120,230,150,30);
        add(btn);

        btn.addActionListener(e -> loadUsers());
    }

    void loadUsers() {
        try {
            Connection c = DBConnection.getConnection();

            Statement st = c.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM users");

            area.setText("");

            while(rs.next()) {
                area.append(
                    "ID: " + rs.getInt("user_id") +
                    " | Name: " + rs.getString("name") +
                    " | Role: " + rs.getString("role") + "\n"
                );
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
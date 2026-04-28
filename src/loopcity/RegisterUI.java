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

public class RegisterUI extends JFrame {

    JTextField nameField, emailField;
    JPasswordField passwordField;
    JComboBox<String> roleBox;

    public RegisterUI() {

        setTitle("Register");
        setSize(400, 350);
        setLayout(null);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(240, 255, 240));

        // Title
        JLabel title = new JLabel("Register");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(150, 20, 150, 30);
        add(title);

        // Name
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 80, 80, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(150, 80, 180, 25);
        add(nameField);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 120, 80, 25);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(150, 120, 180, 25);
        add(emailField);

        // Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 160, 80, 25);
        add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 160, 180, 25);
        add(passwordField);

        // Role Dropdown
        JLabel roleLabel = new JLabel("Role:");
        roleLabel.setBounds(50, 200, 80, 25);
        add(roleLabel);

        roleBox = new JComboBox<>(new String[]{"provider","receiver"});
        roleBox.setBounds(150, 200, 180, 25);
        add(roleBox);

        // Buttons
        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(90, 260, 100, 30);
        add(registerBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(200, 260, 100, 30);
        add(backBtn);

        // Actions
        registerBtn.addActionListener(e -> register());
        backBtn.addActionListener(e -> {
            new LoginUI().setVisible(true);
            dispose();
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    void register() {
        try {
            System.out.println("Connecting...");
            Connection c = DBConnection.getConnection();
            System.out.println("Connected!");

            PreparedStatement ps = c.prepareStatement(
                "INSERT INTO users(name,email,password,role) VALUES(?,?,?,?)"
            );

            ps.setString(1, nameField.getText());
            ps.setString(2, emailField.getText());

            String password = new String(passwordField.getPassword());
            ps.setString(3, password);

           
            ps.setString(4, roleBox.getSelectedItem().toString());

            System.out.println("Executing query...");
            ps.executeUpdate();
            System.out.println("Inserted!");

            JOptionPane.showMessageDialog(this, "Registered Successfully!");

            new LoginUI().setVisible(true);
            dispose();

        } catch(Exception e) {
            e.printStackTrace(); // IMPORTANT
        }
    }
}
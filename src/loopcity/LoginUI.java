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

public class LoginUI extends JFrame {

    JTextField emailField;
    JPasswordField passwordField;

    public LoginUI() {

        setTitle("LoopCity Login");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(240, 255, 240));

        // Title
        JLabel title = new JLabel("LoopCity Login");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(120, 20, 200, 30);
        add(title);

        // Email
        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 80, 80, 25);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(140, 80, 180, 25);
        add(emailField);

        // Password
        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 120, 80, 25);
        add(passLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(140, 120, 180, 25);
        add(passwordField);

        // Buttons
        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(90, 180, 100, 30);
        add(loginBtn);

        JButton registerBtn = new JButton("Register");
        registerBtn.setBounds(200, 180, 100, 30);
        add(registerBtn);

        // Actions
        loginBtn.addActionListener(e -> login());
        registerBtn.addActionListener(e -> {
            new RegisterUI().setVisible(true);
            dispose();
        });

        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    void login() {
        try {
            System.out.println("Connecting...");
            Connection c = DBConnection.getConnection();
            System.out.println("Connected!");

            String email = emailField.getText();

            // ✅ FIXED PASSWORD
            String password = new String(passwordField.getPassword());

            PreparedStatement ps = c.prepareStatement(
                "SELECT * FROM users WHERE email=? AND password=?"
            );

            ps.setString(1, email);
            ps.setString(2, password);

            System.out.println("Checking credentials...");
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                int userId = rs.getInt("user_id");

                JOptionPane.showMessageDialog(this, "Login Successful!");

                new DashboardUI(userId).setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Email or Password!");
            }

        } catch (Exception e) {
            e.printStackTrace(); // IMPORTANT
        }
    }

    public static void main(String[] args) {
        new LoginUI().setVisible(true);
    }
}
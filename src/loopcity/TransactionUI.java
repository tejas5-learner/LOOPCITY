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

public class TransactionUI extends JFrame {

    JTextField materialIdField, quantityField;
    int receiverId;

    public TransactionUI(int userId) {
        this.receiverId = userId;

        setTitle("Transaction");
        setSize(400, 300);
        setLayout(null);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(240, 255, 240));

        JLabel title = new JLabel("Transaction");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(140, 20, 200, 30);
        add(title);

        addLabel("Material ID:", 60, 80);
        materialIdField = addField(160, 80);

        addLabel("Quantity:", 60, 120);
        quantityField = addField(160, 120);

        JButton btn = new JButton("Submit");
        btn.setBounds(140, 180, 120, 30);
        add(btn);

        btn.addActionListener(e -> transact());
    }

    void transact() {
        try {
            Connection c = DBConnection.getConnection();

            int materialId = Integer.parseInt(materialIdField.getText());
            float requestedQty = Float.parseFloat(quantityField.getText());

            // 🔥 Get provider ID + available quantity
            PreparedStatement psGet = c.prepareStatement(
                "SELECT user_id, quantity FROM materials WHERE material_id=?"
            );
            psGet.setInt(1, materialId);

            ResultSet rsGet = psGet.executeQuery();

            int providerId = 0;
            float availableQty = 0;

            if (rsGet.next()) {
                providerId = rsGet.getInt("user_id");
                availableQty = rsGet.getFloat("quantity");
            } else {
                JOptionPane.showMessageDialog(this, "Material not found!");
                return;
            }

            // ❌ Not enough stock
            if (requestedQty > availableQty) {
                JOptionPane.showMessageDialog(this, "Not enough quantity!");
                return;
            }

            float remaining = availableQty - requestedQty;

            // 🔥 Insert transaction + get ID
            PreparedStatement ps = c.prepareStatement(
                "INSERT INTO transactions(material_id, provider_id, receiver_id, quantity, status) VALUES(?,?,?,?,?)",
                Statement.RETURN_GENERATED_KEYS
            );

            ps.setInt(1, materialId);
            ps.setInt(2, providerId);
            ps.setInt(3, receiverId);
            ps.setFloat(4, requestedQty);
            ps.setString(5, "completed");

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            int transactionId = 0;
            if (rs.next()) {
                transactionId = rs.getInt(1);
            }

            // 🔥 Update material quantity
            PreparedStatement psUpdate = c.prepareStatement(
                "UPDATE materials SET quantity=?, status=? WHERE material_id=?"
            );

            psUpdate.setFloat(1, remaining);

            if (remaining == 0) {
                psUpdate.setString(2, "unavailable");
            } else {
                psUpdate.setString(2, "available");
            }

            psUpdate.setInt(3, materialId);
            psUpdate.executeUpdate();

            JOptionPane.showMessageDialog(this,"Transaction Successful!\n" +
                    "Transaction ID: " + transactionId + "\n" + "Producer ID: " + providerId + "\n" +
    "Receiver ID: " + receiverId + "\n" +
    "Status: completed\n" +
    "Remaining Quantity: " + remaining + " kg"
);

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    void addLabel(String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 100, 25);
        add(l);
    }

    JTextField addField(int x, int y) {
        JTextField f = new JTextField();
        f.setBounds(x, y, 160, 25);
        add(f);
        return f;
    }
}
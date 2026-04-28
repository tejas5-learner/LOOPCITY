package loopcity;

import javax.swing.*;
import java.awt.*;

public class DashboardUI extends JFrame {

    int userId;

    public DashboardUI(int userId) {
        this.userId = userId;

        setTitle("Dashboard");
        setSize(400, 400);
        setLayout(null);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(240, 255, 240));

        JLabel title = new JLabel("Dashboard");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(140, 20, 200, 30);
        add(title);

        JButton addBtn = new JButton("Add Material");
        addBtn.setBounds(110, 80, 180, 35);
        add(addBtn);

        JButton viewBtn = new JButton("View Materials");
        viewBtn.setBounds(110, 130, 180, 35);
        add(viewBtn);

        JButton transBtn = new JButton("Transaction");
        transBtn.setBounds(110, 180, 180, 35);
        add(transBtn);

        JButton co2Btn = new JButton("CO2 Tracking");
        co2Btn.setBounds(110, 230, 180, 35);
        add(co2Btn);

        JButton usersBtn = new JButton("View Users");
        usersBtn.setBounds(110, 280, 180, 35);
        add(usersBtn);
        
        JButton transHistoryBtn = new JButton("Transaction History");
        transHistoryBtn.setBounds(110, 330, 180, 35);
        add(transHistoryBtn);



        // Actions
        addBtn.addActionListener(e -> new AddMaterialUI(userId).setVisible(true));
        viewBtn.addActionListener(e -> new ViewMaterialsUI().setVisible(true));
        transBtn.addActionListener(e -> new TransactionUI(userId).setVisible(true));
        co2Btn.addActionListener(e -> new CarbonUI().setVisible(true));
        usersBtn.addActionListener(e -> new ViewUsersUI().setVisible(true));
        transHistoryBtn.addActionListener(e -> new ViewTransactionsUI().setVisible(true));

        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
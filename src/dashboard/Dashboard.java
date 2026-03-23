package dashboard;

import javax.swing.*;
import java.awt.*;
import menu.MenuManagement;
import order.OrderSystem;
import billing.BillingSystem;
import inventory.InventoryManagement;
import table.TableReservation;

public class Dashboard extends JFrame {

    JButton menuBtn, orderBtn, billingBtn, inventoryBtn, tableBtn;

    public Dashboard() {

        setTitle("Restaurant Management System");
        setSize(1000,600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Background Image
        ImageIcon bgIcon = new ImageIcon("images/bg5.jpg");
        Image bgImg = bgIcon.getImage().getScaledInstance(1000,600,Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(bgImg));
        background.setLayout(null);
        setContentPane(background);

        // Title
        JLabel title = new JLabel("Restaurant Management Dashboard");
        title.setFont(new Font("Segoe UI",Font.BOLD,28));
        title.setForeground(Color.WHITE);
        title.setBounds(250,30,500,40);
        background.add(title);

        // Buttons (Clean Layout)
        menuBtn = createButton("Menu Management","images/1.png");
        menuBtn.setBounds(150,130,200,150);
        background.add(menuBtn);

        orderBtn = createButton("Take Order","images/2.png");
        orderBtn.setBounds(400,130,200,150);
        background.add(orderBtn);

        billingBtn = createButton("Billing","images/3.png");
        billingBtn.setBounds(650,130,200,150);
        background.add(billingBtn);

        inventoryBtn = createButton("Inventory","images/4.png");
        inventoryBtn.setBounds(250,320,200,150);
        background.add(inventoryBtn);

        tableBtn = createButton("Table Reservation","images/menu.jpg");
        tableBtn.setBounds(550,320,250,150);
        background.add(tableBtn);

        // Button Click Events
        menuBtn.addActionListener(e -> openMenu());
        orderBtn.addActionListener(e -> openOrder());
        billingBtn.addActionListener(e -> openBilling());
        inventoryBtn.addActionListener(e -> openInventory());
        tableBtn.addActionListener(e -> openTable());

        setVisible(true);
    }


    JButton createButton(String text, String iconPath) {

        ImageIcon icon = new ImageIcon(iconPath);
        Image img = icon.getImage().getScaledInstance(90, 90, Image.SCALE_SMOOTH);

        JButton btn = new JButton(text, new ImageIcon(img));

        // Text position
        btn.setHorizontalTextPosition(JButton.CENTER);
        btn.setVerticalTextPosition(JButton.BOTTOM);

        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setForeground(Color.WHITE);


        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setOpaque(false);


        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setForeground(new Color(255,215,0)); // gold
                btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setForeground(Color.WHITE);
            }
        });

        return btn;
    }

    // Button Functions

    void openMenu() {
        new MenuManagement();
    }

    void openOrder() {
        new OrderSystem();
    }

    void openBilling() {
        new BillingSystem(0); // ✅ pass default value
    }

    void openInventory() {
        new InventoryManagement();
    }

    void openTable() {
        new TableReservation();
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}
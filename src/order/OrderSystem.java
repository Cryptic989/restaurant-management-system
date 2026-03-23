package order;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import database.DBConnection;
import billing.BillingSystem;

public class OrderSystem extends JFrame {

    JComboBox<String> itemBox;
    JTextField price, qty;
    JTable table;
    DefaultTableModel model;
    JLabel totalLabel;

    double totalBill = 0;

    public OrderSystem(){

        setTitle("Restaurant Order System");
        setSize(700,500);
        setLayout(null);

        getContentPane().setBackground(new Color(245,245,245));

        JLabel title = new JLabel("Order System");
        title.setFont(new Font("Segoe UI",Font.BOLD,20));
        title.setBounds(260,10,200,30);
        add(title);

        JLabel l1 = new JLabel("Item");
        l1.setBounds(50,60,80,25);
        add(l1);

        itemBox = new JComboBox<>();
        itemBox.setBounds(120,60,150,25);
        add(itemBox);

        JLabel l2 = new JLabel("Price");
        l2.setBounds(50,100,80,25);
        add(l2);

        price = new JTextField();
        price.setBounds(120,100,150,25);
        price.setEditable(false);
        add(price);

        JLabel l3 = new JLabel("Quantity");
        l3.setBounds(50,140,80,25);
        add(l3);

        qty = new JTextField();
        qty.setBounds(120,140,150,25);
        add(qty);

        JButton addBtn = new JButton("Add Item");
        addBtn.setBounds(120,180,120,30);
        add(addBtn);

        // Table
        model = new DefaultTableModel();
        model.addColumn("Item");
        model.addColumn("Price");
        model.addColumn("Quantity");
        model.addColumn("Total");

        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(300,60,350,250);
        add(sp);

        totalLabel = new JLabel("Total Bill: ₹0");
        totalLabel.setFont(new Font("Segoe UI",Font.BOLD,16));
        totalLabel.setBounds(300,330,200,30);
        add(totalLabel);

        JButton billBtn = new JButton("Generate Bill");
        billBtn.setBounds(300,370,150,30);
        add(billBtn);

        loadItems();

        itemBox.addActionListener(e -> fetchPrice());

        addBtn.addActionListener(e -> addItem());

        // 🔥 UPDATED BUTTON ACTION
        billBtn.addActionListener(e -> generateBill());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    void loadItems(){

        try{
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT item_name FROM menu_items");

            while(rs.next()){
                itemBox.addItem(rs.getString("item_name"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    void fetchPrice(){

        try{
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT price FROM menu_items WHERE item_name=?"
            );

            ps.setString(1,itemBox.getSelectedItem().toString());

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                price.setText(rs.getString("price"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    void addItem(){

        String item = itemBox.getSelectedItem().toString();

        double pr = Double.parseDouble(price.getText());
        int quantity = Integer.parseInt(qty.getText());

        double total = pr * quantity;

        model.addRow(new Object[]{
                item, pr, quantity, total
        });

        totalBill += total;

        totalLabel.setText("Total Bill: ₹"+totalBill);
    }

    // 🔥 NEW METHOD (IMPORTANT)
    void generateBill(){

        try{

            Connection con = DBConnection.getConnection();

            // Save each row into orders table
            for(int i=0; i<model.getRowCount(); i++){

                String item = model.getValueAt(i,0).toString();
                int quantity = Integer.parseInt(model.getValueAt(i,2).toString());
                double total = Double.parseDouble(model.getValueAt(i,3).toString());

                PreparedStatement ps = con.prepareStatement(
                        "INSERT INTO orders(item_name,quantity,total,date) VALUES(?,?,?,CURDATE())"
                );

                ps.setString(1,item);
                ps.setInt(2,quantity);
                ps.setDouble(3,total);

                ps.executeUpdate();
            }

            // Open Billing Screen
            new BillingSystem(totalBill);

            dispose();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
package reports;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class Reports extends JFrame {

    JTable table;
    DefaultTableModel model;
    JLabel totalOrders, totalRevenue;

    public Reports(){

        setTitle("Sales Reports");
        setSize(800,500);
        setLayout(null);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(245,245,245));

        JLabel title = new JLabel("Restaurant Sales Report");
        title.setFont(new Font("Segoe UI",Font.BOLD,22));
        title.setBounds(250,10,300,30);
        add(title);

        totalOrders = new JLabel("Total Orders: 0");
        totalOrders.setBounds(50,60,200,25);
        add(totalOrders);

        totalRevenue = new JLabel("Total Revenue: ₹0");
        totalRevenue.setBounds(250,60,200,25);
        add(totalRevenue);

        JButton loadBtn = new JButton("Load Report");
        loadBtn.setBounds(500,60,150,30);
        add(loadBtn);

        // Table
        model = new DefaultTableModel();
        model.addColumn("Order ID");
        model.addColumn("Item");
        model.addColumn("Quantity");
        model.addColumn("Total");
        model.addColumn("Date");

        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(50,120,700,300);
        add(sp);

        loadBtn.addActionListener(e -> loadReport());

        setVisible(true);
    }

    void loadReport(){

        try{

            model.setRowCount(0);

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM orders");

            int count = 0;
            double revenue = 0;

            while(rs.next()){

                int id = rs.getInt("id");
                String item = rs.getString("item_name");
                int qty = rs.getInt("quantity");
                double total = rs.getDouble("total");
                String date = rs.getString("date");

                model.addRow(new Object[]{id,item,qty,total,date});

                count++;
                revenue += total;
            }

            totalOrders.setText("Total Orders: " + count);
            totalRevenue.setText("Total Revenue: ₹" + revenue);

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Reports();
    }
}

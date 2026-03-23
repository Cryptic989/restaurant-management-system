package inventory;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class InventoryManagement extends JFrame {

    JTextField name, qty, price;
    JTable table;
    DefaultTableModel model;

    public InventoryManagement(){

        setTitle("Inventory Management");
        setSize(700,500);
        setLayout(null);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(245,245,245));

        JLabel title = new JLabel("Inventory Management");
        title.setFont(new Font("Segoe UI",Font.BOLD,20));
        title.setBounds(250,10,250,30);
        add(title);

        // Item Name
        JLabel l1 = new JLabel("Item Name");
        l1.setBounds(40,60,100,25);
        add(l1);

        name = new JTextField();
        name.setBounds(140,60,150,25);
        add(name);

        // Quantity
        JLabel l2 = new JLabel("Quantity");
        l2.setBounds(40,100,100,25);
        add(l2);

        qty = new JTextField();
        qty.setBounds(140,100,150,25);
        add(qty);

        // Price
        JLabel l3 = new JLabel("Price");
        l3.setBounds(40,140,100,25);
        add(l3);

        price = new JTextField();
        price.setBounds(140,140,150,25);
        add(price);

        // Buttons
        JButton addBtn = new JButton("Add");
        addBtn.setBounds(40,190,80,30);
        add(addBtn);

        JButton updateBtn = new JButton("Update");
        updateBtn.setBounds(130,190,80,30);
        add(updateBtn);

        JButton deleteBtn = new JButton("Delete");
        deleteBtn.setBounds(220,190,80,30);
        add(deleteBtn);

        // Table
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Item Name");
        model.addColumn("Quantity");
        model.addColumn("Price");

        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(320,60,350,300);
        add(sp);

        // Load data
        loadInventory();

        // Actions
        addBtn.addActionListener(e -> addItem());
        updateBtn.addActionListener(e -> updateItem());
        deleteBtn.addActionListener(e -> deleteItem());

        table.getSelectionModel().addListSelectionListener(e -> fillFields());

        setVisible(true);
    }

    void loadInventory(){

        try{

            model.setRowCount(0);

            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM inventory");

            while(rs.next()){

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("item_name"),
                        rs.getInt("quantity"),
                        rs.getDouble("price")
                });

            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    void addItem(){

        try{

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO inventory(item_name,quantity,price) VALUES(?,?,?)"
            );

            ps.setString(1,name.getText());
            ps.setInt(2,Integer.parseInt(qty.getText()));
            ps.setDouble(3,Double.parseDouble(price.getText()));

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Item Added");

            loadInventory();

            name.setText("");
            qty.setText("");
            price.setText("");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    void updateItem(){

        int row = table.getSelectedRow();

        if(row == -1){
            JOptionPane.showMessageDialog(this,"Select item to update");
            return;
        }

        int id = Integer.parseInt(model.getValueAt(row,0).toString());

        try{

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE inventory SET item_name=?,quantity=?,price=? WHERE id=?"
            );

            ps.setString(1,name.getText());
            ps.setInt(2,Integer.parseInt(qty.getText()));
            ps.setDouble(3,Double.parseDouble(price.getText()));
            ps.setInt(4,id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Item Updated");

            loadInventory();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    void deleteItem(){

        int row = table.getSelectedRow();

        if(row == -1){
            JOptionPane.showMessageDialog(this,"Select item to delete");
            return;
        }

        int id = Integer.parseInt(model.getValueAt(row,0).toString());

        try{

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM inventory WHERE id=?"
            );

            ps.setInt(1,id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Item Deleted");

            loadInventory();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    void fillFields(){

        int row = table.getSelectedRow();

        if(row >= 0){

            name.setText(model.getValueAt(row,1).toString());
            qty.setText(model.getValueAt(row,2).toString());
            price.setText(model.getValueAt(row,3).toString());

        }
    }

    public static void main(String[] args) {
        new InventoryManagement();
    }
}

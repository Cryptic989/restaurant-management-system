package menu;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class MenuManagement extends JFrame {

    JTextField name, price, category, search;
    JTable table;
    DefaultTableModel model;

    public MenuManagement(){

        setTitle("Menu Management");
        setSize(800,550);
        setLayout(null);

        getContentPane().setBackground(new Color(2, 2, 2));

        JLabel title = new JLabel("Restaurant Menu Management");
        title.setFont(new Font("Segoe UI",Font.BOLD,20));
        title.setBounds(260,10,300,30);
        add(title);

        // Item Name
        JLabel l1 = new JLabel("Item Name");
        l1.setBounds(40,60,100,25);
        add(l1);

        name = new JTextField();
        name.setBounds(140,60,150,25);
        add(name);

        // Price
        JLabel l2 = new JLabel("Price");
        l2.setBounds(40,100,100,25);
        add(l2);

        price = new JTextField();
        price.setBounds(140,100,150,25);
        add(price);

        // Category
        JLabel l3 = new JLabel("Category");
        l3.setBounds(40,140,100,25);
        add(l3);

        category = new JTextField();
        category.setBounds(140,140,150,25);
        add(category);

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

        // Search
        JLabel s = new JLabel("Search");
        s.setBounds(330,60,60,25);
        add(s);

        search = new JTextField();
        search.setBounds(390,60,180,25);
        add(search);

        JButton searchBtn = new JButton("Search");
        searchBtn.setBounds(580,60,90,25);
        add(searchBtn);

        // Table
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Item Name");
        model.addColumn("Price");
        model.addColumn("Category");

        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(330,100,430,200);
        add(sp);

        // Food Images Preview
        addFoodImages();

        // Load Menu
        loadMenu();

        // Button Actions
        addBtn.addActionListener(e -> addItem());
        updateBtn.addActionListener(e -> updateItem());
        deleteBtn.addActionListener(e -> deleteItem());
        searchBtn.addActionListener(e -> searchItem());

        table.getSelectionModel().addListSelectionListener(e -> fillFields());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    void addFoodImages(){

        ImageIcon burger = new ImageIcon("images/burger.jfif");
        Image bimg = burger.getImage().getScaledInstance(80,80,Image.SCALE_SMOOTH);
        JLabel b = new JLabel(new ImageIcon(bimg));
        b.setBounds(100,300,80,80);
        add(b);

        JLabel bt = new JLabel("Burger - ₹120");
        bt.setBounds(90,380,100,20);
        add(bt);

        ImageIcon pizza = new ImageIcon("images/pizza.jfif");
        Image pimg = pizza.getImage().getScaledInstance(80,80,Image.SCALE_SMOOTH);
        JLabel p = new JLabel(new ImageIcon(pimg));
        p.setBounds(220,300,80,80);
        add(p);

        JLabel pt = new JLabel("Pizza - ₹250");
        pt.setBounds(215,380,100,20);
        add(pt);

        ImageIcon coffee = new ImageIcon("images/pasta1.jfif");
        Image cimg = coffee.getImage().getScaledInstance(80,80,Image.SCALE_SMOOTH);
        JLabel c = new JLabel(new ImageIcon(cimg));
        c.setBounds(340,300,80,80);
        add(c);

        JLabel ct = new JLabel("pasta - ₹80");
        ct.setBounds(335,380,100,20);
        add(ct);

    }

    void loadMenu(){

        try{

            model.setRowCount(0);

            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM menu_items");

            while(rs.next()){

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("item_name"),
                        rs.getDouble("price"),
                        rs.getString("category")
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
                    "INSERT INTO menu_items(item_name,price,category) VALUES(?,?,?)"
            );

            ps.setString(1,name.getText());
            ps.setDouble(2,Double.parseDouble(price.getText()));
            ps.setString(3,category.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Item Added");

            loadMenu();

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
                    "UPDATE menu_items SET item_name=?,price=?,category=? WHERE id=?"
            );

            ps.setString(1,name.getText());
            ps.setDouble(2,Double.parseDouble(price.getText()));
            ps.setString(3,category.getText());
            ps.setInt(4,id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Item Updated");

            loadMenu();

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
                    "DELETE FROM menu_items WHERE id=?"
            );

            ps.setInt(1,id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Item Deleted");

            loadMenu();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    void searchItem(){

        try{

            model.setRowCount(0);

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM menu_items WHERE item_name LIKE ?"
            );

            ps.setString(1,"%"+search.getText()+"%");

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("item_name"),
                        rs.getDouble("price"),
                        rs.getString("category")
                });

            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    void fillFields(){

        int row = table.getSelectedRow();

        if(row >= 0){

            name.setText(model.getValueAt(row,1).toString());
            price.setText(model.getValueAt(row,2).toString());
            category.setText(model.getValueAt(row,3).toString());

        }
    }

    public static void main(String[] args) {

        new MenuManagement();

    }
}
package table;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import database.DBConnection;

public class TableReservation extends JFrame {

    JTextField name, tableNo, date, time;
    JTable table;
    DefaultTableModel model;

    public TableReservation(){

        setTitle("Table Reservation");
        setSize(700,500);
        setLayout(null);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(245,245,245));

        JLabel title = new JLabel("Table Reservation System");
        title.setFont(new Font("Segoe UI",Font.BOLD,20));
        title.setBounds(220,10,300,30);
        add(title);

        // Customer Name
        JLabel l1 = new JLabel("Customer Name");
        l1.setBounds(40,60,120,25);
        add(l1);

        name = new JTextField();
        name.setBounds(160,60,150,25);
        add(name);

        // Table No
        JLabel l2 = new JLabel("Table No");
        l2.setBounds(40,100,120,25);
        add(l2);

        tableNo = new JTextField();
        tableNo.setBounds(160,100,150,25);
        add(tableNo);

        // Date
        JLabel l3 = new JLabel("Date");
        l3.setBounds(40,140,120,25);
        add(l3);

        date = new JTextField("YYYY-MM-DD");
        date.setBounds(160,140,150,25);
        add(date);

        // Time
        JLabel l4 = new JLabel("Time");
        l4.setBounds(40,180,120,25);
        add(l4);

        time = new JTextField("HH:MM");
        time.setBounds(160,180,150,25);
        add(time);

        // Buttons
        JButton addBtn = new JButton("Reserve");
        addBtn.setBounds(40,230,90,30);
        add(addBtn);

        JButton updateBtn = new JButton("Update");
        updateBtn.setBounds(140,230,90,30);
        add(updateBtn);

        JButton deleteBtn = new JButton("Cancel");
        deleteBtn.setBounds(240,230,90,30);
        add(deleteBtn);

        // Table
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Customer");
        model.addColumn("Table No");
        model.addColumn("Date");
        model.addColumn("Time");

        table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(330,60,340,300);
        add(sp);

        // Load data
        loadReservations();

        // Actions
        addBtn.addActionListener(e -> addReservation());
        updateBtn.addActionListener(e -> updateReservation());
        deleteBtn.addActionListener(e -> deleteReservation());

        table.getSelectionModel().addListSelectionListener(e -> fillFields());

        setVisible(true);
    }

    void loadReservations(){

        try{

            model.setRowCount(0);

            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM table_reservation");

            while(rs.next()){

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("customer_name"),
                        rs.getInt("table_no"),
                        rs.getString("date"),
                        rs.getString("time")
                });

            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    void addReservation(){

        try{

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO table_reservation(customer_name,table_no,date,time) VALUES(?,?,?,?)"
            );

            ps.setString(1,name.getText());
            ps.setInt(2,Integer.parseInt(tableNo.getText()));
            ps.setString(3,date.getText());
            ps.setString(4,time.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Table Reserved");

            loadReservations();

            name.setText("");
            tableNo.setText("");
            date.setText("");
            time.setText("");

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    void updateReservation(){

        int row = table.getSelectedRow();

        if(row == -1){
            JOptionPane.showMessageDialog(this,"Select reservation to update");
            return;
        }

        int id = Integer.parseInt(model.getValueAt(row,0).toString());

        try{

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE table_reservation SET customer_name=?,table_no=?,date=?,time=? WHERE id=?"
            );

            ps.setString(1,name.getText());
            ps.setInt(2,Integer.parseInt(tableNo.getText()));
            ps.setString(3,date.getText());
            ps.setString(4,time.getText());
            ps.setInt(5,id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Reservation Updated");

            loadReservations();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    void deleteReservation(){

        int row = table.getSelectedRow();

        if(row == -1){
            JOptionPane.showMessageDialog(this,"Select reservation to cancel");
            return;
        }

        int id = Integer.parseInt(model.getValueAt(row,0).toString());

        try{

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "DELETE FROM table_reservation WHERE id=?"
            );

            ps.setInt(1,id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Reservation Cancelled");

            loadReservations();

        }catch(Exception e){
            e.printStackTrace();
        }
    }

    void fillFields(){

        int row = table.getSelectedRow();

        if(row >= 0){

            name.setText(model.getValueAt(row,1).toString());
            tableNo.setText(model.getValueAt(row,2).toString());
            date.setText(model.getValueAt(row,3).toString());
            time.setText(model.getValueAt(row,4).toString());

        }
    }

    public static void main(String[] args) {
        new TableReservation();
    }
}
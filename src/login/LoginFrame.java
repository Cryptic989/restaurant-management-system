package login;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import database.DBConnection;
import dashboard.Dashboard;

public class LoginFrame extends JFrame {

    JTextField username;
    JPasswordField password;
    JButton login;

    public LoginFrame() {

        setTitle("Restaurant POS Login");
        setSize(800,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Background Image
        ImageIcon bgIcon = new ImageIcon("images/login.jpg");
        Image img = bgIcon.getImage().getScaledInstance(800,500,Image.SCALE_SMOOTH);
        JLabel background = new JLabel(new ImageIcon(img));
        background.setLayout(null);
        setContentPane(background);

        // Title
        JLabel title = new JLabel("Restaurant Management System");
        title.setBounds(220,50,400,40);
        title.setForeground(Color.black);
        title.setFont(new Font("Segoe UI",Font.BOLD,28));
        background.add(title);

        // Login Panel
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBounds(250,150,300,220);
        panel.setBackground(new Color(0,0,0,150)); // transparent panel
        background.add(panel);

        // Username
        JLabel u = new JLabel("Username");
        u.setBounds(30,40,80,30);
        u.setForeground(Color.WHITE);
        panel.add(u);

        username = new JTextField();
        username.setBounds(120,40,140,30);
        panel.add(username);

        // Password
        JLabel p = new JLabel("Password");
        p.setBounds(30,90,80,30);
        p.setForeground(Color.WHITE);
        panel.add(p);

        password = new JPasswordField();
        password.setBounds(120,90,140,30);
        panel.add(password);

        // Login Button
        login = new JButton("Login");
        login.setBounds(90,150,120,35);
        login.setBackground(new Color(0,150,136));
        login.setForeground(Color.WHITE);
        panel.add(login);

        login.addActionListener(e -> loginUser());

        setVisible(true);
    }

    void loginUser() {

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM users WHERE username=? AND password=?"
            );

            ps.setString(1, username.getText());
            ps.setString(2, String.valueOf(password.getPassword()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                JOptionPane.showMessageDialog(this,"Login Successful");

                new Dashboard();
                dispose();

            } else {

                JOptionPane.showMessageDialog(this,"Invalid Login");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String args[]) {
        new LoginFrame();
    }
}
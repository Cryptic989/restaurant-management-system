package billing;

import javax.swing.*;
import java.awt.*;

public class BillingSystem extends JFrame {

    JLabel total;

    public BillingSystem(double billAmount){

        setTitle("Billing System");
        setSize(300,200);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("Final Bill");
        title.setFont(new Font("Segoe UI",Font.BOLD,18));
        title.setBounds(90,20,150,30);
        add(title);

        total = new JLabel("Total Bill: ₹ " + billAmount);
        total.setFont(new Font("Segoe UI",Font.BOLD,16));
        total.setBounds(70,80,200,30);
        add(total);

        setVisible(true);
    }
}
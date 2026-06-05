package Frames.AdminServes;

import Frames.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.Locale;


public class ChangepriceSevesPanal extends JPanel implements ActionListener {

    JComboBox<String> c;
    JLabel l1,l2;
    JTextField t1;
    JButton b1,b2,b3,b4;

    Connection con;
    String Action,email;
    LocalDate d;
    MainFram firm;

    public ChangepriceSevesPanal(String Action,String email,MainFram firm) {
        this.Action=Action;
        this.email=email;
        this.firm=firm;
        d=LocalDate.now();
        this.setSize(2560,1440);
        this.setLayout(null);
        l2=new JLabel("Created by Ahmed Ramadan");
        l2.setBounds(675,700,250,60);
        this.add(l2);


        l1=new JLabel("Change price Serves");
        c=new JComboBox<>();
        try {
            String sql = "SELECT Title FROM Movie";
            PreparedStatement p = con.prepareStatement(sql);
            ResultSet rs = p.executeQuery();

            while (rs.next()) {
                String name = rs.getString("Title");
                c.addItem(name);

            }
            rs.close();
            p.close();
        }catch (Exception l){
            JOptionPane.showMessageDialog(null,"Sorry try again later");
            System.exit(0);
        }

        t1=new JTextField("New price");
        b1=new JButton("Change price");
        b2=new JButton("Return to main menu");
        b3=new JButton("Exit the program");
        b4=new JButton("Return to main of Admin Serves");

        l1.setBounds(690,220,250,60);
        c.setBounds(530,270,500,35);
        t1.setBounds(530,320,230,30);
        b1.setBounds(800,320,230,30);
        b2.setBounds(530,370,500,35);
        b3.setBounds(530,420,500,35);
        b4.setBounds(530,470,500,35);

        t1.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (t1.getText().equals("New price")){
                    t1.setText("");
                }

            }

            @Override
            public void focusLost(FocusEvent e) {
                if(t1.getText().isEmpty()){
                    t1.setText("New price");
                }

            }
        });
        b1.setFocusable(false);
        b2.setFocusable(false);
        b3.setFocusable(false);
        b4.setFocusable(false);


        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        this.add(l1);
        this.add(c);
        this.add(t1);
        this.add(b1);
        this.add(b2);
        this.add(b3);
        this.add(b4);


        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){


        } else if (e.getSource()==b2) {
            firm.ShowPanal("Home");

        } else if (e.getSource()==b3) {
            System.exit(0);
        } else if (e.getSource()==b4) {
            firm.ShowPanal("Admin");
        }


    }
}

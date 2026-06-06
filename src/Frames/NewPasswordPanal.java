package Frames;

import Serves.LoginServes.loginServes;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;


public class NewPasswordPanal extends JPanel implements ActionListener {

    String roll;
    JTextField t1;
    JPasswordField p1;
    JPasswordField p2;
    JButton j1;
    JButton j2;
    JButton j3;
    JLabel l1;
    JLabel l2;
    MainFram firm;
    loginServes LoginServes ;
    public NewPasswordPanal(String roll,MainFram firm){
        this.roll=roll;
        this.firm=firm;
        LoginServes=new loginServes(firm);
        this.setSize(2560,1440);
        this.setLayout(null);
        l1=new JLabel("Change password");
        t1=new JTextField("email");
        p1=new JPasswordField();
        p2=new JPasswordField();
        j1=new JButton("Change password");
        j2=new JButton("Exit the program");
        j3=new JButton("Return to main menu");
        l2=new JLabel("Created by Ahmed Ramadan");
        l2.setBounds(600,700,250,60);
        this.add(l2);
        p1.setEchoChar((char) 0);
        p2.setEchoChar((char) 0);
        p1.setText("Password");
        p2.setText("Password again");
        l1.setBounds(650,220,250,60);
        t1.setBounds(450,300,500,35);
        p1.setBounds(450,350,500,35);
        p2.setBounds(450,400,500,35);
        j1.setBounds(450,450,500,35);
        j2.setBounds(450,500,150,25);
        j3.setBounds(700,500,250,25);
        t1.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (t1.getText().equals("email")){
                    t1.setText("");
                }

            }

            @Override
            public void focusLost(FocusEvent e) {
                if(t1.getText().isEmpty()){
                    t1.setText("email");
                }

            }
        });
        p1.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if(String.valueOf(p1.getPassword()).equals("Password")){
                    p1.setText("");
                    p1.setEchoChar('*');
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if((String.valueOf(p1.getPassword()).isEmpty())){
                    p1.setText("Password");
                    p1.setEchoChar((char) 0);
                }

            }
        });

        p2.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if(String.valueOf(p2.getPassword()).equals("Password again")){
                    p2.setText("");
                    p2.setEchoChar('*');
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if((String.valueOf(p2.getPassword()).isEmpty())){
                    p2.setText("Password again");
                    p2.setEchoChar((char) 0);
                }

            }
        });

        j1.setFocusable(false);
        j2.setFocusable(false);
        j3.setFocusable(false);

        this.add(l1);
        this.add(t1);
        this.add(p1);
        this.add(p2);
        this.add(j1);
        this.add(j2);
        this.add(j3);

        j1.addActionListener(this);
        j2.addActionListener(this);
        j3.addActionListener(this);


        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String pass=String.valueOf(p1.getPassword());
        String passagain=String.valueOf(p2.getPassword());
        if(e.getSource()==j1){
            if (pass.equals(passagain)){
                LoginServes.newPassword(roll,t1.getText(),pass);
            }else {
                JOptionPane.showMessageDialog(null,"Make sure the passwords match.");

            }

        } else if (e.getSource()==j2) {
            System.exit(0);

        } else if (e.getSource()==j3) {
            firm.ShowPanal("Home");

        }

    }
}

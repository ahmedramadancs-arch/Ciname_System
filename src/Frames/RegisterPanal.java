package Frames;

import Serves.LoginServes.loginServes;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;



public class RegisterPanal extends JPanel implements ActionListener {
    JLabel l,l2;
    JTextField t1;
    JTextField t2;
    JTextField t3;
    JTextField t4;

    JComboBox<String> c1;

    JPasswordField p1;
    JPasswordField p2;
    JButton b1;
    JButton b2;
    JButton b3;

    String roll;
    MainFram firm;

    loginServes LoginServes;


    public RegisterPanal(String roll,MainFram firm) {
        this.roll = roll;
        this.firm=firm;
        LoginServes =new loginServes(firm);
        this.setSize(2560, 1440);
        this.setLayout(null);
        String[] a = {"Male", "Female"};
        l = new JLabel("Create a new account");
        t1 = new JTextField("First Name");
        t2 = new JTextField("Secand Name");
        t3 = new JTextField("Email");
        t4 = new JTextField("Phone");
        p1 = new JPasswordField();
        p2 = new JPasswordField();
        p1.setEchoChar((char) 0);
        p2.setEchoChar((char) 0);
        p1.setText("Password");
        p2.setText("Password again");
        b1 = new JButton("Log in");
        b2 = new JButton("Return to main menu");
        b3 = new JButton("Exit the program");
        l2=new JLabel("Created by Ahmed Ramadan");
        l2.setBounds(640,700,250,60);
        this.add(l2);
        c1 = new JComboBox<>(a);


        l.setBounds(650, 170, 250, 60);
        t1.setBounds(550, 220, 150, 35);
        t2.setBounds(730, 220, 150, 35);
        t3.setBounds(550, 270, 333, 35);
        t4.setBounds(550, 320, 150, 35);
        c1.setBounds(730, 320, 150, 35);
        p1.setBounds(550, 370, 333, 35);
        p2.setBounds(550, 420, 333, 35);
        b1.setBounds(550, 470, 333, 35);
        b2.setBounds(550, 520, 170, 35);
        b3.setBounds(730, 520, 150, 35);


        t1.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (t1.getText().equals("First Name")) {
                    t1.setText("");
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (t1.getText().isEmpty()) {
                    t1.setText("First Name");
                }

            }
        });
        t2.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (t2.getText().equals("Secand Name")) {
                    t2.setText("");
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (t2.getText().isEmpty()) {
                    t2.setText("Secand Name");
                }

            }
        });
        t3.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (t3.getText().equals("Email")) {
                    t3.setText("");
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (t3.getText().isEmpty()) {
                    t3.setText("Email");
                }

            }
        });
        t4.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (t4.getText().equals("Phone")) {
                    t4.setText("");
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (t4.getText().isEmpty()) {
                    t4.setText("Phone");
                }

            }
        });
        p1.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (String.valueOf(p1.getPassword()).equals("Password")) {
                    p1.setText("");
                    p1.setEchoChar('*');
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (String.valueOf(p1.getPassword()).isEmpty()) {
                    p1.setText("Password");
                    p1.setEchoChar((char) 0);
                }

            }
        });
        p2.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (String.valueOf(p2.getPassword()).equals("Password again")) {
                    p2.setText("");
                    p2.setEchoChar('*');
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (String.valueOf(p2.getPassword()).isEmpty()) {
                    p2.setText("Password again");
                    p2.setEchoChar((char) 0);

                }

            }
        });

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);

        b1.setFocusable(false);
        b2.setFocusable(false);
        b3.setFocusable(false);


        this.add(l);
        this.add(t1);
        this.add(t2);
        this.add(t3);
        this.add(t4);
        this.add(c1);
        this.add(p1);
        this.add(p2);
        this.add(b1);
        this.add(b2);
        this.add(b3);

        this.setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String pass = String.valueOf(p1.getPassword());
        String passagain = String.valueOf(p2.getPassword());

        if(e.getSource()==b1){
            if(pass.equals(passagain)){
                LoginServes.Registor(roll,t1.getText(),t2.getText(),t3.getText(),t4.getText(),pass,c1.getSelectedItem().toString());

            }else {
                JOptionPane.showMessageDialog(null, "Make sure the passwords match.");

            }
        }else if (e.getSource()==b2){
            firm.ShowPanal("Home");
        }else if (e.getSource()==b3){
            System.exit(0);
        }




    }
}

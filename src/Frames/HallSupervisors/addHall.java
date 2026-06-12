package Frames.HallSupervisors;

import Frames.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.time.LocalDate;
import Serves.HallSupervisorServes.*;

public class addHall extends JPanel implements ActionListener {
    JLabel l1,l2;
    JTextField t1,t2;
    JButton b1,b2,b3,b4;
    String email,Action;
    LocalDate d;
    MainFram fram;
    addHallServes addHallServess=new addHallServes();

    public addHall(String email,String Action,MainFram firm){
        this.email=email;
        this.Action=Action;
        this.fram=firm;
        d=LocalDate.now();
        this.setSize(2560,1440);
        this.setLayout(null);
        l1=new JLabel("Created by Ahmed Ramadan");
        l1.setBounds(680,700,250,60);
        this.add(l1);
        l2=new JLabel("add Hall serves");
        t1=new JTextField("Hall number");
        t2=new JTextField("Hall Size");
        b1=new JButton("add Hall");
        b2=new JButton("Return to main menu");
        b3=new JButton("Return to main of Hall Supervisors Serves");
        b4=new JButton("Exit the program");

        l2.setBounds(700,220,250,60);
        t1.setBounds(520,270,210,30);
        t2.setBounds(760,270,210,30);
        b1.setBounds(520,320,450,35);
        b2.setBounds(520,370,210,30);
        b3.setBounds(520,420,450,35);
        b4.setBounds(760,370,210,30);

        t1.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if(t1.getText().equals("Hall number")){
                    t1.setText("");
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if(t1.getText().isEmpty()){
                    t1.setText("Hall number");
                }

            }
        });
        t2.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if(t2.getText().equals("Hall Size")){
                    t2.setText("");
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if(t2.getText().isEmpty()){
                    t2.setText("Hall Size");
                }

            }
        });

        b1.setFocusable(false);
        b2.setFocusable(false);
        b3.setFocusable(false);
        b4.setFocusable(false);

        this.add(l2);
        this.add(t1);
        this.add(t2);
        this.add(b1);
        this.add(b2);
        this.add(b3);
        this.add(b4);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);






        this.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            addHallServess.addHall(t1.getText(),t2.getText(),Action,email,d.toString(),"HallsSupervisor",Integer.parseInt(t2.getText()));
            JOptionPane.showMessageDialog(null,"Hall add Successfully");
            JOptionPane.showMessageDialog(null,"Now go back to Halls Supervisor services");
            fram.ShowPanal("Hall Supervisor");
        }else if(e.getSource()==b2){
            fram.ShowPanal("Home");

        } else if (e.getSource()==b3) {
            fram.ShowPanal("Hall Supervisor");

        } else if (e.getSource()==b4) {
            System.exit(0);

        }

    }
}

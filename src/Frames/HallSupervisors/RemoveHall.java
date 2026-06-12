package Frames.HallSupervisors;


import Frames.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import Serves.HallSupervisorServes.*;

public class RemoveHall extends JPanel implements ActionListener {
    JLabel l1,l2;
    JComboBox<String> c;
    JButton b1,b2,b3,b4;
    Connection con;
    String email,Action;
    LocalDate d;
    MainFram fram;
    RemoveHallServes removeHallServes;

    public RemoveHall(String email,String Action,MainFram fram){
        this.email=email;
        this.Action=Action;
        d=LocalDate.now();
        this.fram=fram;
        removeHallServes=new RemoveHallServes(fram);
        this.setSize(2560,1440);
        this.setLayout(null);
        l1=new JLabel("Created by Ahmed Ramadan");
        l1.setBounds(680,700,250,60);
        this.add(l1);

        l2=new JLabel("Remove hall Serves");
        c=new JComboBox<>();

        for(String hall:removeHallServes.getHallnum()){
            c.addItem(hall);
        }

        b1=new JButton("Remove Hall");
        b2=new JButton("Return to main menu");
        b3=new JButton("Return to main of Hall Supervisors Serves");
        b4=new JButton("Exit the program");

        l2.setBounds(690,220,250,60);
        c.setBounds(520,270,450,35);
        b1.setBounds(520,320,450,35);
        b2.setBounds(520,370,210,30);
        b3.setBounds(520,420,450,35);
        b4.setBounds(760,370,210,30);

        b1.setFocusable(false);
        b2.setFocusable(false);
        b3.setFocusable(false);
        b4.setFocusable(false);

        this.add(l2);
        this.add(c);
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
            try {
                removeHallServes.deleteHall(c.getSelectedItem().toString(),Action,email,d.toString(),"HallsSupervisor");
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(null,"Sorry try again later");
                System.exit(0);
                System.out.println(e);
            }

        }else if(e.getSource()==b2){
            fram.ShowPanal("Home");

        } else if (e.getSource()==b3) {
          fram.ShowPanal("Hall Supervisor");

        } else if (e.getSource()==b4) {
            System.exit(0);

        }

    }
}

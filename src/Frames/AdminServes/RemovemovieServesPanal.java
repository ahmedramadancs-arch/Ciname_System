package Frames.AdminServes;

import Frames.*;
import Serves.AdminServes.RemoveMovie;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.time.LocalDate;


public class RemovemovieServesPanal extends JPanel implements ActionListener {

    JComboBox<String>c;
    JLabel l1,l2;
    JButton b1,b2,b3,b4;
    String email,Action;
    LocalDate d;
    JTable t;
    MainFram firm;
    RemoveMovie removeMovie;

    public RemovemovieServesPanal(String email,String Action,MainFram firm){
        this.email=email;
        this.Action=Action;
        this.firm=firm;
        removeMovie=new RemoveMovie(firm);
        d=LocalDate.now();
        this.setSize(2560,1440);
        this.setLayout(null);
        l1=new JLabel("Remove movie serves");
        l2=new JLabel("Created by Ahmed Ramadan");
        l2.setBounds(675,700,250,60);
        this.add(l2);
        c=new JComboBox<>();
        for (String Title:removeMovie.getTitle()){
            c.addItem(Title);
        }
        b1=new JButton("Remove movie");
        b2=new JButton("Return to main menu");
        b3=new JButton("Exit the program");
        b4=new JButton("Return to main of Admin Serves");
        t=new JTable();

        l1.setBounds(690,220,250,60);
        c.setBounds(530,270,500,35);
        b1.setBounds(530,320,500,35);
        b2.setBounds(530,370,210,30);
        b3.setBounds(830,370,200,30);
        b4.setBounds(530,420,500,35);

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
        this.add(b1);
        this.add(b2);
        this.add(b3);
        this.add(b4);


        this.setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            removeMovie.RemoveMovie(c.getSelectedItem().toString(),d,Action,email);


        } else if (e.getSource()==b2) {
            firm.ShowPanal("Home");

        } else if (e.getSource()==b3) {
            System.exit(0);

        } else if (e.getSource()==b4) {
            firm.ShowPanal("Admin");

        }

    }
}

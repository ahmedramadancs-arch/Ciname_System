package Frames.HallSupervisors.ChairManagements;


import Frames.*;
import Serves.HallSupervisorServes.ChairManagementServes;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

public class RemoveSeat extends JPanel implements ActionListener {

    JLabel l1,l2;
    JComboBox <String> c1,c2,c3;

    JButton b1,b2,b3,b4;

    String Action,Action1,email;
    LocalDate d;
    MainFram fram;

    ChairManagementServes chairManagementServes;


    public RemoveSeat(String Action,String Action1,String email,MainFram fram){
        this.Action=Action;
        this.Action1=Action1;
        this.email=email;
        this.fram=fram;
        chairManagementServes=new ChairManagementServes(fram);
        d=LocalDate.now();
        this.setSize(2560,1440);
        this.setLayout(null);
        l1=new JLabel("Created by Ahmed Ramadan");
        l1.setBounds(680,700,250,60);
        this.add(l1);

        l2=new JLabel("Remove Seat serves");
        c1=new JComboBox<>();
        String[] SeatType = {"Premium", "VIP", "Regular"};
        c2 = new JComboBox<>(SeatType);
        b1=new JButton("Remove Seat");
        b2=new JButton("Return to main menu");
        b3=new JButton("Return to main of Hall Supervisors Serves");
        b4=new JButton("Exit the program");
        c3=new JComboBox<>();

        for (String hallnum:chairManagementServes.gethallnum()){
            c1.addItem(hallnum);
        }


        c1.addActionListener(e -> chairManagementServes.updateC3(c3,c1,c2,c1.getSelectedItem().toString(),c2.getSelectedItem().toString()));
        c2.addActionListener(e -> chairManagementServes.updateC3(c3,c1,c2,c1.getSelectedItem().toString(),c2.getSelectedItem().toString()) );

        l2.setBounds(700,220,250,60);
        c1.setBounds(460,270,210,30);
        c2.setBounds(680,270,210,30);
        c3.setBounds(900,270,210,30);
        b1.setBounds(530,320,500,35);
        b2.setBounds(450,370,170,30);
        b3.setBounds(640,370,290,30);
        b4.setBounds(940,370,170,30);

        b1.setFocusable(false);
        b2.setFocusable(false);
        b3.setFocusable(false);
        b4.setFocusable(false);

        this.add(l2);
        this.add(c1);
        this.add(c2);
        this.add(c3);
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
            chairManagementServes.deleteSeat(c3.getSelectedItem().toString(),Action,email,d.toString(),"Hall Supervisors",Action1,c1.getSelectedItem().toString());

        }else if(e.getSource()==b2){
            fram.ShowPanal("Home");
        } else if (e.getSource()==b3) {
            fram.ShowPanal("chair management");

        } else if (e.getSource()==b4) {
            System.exit(0);

        }

    }

}

package Frames.HallSupervisors.ChairManagements;



import Frames.HallSuperviserServes;
import Frames.MainFram;
import Serves.HallSupervisorServes.ChairManagementServes;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;


public class ChairAdjustement extends JPanel implements ActionListener {
    JLabel l1,l2;
    JComboBox<String> c1,c2,c3;
    String email,Action,Action2;
    LocalDate d;
    JButton b1,b2,b3,b4;
    MainFram fram;
    int hallId;
    ChairManagementServes chairManagementServes;
    public ChairAdjustement(String email,String Action,String Action2,MainFram fram){
        this.email=email;
        this.Action=Action;
        this.Action2=Action2;
        this.fram=fram;
        chairManagementServes=new ChairManagementServes(fram);
        d=LocalDate.now();
        this.setSize(2560,1440);
        this.setLayout(null);
        l1=new JLabel("Created by Ahmed Ramadan");
        l1.setBounds(680,700,250,60);
        this.add(l1);

        l2 = new JLabel("Chair Adjustement serves");
        c1 = new JComboBox<>();
        c2 = new JComboBox<>();
        String[] type={"Premium", "VIP", "Regular"};
        c3 = new JComboBox<>(type);
        b1 = new JButton("Chair Adjustement");
        b2 = new JButton("Return to main menu");
        b3 = new JButton("Return to main of Hall Supervisors Serves");
        b4 = new JButton("Exit the program");

        for (String halls:chairManagementServes.gethallnum()){
            c1.addItem(halls);
        }

        c1.addActionListener(e -> {
            c2.removeAllItems();

             hallId=chairManagementServes.getHallId(c1.getSelectedItem().toString());

            for (String hallnum:chairManagementServes.getSeatnum(hallId)) {
                c2.addItem(hallnum);
            }


        });






        l2.setBounds(690,220,250,60);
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
        this.add(b1);
        this.add(b2);
        this.add(b3);
        this.add(b4);
        this.add(c1);
        this.add(c2);
        this.add(c3);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);





        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            chairManagementServes.ChairAdjstement(c3.getSelectedItem().toString(),hallId,c2.getSelectedItem().toString(),Action,email,d.toString(),"HallsSupervisor",Action2);
        } else if (e.getSource()==b2) {
           fram.ShowPanal("Home");

        } else if (e.getSource()==b3) {
           fram.ShowPanal("Hall Superviser");

        } else if (e.getSource()==b4) {
            System.exit(0);

        }

    }
}

package Frames.HallSupervisors;


import Frames.*;
import Serves.HallSupervisorServes.ChangeMoviePlaceServes;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.time.LocalDate;

public class ChangeMoviePlace extends JPanel implements ActionListener {

    String email,Action;
    LocalDate d;
    JLabel l1,l2;

    JComboBox<String> c1,c2;

    JButton b1,b2,b3,b4;
    MainFram fram;
    ChangeMoviePlaceServes changeMoviePlaceServes;



    public ChangeMoviePlace(String email,String Action,MainFram fram){
        this.email=email;
        this.Action=Action;
        d= LocalDate.now();
        this.fram=fram;
        changeMoviePlaceServes=new ChangeMoviePlaceServes(fram);
        this.setSize(2560,1440);
        this.setLayout(null);
        l1=new JLabel("Created by Ahmed Ramadan");
        l1.setBounds(680,700,250,60);
        this.add(l1);

        l2=new JLabel("Change Movie Place Serves");
        c1=new JComboBox<>();
        c2=new JComboBox<>();

        b1=new JButton("Change Movie place");
        b2=new JButton("Return to main menu");
        b3=new JButton("Return to main of Hall Supervisors Serves");
        b4=new JButton("Exit the program");
        for (String Title:changeMoviePlaceServes.getTitle()){
            c1.addItem(Title);
        }

        for(String HallNum:changeMoviePlaceServes.getHallNum()){
            c2.addItem(HallNum);
        }


        l2.setBounds(670,220,250,60);
        c1.setBounds(520,270,210,30);
        c2.setBounds(760,270,210,30);
        b1.setBounds(520,320,450,35);
        b2.setBounds(520,370,210,30);
        b3.setBounds(520,420,450,35);
        b4.setBounds(760,370,210,30);

        b1.setFocusable(false);
        b2.setFocusable(false);
        b3.setFocusable(false);
        b4.setFocusable(false);

        this.add(l2);
        this.add(c1);
        this.add(c2);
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

            changeMoviePlaceServes.ChangePlace(c2.getSelectedItem().toString(),c1.getSelectedItem().toString(),Action,email,d.toString(),"HallsSupervisor");
        }else if(e.getSource()==b2){
            fram.ShowPanal("Home");

        } else if (e.getSource()==b3) {
           fram.ShowPanal("Hall Supervisor");

        } else if (e.getSource()==b4) {
            System.exit(0);

        }

    }
}

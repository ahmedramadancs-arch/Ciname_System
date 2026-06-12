package Frames.HallSupervisors.ChairManagements;

import Frames.MainFram;
import Serves.HallSupervisorServes.ChairManagementServes;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.time.LocalDate;

;

public class addSeat extends JPanel implements ActionListener {

    JLabel l1, l2;
    JButton b1, b2, b3, b4, b5;
    JTextField t1;
    JComboBox<String> c1, c2, c3;
    String email,Action2,Action;
    LocalDate d;
    MainFram fram;
    ChairManagementServes chairManagementServes;

    public addSeat(String email,String Action ,String Action2,MainFram fram) {
        this.email=email;
        this.Action2=Action2;
        this.Action=Action;
        this.fram=fram;
        chairManagementServes=new ChairManagementServes(fram);
        d=LocalDate.now();
        this.setSize(2560, 1440);
        this.setLayout(null);
        l1 = new JLabel("Created by Ahmed Ramadan");
        l1.setBounds(680, 700, 250, 60);
        this.add(l1);

        l2 = new JLabel("add Seat serves");
        t1 = new JTextField("Number of chairs you want to add");
        b1 = new JButton("add Seat");
        b5 = new JButton("Return to Chair Management serves");
        b2 = new JButton("Return to main menu");
        b3 = new JButton("Return to main of Halls Supervisors Serves");
        b4 = new JButton("Exit the program");
        String[] SeatType = {"Premium", "VIP", "Regular"};
        c1 = new JComboBox<>(SeatType);
        String[] seatState = {"Available", "Unavailable"};
        c2 = new JComboBox<>(seatState);
        c3 = new JComboBox<>();

        for(String hallnum:chairManagementServes.gethallnum()){
            c3.addItem(hallnum);
        }


        l2.setBounds(700, 220, 250, 60);
        t1.setBounds(520, 270, 210, 30);
        c1.setBounds(760, 270, 210, 30);
        c2.setBounds(520, 320, 210, 30);
        c3.setBounds(760, 320, 210, 30);
        b5.setBounds(520, 470, 250, 30);
        b1.setBounds(520, 370, 450, 35);
        b2.setBounds(520, 420, 160, 30);
        b3.setBounds(690, 420, 280, 30);
        b4.setBounds(780, 470, 190, 30);

        t1.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (t1.getText().equals("Number of chairs you want to add")) {
                    t1.setText("");
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (t1.getText().isEmpty()) {
                    t1.setText("Number of chairs you want to add");
                }

            }
        });

        b1.setFocusable(false);
        b2.setFocusable(false);
        b3.setFocusable(false);
        b4.setFocusable(false);
        b5.setFocusable(false);

        this.add(l2);
        this.add(t1);
        this.add(c1);
        this.add(c2);
        this.add(c3);
        this.add(b5);
        this.add(b1);
        this.add(b2);
        this.add(b3);
        this.add(b4);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);


        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1) {
            int numOfSeat=Integer.parseInt(t1.getText());
            chairManagementServes.addSeat(numOfSeat,c3.getSelectedItem().toString(),c1.getSelectedItem().toString(),c2.getSelectedItem().toString(),"G",Action,email,d.toString(),"Hall Supervisors",Action2);
        } else if (e.getSource()==b2) {
           fram.ShowPanal("Home");

        } else if (e.getSource()==b3) {
          fram.ShowPanal("Hall Superviser");

        } else if (e.getSource()==b4) {
            System.exit(0);
        } else if (e.getSource()==b5) {
            fram.ShowPanal("chair management");
        }
    }
}

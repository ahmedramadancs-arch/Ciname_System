package Frames.CustomerServes;

import Frames.MainFram;
import Serves.CustomerServes.CancelBookingServes;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

public class CancelBookingPanal  extends JPanel implements ActionListener {
    MainFram fram;
    JComboBox<Integer>c;
    JButton b1,b2,b3,b4,b5;
    JLabel l1,l2,l3;
    CancelBookingServes cancelBookingServes;
    String email,Action;
    LocalDate d;
    public CancelBookingPanal(MainFram fram,String email,String Action){
        this.fram=fram;
        this.email=email;
        this.Action=Action;
        d=LocalDate.now();
        cancelBookingServes=new CancelBookingServes(fram);
        this.setSize(2560,1440);
        this.setLayout(null);
        this.setVisible(true);

        c=new JComboBox<>();
        b1=new JButton("Cancel Booking");
        b2=new JButton("Exist");
        b3=new JButton("Return to main menu");
        b4=new JButton("Return to Customer Serves");
        l1=new JLabel("Created By Ahmed Ramadan");
        l2=new JLabel("Booking Ticket");

        for (int BookingId:cancelBookingServes.getBookingId(email) ){
            c.addItem(BookingId);
        }


        l2.setBounds(720,220,250,60);
        c.setBounds(520,270,520,30);
        b1.setBounds(520,320,520,30);
        b2.setBounds(520,370,250,30);
        b3.setBounds(790,370,250,30);
        b4.setBounds(520,420,520,30);
        l1.setBounds(680,700,250,60);

        b1.setFocusable(false);
        b2.setFocusable(false);
        b3.setFocusable(false);
        b4.setFocusable(false);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        this.add(l1);
        this.add(l2);
        this.add(c);
        this.add(b1);
        this.add(b2);
        this.add(b3);
        this.add(b4);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            cancelBookingServes.CancelBooking((Integer)c.getSelectedItem(),Action,email,d.toString(),"Customer");

        }else if (e.getSource()==b2){
            System.exit(0);
        }else if (e.getSource()==b3){
            fram.ShowPanal("Home");
        }else if (e.getSource()==b4){
            fram.ShowPanal("Customer");
        }

    }
}

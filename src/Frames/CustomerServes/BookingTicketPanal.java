package Frames.CustomerServes;

import Frames.MainFram;
import Serves.CustomerServes.BookingTicketServes;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

public class BookingTicketPanal extends JPanel implements ActionListener {
    MainFram fram;
    JComboBox<String>c1,c2;
    JButton b1,b2,b3,b4;
    JLabel l1,l2;
    BookingTicketServes bookingTicketServes;
    String email;
    String Action;
    LocalDate d;
    public BookingTicketPanal(MainFram fram,String email,String Action){
        this.fram=fram;
        this.email=email;
        this.Action=Action;
        d=LocalDate.now();

        bookingTicketServes=new BookingTicketServes(fram);
        this.setSize(2560,1440);
        this.setLayout(null);
        c1=new JComboBox<>();
        c2=new JComboBox<>();
        b1=new JButton("Booking Ticket");
        b2=new JButton("Exist");
        b3=new JButton("Return to main menu");
        b4=new JButton("Return to Customer Serves");
        l1=new JLabel("Created By Ahmed Ramadan");
        l2=new JLabel("Booking Ticket");

        for (String Title:bookingTicketServes.getTitle()){
            c1.addItem(Title);
        }

        c1.addActionListener(e-> bookingTicketServes.action(c1,c2,c1.getSelectedItem().toString()));

        l2.setBounds(720,220,250,60);
        c1.setBounds(520,270,250,30);
        c2.setBounds(790,270,250,30);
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
        this.add(c1);
        this.add(c2);
        this.add(b1);
        this.add(b2);
        this.add(b3);
        this.add(b4);






        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            bookingTicketServes.addBooking(email,c1.getSelectedItem().toString(),c2.getSelectedItem().toString(),Action,d.toString(),"Customer");

        }else if (e.getSource()==b2){
            System.exit(0);
        }else if (e.getSource()==b3){
            fram.ShowPanal("Home");
        }else if (e.getSource()==b4){
            fram.ShowPanal("Customer");
        }

    }
}

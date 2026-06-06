package Frames.AdminServes;

import DAO.AdminDAO;
import Frames.*;
import Serves.AdminServes.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.Locale;

import com.toedter.calendar.JDateChooser;

public class ChangeMovieShowTime extends JPanel implements ActionListener {
    MainFram firm;
    String email, Action;

    JLabel j1, j2;
    JComboBox<String> c1;
    JButton b1, b2, b3, b4;
    JDateChooser date;

    LocalDate d = LocalDate.now();
    ChangeMovieShowTime1 changeMovieShowTime1;

    public ChangeMovieShowTime(MainFram firm, String email, String Action) {
        this.firm = firm;
        this.email = email;
        this.Action = Action;
        changeMovieShowTime1=new ChangeMovieShowTime1(firm);
        this.setSize(2560, 1440);
        this.setLayout(null);
        j1 = new JLabel("Created by Ahmed Ramadan");
        j1.setBounds(680, 700, 250, 60);
        this.add(j1);
        j2 = new JLabel("Change movie Show Time serves");
        c1 = new JComboBox<>();
        b1 = new JButton("Change Show Time");
        b2 = new JButton("Return to main menu");
        b3 = new JButton("Return to main of Admin Serves");
        b4 = new JButton("Exit the program");
        date = new JDateChooser();

        for(String Title:changeMovieShowTime1.getTitle()){
            c1.addItem(Title);
        }


        date.setLocale(Locale.ENGLISH);
        date.setDateFormatString("dd/MM/yyyy");

        j2.setBounds(680, 220, 250, 60);
        c1.setBounds(540, 270, 220, 30);
        date.setBounds(810, 270, 220, 30);
        b1.setBounds(540, 320, 500, 35);
        b2.setBounds(540, 370, 220, 30);
        b4.setBounds(820, 370, 220, 30);
        b3.setBounds(540, 420, 500, 35);

        this.add(j2);
        this.add(c1);
        this.add(date);
        this.add(b1);
        this.add(b2);
        this.add(b3);
        this.add(b4);

        b1.setFocusable(false);
        b2.setFocusable(false);
        b3.setFocusable(false);
        b4.setFocusable(false);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            changeMovieShowTime1.ChangeShowTime(date,d,c1.getSelectedItem().toString(),Action,email);
        } else if (e.getSource() == b2) {
            firm.ShowPanal("Home");
        } else if (e.getSource() == b3) {
            firm.ShowPanal("Admin");
        } else if (e.getSource() == b4) {
            System.exit(0);
        }
    }
}
package Frames.AdminServes;

import DAO.AdminDAO;
import Frames.*;
import Serves.AdminServes.addMovie;
import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.text.ParseException;
import java.time.LocalDate;
import java.util.Locale;

public class addMovieServesPanal extends JPanel implements ActionListener {
    String email;
    String Action;

    JLabel j, j1;
    JTextField t1, t2, t3, t4;
    JComboBox<String> c1, c2;
    JButton b1, b2, b3, b4;
    LocalDate d;
    MainFram firm;

    JDateChooser date;

    addMovie addMovie1;

    public addMovieServesPanal(String email, String Action, MainFram firm) {
        this.Action = Action;
        d = LocalDate.now();
        this.email = email;
        this.firm = firm;
        addMovie1=new addMovie(firm);
        this.setSize(2560, 1440);
        this.setLayout(null);
        j1 = new JLabel("Created by Ahmed Ramadan");
        j1.setBounds(680, 700, 250, 60);
        this.add(j1);

        String[] type = {"Action", "Horror", "Comedy", "Drama", "Science Fiction", "Romance", "Adventure", "Fantasy", "Documentary"};

        j = new JLabel("add movie Serves");
        t1 = new JTextField("Movie title");
        t2 = new JTextField("movie Rating");
        t3 = new JTextField("Normal Ticket Price");
        c1 = new JComboBox<>(type);
        b1 = new JButton("add movie");
        b2 = new JButton("Return to main menu");
        b3 = new JButton("Return to main of Admin Serves");
        b4 = new JButton("Exit the program");
        t4 = new JTextField("Hall number");
        c2 = new JComboBox<>();
        date = new JDateChooser();

        date.setLocale(Locale.ENGLISH);
        date.setDateFormatString("dd-MM-yyyy");

        for (String hall:addMovie1.getHallnum()){
            c2.addItem(hall);
        }

        j.setBounds(720, 220, 250, 60);
        t1.setBounds(540, 270, 500, 35);
        t2.setBounds(540, 320, 230, 35);
        t3.setBounds(810, 320, 230, 35);
        date.setBounds(810, 370, 230, 35);
        c2.setBounds(540, 370, 230, 35);
        c1.setBounds(540, 420, 500, 35);
        b1.setBounds(540, 470, 500, 35);
        b2.setBounds(540, 520, 200, 30);
        b3.setBounds(540, 570, 500, 35);
        b4.setBounds(830, 520, 210, 30);

        t1.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (t1.getText().equals("Movie title")) {
                    t1.setText("");
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (t1.getText().isEmpty()) {
                    t1.setText("Movie title");
                }
            }
        });
        t2.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (t2.getText().equals("movie Rating")) {
                    t2.setText("");
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (t2.getText().isEmpty()) {
                    t2.setText("movie Rating");
                }
            }
        });
        t3.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (t3.getText().equals("Normal Ticket Price")) {
                    t3.setText("");
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (t3.getText().isEmpty()) {
                    t3.setText("Normal Ticket Price");
                }
            }
        });

        b1.setFocusable(false);
        b2.setFocusable(false);
        b3.setFocusable(false);
        b4.setFocusable(false);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        this.add(j);
        this.add(t1);
        this.add(t2);
        this.add(t3);
        this.add(c1);
        this.add(b1);
        this.add(b2);
        this.add(b3);
        this.add(b4);
        this.add(date);
        this.add(c2);

        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            try {
                addMovie1.addMovie(date,t1.getText(),c1.getSelectedItem().toString(),t2.getText(),t3.getText(),email,c2.getSelectedItem().toString(),Action);
                addMovie1.addSeatMovie(t1.getText(),c2.getSelectedItem().toString(),"Available");

            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(null,"Sorry try again Later");
                System.exit(0);
                System.out.println(e);
            }

        } else if (e.getSource() == b2) {
            firm.ShowPanal("Home");
        } else if (e.getSource() == b3) {
            firm.ShowPanal("Admin");
        } else if (e.getSource() == b4) {
            System.exit(0);
        }
    }
}
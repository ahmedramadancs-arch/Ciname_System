package Frames;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Frames.AdminServes.*;





public class AdminServescPanal extends JPanel implements ActionListener {
    String email;
    String Action;

    JLabel l1,l2;

    JComboBox<String>s1;

    JButton b1,b2,b3;

    MainFram fram;

    public AdminServescPanal(String email,MainFram fram){
        this.email=email;
        this.fram=fram;
        this.setSize(2560,1440);
        this.setLayout(null);
        l1=new JLabel("Created by Ahmed Ramadan");
        l1.setBounds(650,700,250,60);
        this.add(l1);
        l2=new JLabel("Admin Services");
        String[] s={"add Movie","Remove movie","Change price","Change Movie Show Time"};
        s1=new JComboBox<>(s);
        b1=new JButton("Accessing this service");
        b2=new JButton("Exit the program");
        b3=new JButton("Return to main menu");
        l2.setBounds(690,220,250,60);
        s1.setBounds(550,270,400,30);
        b1.setBounds(550,320,400,35);
        b2.setBounds(550,370,150,30);
        b3.setBounds(750,370,200,30);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b1.setFocusable(false);
        b2.setFocusable(false);
        b3.setFocusable(false);
        this.add(l2);
        this.add(s1);
        this.add(b1);
        this.add(b2);
        this.add(b3);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            Action=s1.getSelectedItem().toString();
            switch (s1.getSelectedItem().toString()){
                case "add Movie":
                    Action=s1.getSelectedItem().toString();
                    addMovieServesPanal addMovieServesPanal=new addMovieServesPanal(email,Action,fram);
                    fram.panel.add(addMovieServesPanal,"add Movie");
                    fram.ShowPanal("add Movie");

                    break;
                case "Remove movie":
                    RemovemovieServesPanal removemovieServesPanal=new RemovemovieServesPanal(email,Action,fram);
                    fram.panel.add(removemovieServesPanal,"Remove movie");
                    fram.ShowPanal("Remove movie");

                    break;
                case "Change price":
                    ChangepriceSevesPanal changepriceSevespanal=new ChangepriceSevesPanal(Action,email,fram);
                    fram.panel.add(changepriceSevespanal,"Change Price");
                    fram.ShowPanal("Change Price");
                    break;
                case "Change Movie Show Time":
                    ChangeMovieShowTime changeMovieShowTime=new ChangeMovieShowTime(fram,email,Action);
                    fram.panel.add(changeMovieShowTime,"Change Show Time");
                    fram.ShowPanal("Change Show Time");
                    break;
            }

        } else if (e.getSource()==b2) {
            System.exit(0);

        } else if (e.getSource()==b3) {
            fram.ShowPanal("Home");

        }

    }
}

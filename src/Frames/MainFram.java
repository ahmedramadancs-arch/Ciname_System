package Frames;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFram extends JFrame implements ActionListener {
    JButton Enter;
    JButton Exist;
    JLabel l,l2;
    JComboBox<String> c;
    CardLayout card;
    JPanel panel;
    String roll;
    public MainFram(){
        this.setTitle("Ciname System");
        this.setSize(2560,1440);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);
        this.setLocationRelativeTo(null);
        card =new CardLayout();
        panel=new JPanel(card);
        l2=new JLabel("Created by Ahmed Ramadan");
        l2.setBounds(670,700,250,60);
        this.add(l2);
        JPanel HomePanal=new JPanel(null);
        Enter=new JButton("Enter");
        Exist=new JButton("Exist");
        l=new JLabel("Ciname System");
        String[] a={"Admin","Customer","Halls Supervisor"};
        c=new JComboBox<>(a);
        l.setBounds(700,200,200,100);
        Enter.setBounds(590,350,160,60);
        Exist.setBounds(760,350,160,60);
        c.setBounds(580,300,340,35);
        HomePanal.add(l);
        HomePanal.add(c);
        HomePanal.add(Enter);
        HomePanal.add(Exist);
        Enter.setFocusable(false);
        Exist.setFocusable(false);
        Enter.addActionListener(this);
        Exist.addActionListener(this);
        panel.add(HomePanal,"Home");
        add(panel);
        card.show(panel,"Home");
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource()==Enter){
            roll=c.getSelectedItem().toString();
            LoginPanal loginPanal=new LoginPanal(roll,this);
            panel.add(loginPanal,"Login");
            card.show(panel,"Login");
        }else if (e.getSource()==Exist) {
            System.exit(0);
        }
    }

    public void ShowPanal(String name){
        card.show(panel,name);
    }
    public JPanel getPanel() {
        return panel;
    }
}

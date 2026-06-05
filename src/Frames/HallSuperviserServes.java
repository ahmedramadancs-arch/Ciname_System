package Frames;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Frames.HallSupervisors.*;



public class HallSuperviserServes extends JPanel implements ActionListener {

    JLabel l1,l2;

    JComboBox<String> c;
    JButton b1,b2,b3;
    String Action,email;
    MainFram firm;

    public HallSuperviserServes(String email,MainFram firm){
        this.email=email;
        this.firm=firm;
        this.setSize(2560,1440);
        this.setLayout(null);
        l1=new JLabel("Created by Ahmed Ramadan");
        l1.setBounds(670,700,250,60);
        this.add(l1);
        l2=new JLabel("Hall Supervisor Serves");
        String[] d={"add Hall","Remove Hall","Hall data display","Chair Management","Change Movie Place"};
        c=new JComboBox<>(d);
        b1=new JButton("Accessing this service");
        b2=new JButton("Exit the program");
        b3=new JButton("Return to main menu");
        l2.setBounds(690,220,250,60);
        c.setBounds(560,270,400,30);
        b1.setBounds(560,320,400,35);
        b2.setBounds(560,370,150,30);
        b3.setBounds(760,370,200,30);
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b1.setFocusable(false);
        b2.setFocusable(false);
        b3.setFocusable(false);
        this.add(l2);
        this.add(c);
        this.add(b1);
        this.add(b2);
        this.add(b3);
        this.setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b1){
            Action=c.getSelectedItem().toString();
            switch (Action){
                case "add Hall":
                   addHall addHall= new addHall(email,Action,firm);
                    firm.panel.add(addHall,"add Hall");
                    firm.ShowPanal("add Hall");
                    break;
                case "Remove Hall":
                    RemoveHall removeHall=new RemoveHall(email,Action,firm);
                    firm.panel.add(removeHall,"Remove Hall");
                    firm.ShowPanal("Remove Hall");
                    break;
                case "Hall data display":
                   HallDateSisplay hallDateSisplay= new HallDateSisplay(firm);
                  // firm.panel.add(HallDateSisplay,"hall Display");
                   firm.ShowPanal("hall Display");
                    break;
                case "Chair Management":
                   ChairManagement chairManagement= new ChairManagement(email,Action,firm);
                   firm.panel.add(chairManagement,"chair management");
                   firm.ShowPanal("chair management");
                    break;
                case "Change Movie Place":
                    ChangeMoviePlace changeMoviePlace=new ChangeMoviePlace(email,Action,firm);
                    firm.panel.add(changeMoviePlace,"Change place");
                    firm.ShowPanal("Change place");
                    break;
            }

        } else if (e.getSource()==b2) {
            System.exit(0);

        } else if (e.getSource()==b3) {
           firm.ShowPanal("Home");

        }

    }
}

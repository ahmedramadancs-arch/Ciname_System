package Frames.HallSupervisors;


import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import Frames.HallSupervisors.ChairManagements.*;


import Frames.MainFram;

public class ChairManagement extends JPanel implements ActionListener {

    JLabel l1,l2;
    JButton b1,b2,b3,b4,b5,b6;
    String email,Action;
    MainFram Fram;


    public ChairManagement(String email,String Action,MainFram fram){
        this.email=email;
        this.Action=Action;
        this.Fram=fram;
        this.setSize(2560,1440);
        this.setLayout(null);
        l1=new JLabel("Created by Ahmed Ramadan");
        l1.setBounds(680,700,250,60);
        this.add(l1);

        l2=new JLabel("Chair Management serves");
        b1=new JButton("add Chair");
        b2=new JButton("Remove Chair");
        b3=new JButton("Chair adjustment");
        b4=new JButton("Return to main menu");
        b5=new JButton("Return to main of Hall Supervisors Serves");
        b6=new JButton("Exit the program");

        l2.setBounds(690,220,250,60);
        b1.setBounds(460,270,210,30);
        b2.setBounds(680,270,210,30);
        b3.setBounds(900,270,210,30);
        b5.setBounds(500,320,500,35);
        b4.setBounds(460,370,210,30);
        b6.setBounds(900,370,210,30);

        b1.setFocusable(false);
        b2.setFocusable(false);
        b3.setFocusable(false);
        b4.setFocusable(false);
        b5.setFocusable(false);
        b6.setFocusable(false);

        this.add(l2);
        this.add(b1);
        this.add(b2);
        this.add(b3);
        this.add(b4);
        this.add(b5);
        this.add(b6);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);




        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String Action2;
        if (e.getSource()==b1) {
            Action2=b1.getText();
            addSeat addSeat= new addSeat(email,Action,Action2,Fram);
            Fram.getPanel().add(addSeat,"add Seat");
            Fram.ShowPanal("add Seat");

        } else if (e.getSource()==b2) {
            Action2=b2.getText();
            RemoveSeat removeSeat=new RemoveSeat(Action,Action2,email,Fram);
            Fram.getPanel().add(removeSeat,"Remove Seat");
            Fram.ShowPanal("Remove Seat");

        } else if (e.getSource()==b3) {
            Action2=b3.getText();
           ChairAdjustement chairAdjustement= new ChairAdjustement(email,Action,Action2,Fram);
            Fram.getPanel().add(chairAdjustement,"chair Adjustement");
            Fram.ShowPanal("chair Adjustement");
        }else if(e.getSource()==b4){
           Fram.ShowPanal("Home");
        } else if (e.getSource()==b5) {
           Fram.ShowPanal("Hall Supervisor");
        } else if (e.getSource()==b6) {
            System.exit(0);
        }

    }
}

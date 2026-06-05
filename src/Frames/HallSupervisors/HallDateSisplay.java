package Frames.HallSupervisors;

import Frames.MainFram;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class HallDateSisplay extends JPanel implements ActionListener {
    MainFram fram;

    public HallDateSisplay(MainFram fram){
        this.fram=fram;
        this.setSize(2560,1440);
        this.setLayout(null);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}


package Frames.CustomerServes;

import Frames.MainFram;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ShowAllBookingPanal  extends JPanel implements ActionListener {
    MainFram fram;
    public ShowAllBookingPanal(MainFram fram){
        this.fram=fram;
        this.setSize(2560,1440);
        this.setLayout(null);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}


package Serves.HallSupervisorServes;

import DAO.*;
import Frames.MainFram;

import javax.swing.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class RemoveHallServes {

    AdminDAO adminDAO=new AdminDAO();
    HallSuperviserDAO hallSuperviserDAO=new HallSuperviserDAO();

    MainFram fram;
    public RemoveHallServes(MainFram fram){
        this.fram=fram;
    }

    public ArrayList<String> getHallnum(){
        return adminDAO.gethallnumber();
    }

    public void deleteHall(String hallId,String Action ,String email,String Date,String user) throws SQLException {
        ResultSet rs = adminDAO.getTitlehall(hallId);

        if (rs.next()) {
            String name = rs.getString("Title");
            JOptionPane.showMessageDialog(null, "The theater you selected for the " + name + " movie you're showing in needs to be changed to a different location for the first movie.");
            fram.ShowPanal("Hall Supervisor");
        } else {
            int row = hallSuperviserDAO.RemoveHall(hallId);

            if (row > 0) {

                adminDAO.addAction(Action, email, Date, user);
                JOptionPane.showMessageDialog(null, "Hall Remove Successfully");
                JOptionPane.showMessageDialog(null, "Now go back to Halls Supervisor services");
                fram.ShowPanal("Hall Supervisor");

            }
        }
    }
}
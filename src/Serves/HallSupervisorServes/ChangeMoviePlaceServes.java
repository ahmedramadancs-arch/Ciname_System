package Serves.HallSupervisorServes;

import DAO.AdminDAO;
import DAO.HallSuperviserDAO;
import Frames.MainFram;

import javax.swing.*;
import java.util.ArrayList;

public class ChangeMoviePlaceServes {

    MainFram fram;

    public ChangeMoviePlaceServes(MainFram fram) {
        this.fram=fram;
    }

    AdminDAO adminDAO=new AdminDAO();
    HallSuperviserDAO hallSuperviserDAO=new HallSuperviserDAO();

    public ArrayList<String> getTitle(){
        return adminDAO.getTitle();
    }

    public ArrayList<String> getHallNum(){
        return adminDAO.gethallnumber();
    }

    public void ChangePlace(String hallId,String Title,String Action ,String email,String Date,String user){
        int row=hallSuperviserDAO.SethallId(hallId,Title);

        if(row>0) {
            adminDAO.addAction(Action,email,Date,user);
            JOptionPane.showMessageDialog(null, "The change was successfully implemented");
            JOptionPane.showMessageDialog(null, "Now go back to Halls Supervisor services");
            fram.ShowPanal("Hall Supervisor");
        }
    }




}
package Serves.CustomerServes;

import DAO.AdminDAO;
import DAO.CustomerDAO;
import DAO.HallSuperviserDAO;

import javax.swing.*;
import java.util.ArrayList;

public class BookingTicketServes {
    AdminDAO adminDAO=new AdminDAO();
    HallSuperviserDAO hallSuperviserDAO=new HallSuperviserDAO();
    CustomerDAO customerDAO=new CustomerDAO();
    public ArrayList<String> getTitle(){
        return adminDAO.getTitle();

    }

    public void action(JComboBox<String> c1,JComboBox<String> c2,String Movie){
        c2.removeAllItems();

        if(c1.getSelectedItem()==null){
            return;
        }

        String hallnum=customerDAO.getHallId(Movie);
        int hallId=hallSuperviserDAO.getHallId(hallnum);
        for(String Seat:hallSuperviserDAO.getSeatnum(hallId)){
            c2.addItem(Seat);
        }


    }
}
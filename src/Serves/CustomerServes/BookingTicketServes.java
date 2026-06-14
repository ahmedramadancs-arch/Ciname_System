package Serves.CustomerServes;

import DAO.AdminDAO;
import DAO.CustomerDAO;
import DAO.DateBaseConnection;
import DAO.HallSuperviserDAO;

import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class BookingTicketServes {
    AdminDAO adminDAO=new AdminDAO();
    HallSuperviserDAO hallSuperviserDAO=new HallSuperviserDAO();
    CustomerDAO customerDAO=new CustomerDAO();
    Connection con;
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

    public void addBooking(String email){
        con= DateBaseConnection.getConnection();


        try {
            con.setAutoCommit(false);

            String Phone=customerDAO.getPhone(email);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");

            e.printStackTrace();
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.exit(0);
        }


    }
}
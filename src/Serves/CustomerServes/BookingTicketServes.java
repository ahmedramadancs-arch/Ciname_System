package Serves.CustomerServes;

import DAO.AdminDAO;
import DAO.CustomerDAO;
import DAO.DateBaseConnection;
import DAO.HallSuperviserDAO;
import Frames.MainFram;

import javax.swing.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class BookingTicketServes {
    AdminDAO adminDAO=new AdminDAO();
    HallSuperviserDAO hallSuperviserDAO=new HallSuperviserDAO();
    CustomerDAO customerDAO=new CustomerDAO();
    Connection con;
    MainFram fram;
    int hallId;

    public BookingTicketServes(MainFram fram){
        this.fram=fram;
    }
    public ArrayList<String> getTitle(){
        return adminDAO.getTitle();

    }

    public void action(JComboBox<String> c1,JComboBox<String> c2,String Movie){
        con=DateBaseConnection.getConnection();
        c2.removeAllItems();

        if(c1.getSelectedItem()==null){
            return;
        }

        String hallnum=customerDAO.getHallId(Movie,con);
        hallId=hallSuperviserDAO.getHallId(hallnum);
        for(String Seat:hallSuperviserDAO.getSeatnum(hallId)){
            c2.addItem(Seat);
        }



    }

    public void addBooking(String email,String Movie,String SeatNum,String Action,String Date2,String user){
        con= DateBaseConnection.getConnection();


        try {
            con.setAutoCommit(false);

            String Phone=customerDAO.getPhone(email,con);
            String hallnum=customerDAO.getHallId(Movie,con);
            String Date= customerDAO.getDateMovie(Movie,con);
            int MovieId=adminDAO.MovieId(Movie);

            customerDAO.addBookingDAO(email,Phone,Movie,SeatNum,hallnum,Date,con);

            customerDAO.addAction(Action,email,Date2,user,con);
            customerDAO.SetSeatStatue(SeatNum,con,"unavailable",hallId,MovieId);
            int BookingId=customerDAO.getBookingId(SeatNum,con);
            con.commit();

            JOptionPane.showMessageDialog(null,"Booking Ticket Successfully");
            JOptionPane.showMessageDialog(null,"Booking details \nBooking ID:"+BookingId+" \nemail:"+email+"\nPhone:"+Phone+"\nMovie Title:"+Movie+"\nHall:"+hallnum+"\nSeat Number:"+SeatNum+"\nShow Time:"+Date);
            JOptionPane.showMessageDialog(null,"Now Go to Customer Serves");
            fram.ShowPanal("Customer");

        } catch (SQLException e) {
            try {
                con.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
        }finally {
            try {
                con.setAutoCommit(true);
                con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }


    }
}
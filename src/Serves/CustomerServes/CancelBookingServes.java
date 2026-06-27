package Serves.CustomerServes;

import DAO.AdminDAO;
import DAO.CustomerDAO;
import Frames.MainFram;

import javax.swing.*;
import java.sql.ResultSet;
import java.util.ArrayList;

public class CancelBookingServes {
    CustomerDAO customerDAO=new CustomerDAO();
    AdminDAO adminDAO=new AdminDAO();
    ResultSet rs;
    MainFram fram;
    public CancelBookingServes(MainFram fram){
        this.fram=fram;
    }
    public ArrayList<Integer> getBookingId(String email){
        return customerDAO.getBookingIdArraylist(email);
    }

    public void CancelBooking(int BookingId,String Action ,String email,String Date,String user){
        rs=customerDAO.getBookingDetails(BookingId);
        String MovieTitle=null,Seatnum=null,hall=null,dateMovie=null;
        try {
            if(rs.next()) {
                MovieTitle = rs.getString("MovieTitle");
                Seatnum = rs.getString("SeatNumber");
                hall = rs.getString("hall");
                dateMovie = rs.getString("dateMovie");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        int MovieId=adminDAO.MovieId(MovieTitle);

        int result = JOptionPane.showConfirmDialog(
                null,
                "Booking Details \nMovie Title:" + MovieTitle +
                        "\nSeat Number:" + Seatnum +
                        "\nHall:" + hall +
                        "\nShow Time:" + dateMovie +
                        "\nAre you Sure You Want Delete this Booking",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if(result==JOptionPane.YES_OPTION){
           int row= customerDAO.CancelBooking(BookingId);
           if(row>0) {
               adminDAO.addAction(Action, email, Date, user);
               int hallId = customerDAO.getHallId(hall);
               customerDAO.SetSeatStatue(Seatnum, "Available", hallId,MovieId);
               JOptionPane.showMessageDialog(null, "Cancel Booking Successfully");
               JOptionPane.showMessageDialog(null, "Now Go to Customer Serves");
               fram.ShowPanal("Customer");
           }

        }else if(result==JOptionPane.NO_OPTION){
            JOptionPane.showMessageDialog(null, "Booking was not deleted.");
        }

    }
}
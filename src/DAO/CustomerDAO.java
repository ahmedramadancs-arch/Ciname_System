package DAO;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class CustomerDAO {
    Connection con;

    public String getHallId(String Movie,Connection con){
        try {
            String sql="SELECT hallId FROM Movie WHERE Title=?";
            PreparedStatement p1= con.prepareStatement(sql);
            p1.setString(1,Movie);
            ResultSet rs=p1.executeQuery();
            String hallId;
            if(rs.next()){
                hallId=rs.getString("hallId");
            }else {
                hallId=null;
            }
            rs.close();
            p1.close();
            return hallId;


        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");
            //System.exit(0);
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, e.getMessage());
            return null;
        }
    }


    public String getPhone(String email,Connection con){
        try {
            String sql="SELECT Phone FROM CustomerRegisterTable WHERE email=?";
            PreparedStatement p=con.prepareStatement(sql);
            p.setString(1,email);
            ResultSet rs=p.executeQuery();
            String Phone;
            if(rs.next()){
                Phone=rs.getString("Phone");
            }else {
                Phone=null;
            }
            rs.close();
            p.close();
            return Phone;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");

            e.printStackTrace();
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.exit(0);
            return null;
        }
    }

    public String getDateMovie(String Title,Connection con){
        try {
            String sql="SELECT showTime FROM Movie WHERE Title=?";
            PreparedStatement p=con.prepareStatement(sql);
            p.setString(1,Title);
            ResultSet rs=p.executeQuery();

            String Date=null;

            if (rs.next()){
                Date=rs.getString("showTime");
            }

            rs.close();
            p.close();
            return Date;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");

            e.printStackTrace();
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.exit(0);
            return null;
        }
    }

    public void addBookingDAO(String email,String Phone,String MovieTitle,String SeatNumber,String hall,String dateMovie,Connection con){
        try {
            String sql="INSERT INTO Booking(email,Phone,MovieTitle,SeatNumber,hall,dateMovie) VALUES(?,?,?,?,?,?)";
            PreparedStatement p=con.prepareStatement(sql);
            p.setString(1,email);
            p.setString(2,Phone);
            p.setString(3,MovieTitle);
            p.setString(4,SeatNumber);
            p.setString(5,hall);
            p.setString(6,dateMovie);
            p.executeUpdate();

            p.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");

            e.printStackTrace();
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.exit(0);
        }
    }
    public void addAction(String Action ,String email,String Date,String user,Connection con){
        try {

            String sql5 = "INSERT INTO Actions" + "(Action,email,Date,user)" + "VALUES(?,?,?,?)";
            PreparedStatement p5 = con.prepareStatement(sql5);
            p5.setString(1, Action);
            p5.setString(2, email);
            p5.setString(3, Date);
            p5.setString(4, user);
            p5.executeUpdate();


        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again later");
            System.exit(0);
            System.out.println(e);
        }
    }

    public void SetSeatStatue(String Seatnum,Connection con,String SeatStatue,int Hallid,int MovieId){
        try {
            String sql="UPDATE SeatMovie "+"SET SeatStatus=? "+"WHERE SeatNumber=? AND HallID=? AND MovieId=?";
            PreparedStatement p=con.prepareStatement(sql);
            p.setString(1,SeatStatue);
            p.setString(2,Seatnum);
            p.setInt(3,Hallid);
            p.setInt(4,MovieId);
            p.executeUpdate();
            p.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again later");
            System.exit(0);
            System.out.println(e);
        }
    }

    public int getBookingId(String SeatNum,Connection con){
        try {
            String sql="SELECT BookingId FROM Booking WHERE SeatNumber=?";
            PreparedStatement p=con.prepareStatement(sql);
            p.setString(1,SeatNum);
            ResultSet rs=p.executeQuery();
            if(rs.next()){
                return rs.getInt("BookingId");
            }else {
                return 0;
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again later");
            System.exit(0);
            System.out.println(e);
            return 0;
        }
    }

    public ArrayList<Integer> getBookingIdArraylist(String email){
        con=DateBaseConnection.getConnection();
        ArrayList<Integer> BookingId=new ArrayList<>();
        try {
            String sql="SELECT BookingId FROM Booking WHERE email=?";
            PreparedStatement p=con.prepareStatement(sql);
            p.setString(1,email);
            ResultSet rs=p.executeQuery();
            while (rs.next()){
                BookingId.add(rs.getInt("BookingId"));
            }
            rs.close();
            p.close();
            DateBaseConnection.closedConnection();
            return BookingId;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again later");
            System.exit(0);
            System.out.println(e);
            return null;
        }
    }

    public int CancelBooking(int BookingId){
        con=DateBaseConnection.getConnection();
        try {
            String sql="DELETE FROM Booking WHERE BookingId=?";
            PreparedStatement p= con.prepareStatement(sql);
            p.setInt(1,BookingId);
            int row=p.executeUpdate();
            p.close();
            DateBaseConnection.closedConnection();
            return row;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again later");
            System.exit(0);
            System.out.println(e);
            return 0;
        }

    }

    public ResultSet getBookingDetails(int BookingId){
        con=DateBaseConnection.getConnection();
        try {
            String sql="SELECT "+"MovieTitle,SeatNumber,hall,dateMovie "+"FROM Booking WHERE BookingId=?";
            PreparedStatement p=con.prepareStatement(sql);
            p.setInt(1,BookingId);
            ResultSet rs=p.executeQuery();
            DateBaseConnection.closedConnection();
            return rs;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again later");
            System.exit(0);
            System.out.println(e);
            return null;
        }
    }
    public void SetSeatStatue(String Seatnum,String SeatStatue,int Hallid,int MovieId){
        con=DateBaseConnection.getConnection();
        try {
            String sql="UPDATE SeatMovie "+"SET SeatStatus=? "+"WHERE SeatNumber=? AND HallID=? AND MovieId=?";
            PreparedStatement p=con.prepareStatement(sql);
            p.setString(1,SeatStatue);
            p.setString(2,Seatnum);
            p.setInt(3,Hallid);
            p.setInt(4,MovieId);
            p.executeUpdate();
            p.close();
            DateBaseConnection.closedConnection();


        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again later");
            System.exit(0);
            System.out.println(e);
        }
    }
    public int getHallId(String hall){
        con=DateBaseConnection.getConnection();
        try {
            String sql="SELECT hallId FROM halls WHERE hallnumber=?";
            PreparedStatement p1= con.prepareStatement(sql);
            p1.setString(1,hall);
            ResultSet rs=p1.executeQuery();
            int hallId;
            if(rs.next()){
                hallId=rs.getInt("hallId");
            }else {
                hallId=0;
            }
            rs.close();
            p1.close();
            DateBaseConnection.closedConnection();
            return hallId;


        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");
            //System.exit(0);
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, e.getMessage());
            return 0;
        }
    }

}
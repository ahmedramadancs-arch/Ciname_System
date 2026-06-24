package DAO;


import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class HallSuperviserDAO {
    Connection con;

    public int getHallId(String hallnum){
        try {
            con=DateBaseConnection.getConnection();
            String sql="SELECT hallId FROM halls WHERE hallnumber=? ";
            PreparedStatement p= con.prepareStatement(sql);
            p.setString(1,hallnum);
            ResultSet rs=p.executeQuery();

            if(rs.next()){
                return rs.getInt("hallId");
            }
            rs.close();
            p.close();
            DateBaseConnection.closedConnection();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");
            System.exit(0);
            System.out.println(e);
            return 0;
        }
        return -1;
    }

    public int SetHallSize(int hallSize,int numOfSeat,String hallnum){
        try {
            con=DateBaseConnection.getConnection();
            String sql2="UPDATE halls "+"SET hallSize=? "+"WHERE hallnumber=? ";
            PreparedStatement p1=con.prepareStatement(sql2);
            p1.setInt(1,hallSize+numOfSeat);
            p1.setString(2,hallnum);
            int row=p1.executeUpdate();
            p1.close();
            DateBaseConnection.closedConnection();
            return row;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");
            System.exit(0);
            System.out.println(e);
            return 0;
        }
    }

    public void addSeat(int i,String SeatType,int hallId,String SeatState,String Seat){
        try {
            con=DateBaseConnection.getConnection();
            String sql3="INSERT INTO Seat "+"(SeatNumber,SeatType,HallID,SeatState) "+"VALUES (?,?,?,?)";
            PreparedStatement p2= con.prepareStatement(sql3);
            p2.setString(1,Seat +i);
            p2.setString(2,SeatType);
            p2.setInt(3,hallId);
            p2.setString(4,SeatState);
            p2.executeUpdate();
            p2.close();
            DateBaseConnection.closedConnection();


        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");
            System.exit(0);
            System.out.println(e);
        }
    }

    public int getHallSize(String hallnum){
        try {
            con=DateBaseConnection.getConnection();
            String sql="SELECT hallSize FROM halls WHERE hallnumber=? ";
            PreparedStatement p= con.prepareStatement(sql);
            p.setString(1,hallnum);
            ResultSet rs=p.executeQuery();
            if(rs.next()){
                return rs.getInt("hallSize");
            }
            p.close();
            rs.close();
            DateBaseConnection.closedConnection();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");
            System.exit(0);
            System.out.println(e);
            return 0;
        }
        return -1;
    }

    public ArrayList<String> getSeatnum(int hallId){
        try {
            ArrayList<String> Seatnum=new ArrayList<>();
            con=DateBaseConnection.getConnection();
            String sql2 = "SELECT SeatNumber FROM Seat WHERE HallID=? AND SeatState=?";
            PreparedStatement p2 = con.prepareStatement(sql2);
            p2.setInt(1, hallId);
            p2.setString(2,"Available");
            ResultSet rs3 = p2.executeQuery();
            while (rs3.next()){
               Seatnum.add(rs3.getString("SeatNumber"));
            }

            rs3.close();
            p2.close();
            DateBaseConnection.closedConnection();

            return Seatnum;


        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");
            //System.exit(0);
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, e.getMessage());
            return null;
        }

    }

    public int SetSeatType(String SeatType,int hallId,String SeatNumber){
        try {
            con=DateBaseConnection.getConnection();
            String sql = "UPDATE Seat " + "SET SeatType=?" + "WHERE HallID=? And SeatNumber=?";
            PreparedStatement p = con.prepareStatement(sql);
            p.setString(1, SeatType);
            p.setInt(2, hallId);
            p.setString(3, SeatNumber);
            int row = p.executeUpdate();
            p.close();
            DateBaseConnection.closedConnection();
            return row;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");
            System.exit(0);
            System.out.println(e);
            return 0;
        }
    }

    public int DeleteSeat(String SeatNumber){
        try {
            con=DateBaseConnection.getConnection();
            String sql="DELETE FROM Seat WHERE SeatNumber=?";
            PreparedStatement p= con.prepareStatement(sql);
            p.setString(1,SeatNumber);
            int rows=p.executeUpdate();
            p.close();
            DateBaseConnection.closedConnection();
            return rows;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");
            System.exit(0);
            System.out.println(e);
            return 0;
        }
    }

    public int addHall(String hallNumber,String HallSize){
        try {
            con=DateBaseConnection.getConnection();

            String sql="INSERT INTO halls "+"(hallnumber,hallSize) "+"VALUES(?,?) ";
            PreparedStatement p1= con.prepareStatement(sql);
            p1.setString(1,hallNumber);
            p1.setString(2,HallSize);
            int rows=p1.executeUpdate();
            p1.close();
            DateBaseConnection.closedConnection();
            return rows;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");
            System.exit(0);
            System.out.println(e);
            return 0;
        }
    }

    public int SethallId(String hallId,String Title){
        try {
            con=DateBaseConnection.getConnection();
            String sql="UPDATE Movie "+"SET hallId=? "+"WHERE Title=? ";
            PreparedStatement p= con.prepareStatement(sql);
            p.setString(1,hallId);
            p.setString(2,Title);
            int row=p.executeUpdate();
            p.close();
            DateBaseConnection.closedConnection();
            return row;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");
            System.exit(0);
            System.out.println(e);
            return 0;
        }


    }

    public int RemoveHall(String hallnum){
        try {
            con=DateBaseConnection.getConnection();
            String sql3 = "DELETE FROM halls WHERE hallnumber=?";
            PreparedStatement p3 = con.prepareStatement(sql3);
            p3.setString(1, hallnum);
            int row = p3.executeUpdate();
            p3.close();
            DateBaseConnection.closedConnection();
            return row;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again later");
            System.exit(0);
            System.out.println(e);
            return 0;

        }
    }

    public ArrayList<String> getSeatWithhallId(String SeatType,int hallId){
        try {
            con=DateBaseConnection.getConnection();
            ArrayList<String> Seatnum=new ArrayList<>();
            String sql1 = "SELECT SeatNumber FROM Seat WHERE SeatType=? AND HallID=?";
            PreparedStatement p1 = con.prepareStatement(sql1);
            p1.setString(1,SeatType);
            p1.setInt(2, hallId);
            ResultSet rs1 = p1.executeQuery();

            while (rs1.next()) {
                Seatnum.add(rs1.getString("SeatNumber"));
            }

            rs1.close();
            p1.close();
            DateBaseConnection.closedConnection();
            return Seatnum;

        }catch (Exception e){
            JOptionPane.showMessageDialog(null,"Sorry try again later");
            System.exit(0);
            System.out.println(e);
            return null;

        }
    }

    public int setHallSizeWithDelete(int hallSize,String hallnum){
        try {
            con=DateBaseConnection.getConnection();
            String sql3 = "UPDATE halls " + "SET hallSize=? " + "WHERE hallnumber=? ";

            PreparedStatement p1 = con.prepareStatement(sql3);
            p1.setInt(1, hallSize - 1);
            p1.setString(2, hallnum);

            int row=p1.executeUpdate();
            p1.close();
            DateBaseConnection.closedConnection();
            return row;


        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again later");
            System.exit(0);
            System.out.println(e);
            return 0;

        }
    }

}
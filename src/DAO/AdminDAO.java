package DAO;

import javax.swing.*;
import java.sql.*;

public class AdminDAO {
    Connection con;

    public int gethallnumber(){
        try {
            con=DateBaseConnection.getConnection();
            String l = "SELECT hallnumber FROM halls";
            PreparedStatement n1 = con.prepareStatement(l);
            ResultSet rs = n1.executeQuery();
            while (rs.next()){
                return rs.getInt("hallnumber");
            }
            rs.close();
            n1.close();
            DateBaseConnection.closedConnection();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");
            System.exit(0);
            System.out.println(e);
            return 0;
        }
        return -1;
    }

    public int addMovie(String Title, String genre, String Rating, String price, String email, String hallId, Date ShowTimw){
        try {
            con=DateBaseConnection.getConnection();
            String sql = "INSERT INTO Movie(Title,genre,Rating,Price,email,hallId,showTime) VALUES(?,?,?,?,?,?,?)";
            PreparedStatement p1 = con.prepareStatement(sql);
            p1.setString(1, Title);
            p1.setString(2, genre);
            p1.setString(3, Rating);
            p1.setString(4, price);
            p1.setString(5, email);
            p1.setString(6, hallId);
            p1.setDate(7, ShowTimw);

            int rows = p1.executeUpdate();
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

    public int SetShowTime(String ShowTime,String Title){
        try {
            con=DateBaseConnection.getConnection();
            String sql = "UPDATE Movie SET showTime=? WHERE Title=?";
            PreparedStatement p = con.prepareStatement(sql);
            p.setString(1,ShowTime);
            p.setString(2, Title);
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

    public String getTitle(){
        try {
            con=DateBaseConnection.getConnection();
            String sql = "SELECT Title FROM Movie";
            PreparedStatement p = con.prepareStatement(sql);
            ResultSet rs = p.executeQuery();
           while (rs.next()){
               return rs.getString("Title");
           }
           rs.close();
           p.close();
           DateBaseConnection.closedConnection();
        }catch (Exception l){
            JOptionPane.showMessageDialog(null,"Sorry try again later");
            System.exit(0);
            System.out.println(l);
            return null;
        }
        return null;

    }

    public ResultSet getMovie(String Title){
        try {
            con=DateBaseConnection.getConnection();
            String sql2 = "SELECT*FROM Movie WHERE Title=?";
            PreparedStatement p2 = con.prepareStatement(sql2);
            p2.setString(1,Title);
            ResultSet rs=p2.executeQuery();
            return rs;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again later");
            System.exit(0);
            System.out.println(e);
            return null;
        }
    }

    public int setPrice(String price,String Title){
        try {
            con=DateBaseConnection.getConnection();
            String sql3="UPDATE Movie "+"SET Price=? "+"WHERE Title=? ";
            PreparedStatement p3=con.prepareStatement(sql3);
            p3.setString(1,price);
            p3.setString(2,Title);
            int rs2=p3.executeUpdate();
            p3.close();
            DateBaseConnection.closedConnection();
            return rs2;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again later");
            System.exit(0);
            System.out.println(e);
            return 0;

        }
    }

    public int DeleteMovie(String Title){
        try {
            con=DateBaseConnection.getConnection();
            String sql="DELETE FROM Movie WHERE Title=?";
            PreparedStatement p= con.prepareStatement(sql);
            p.setString(1,Title);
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

    public void addAction(String Action ,String email,String Date,String user){
        try {
            con=DateBaseConnection.getConnection();
            String sql5 = "INSERT INTO Actions" + "(Action,email,Date,user)" + "VALUES(?,?,?,?)";
            PreparedStatement p5 = con.prepareStatement(sql5);
            p5.setString(1, Action);
            p5.setString(2, email);
            p5.setString(3, Date);
            p5.setString(4, user);
            p5.executeUpdate();
            DateBaseConnection.closedConnection();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again later");
            System.exit(0);
            System.out.println(e);
        }
    }



}
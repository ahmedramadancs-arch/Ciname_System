package DAO;

import javax.swing.*;
import java.sql.*;

public class AdminDAO {
    Connection con;

    public ResultSet gethallnumber(){
        try {
            con=DateBaseConnection.getConnection();
            String l = "SELECT hallnumber FROM halls";
            PreparedStatement n1 = con.prepareStatement(l);
            ResultSet rs = n1.executeQuery();
            n1.close();
            return rs;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");
            System.exit(0);
            System.out.println(e);
            return null;
        }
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
            DateBaseConnection.closedConnection();
            p1.close();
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
            DateBaseConnection.closedConnection();
            p.close();
            return row;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");
            System.exit(0);
            System.out.println(e);
            return 0;
        }
    }

    public ResultSet getTitle(){
        try {
            con=DateBaseConnection.getConnection();
            String sql = "SELECT Title FROM Movie";
            PreparedStatement p = con.prepareStatement(sql);
            ResultSet rs = p.executeQuery();
            p.close();
            return rs;
        }catch (Exception l){
            JOptionPane.showMessageDialog(null,"Sorry try again later");
            System.exit(0);
            System.out.println(l);
            return null;
        }

    }

    public ResultSet getMovie(String Title){
        try {
            con=DateBaseConnection.getConnection();
            String sql2 = "SELECT*FROM Movie WHERE Title=?";
            PreparedStatement p2 = con.prepareStatement(sql2);
            p2.setString(1,Title);
            ResultSet rs=p2.executeQuery();
            p2.close();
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

    






}
package DAO;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerDAO {
    Connection con;

    public String getHallId(String Movie){
        try {
            con=DateBaseConnection.getConnection();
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
            DateBaseConnection.closedConnection();
            return hallId;


        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");
            //System.exit(0);
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, e.getMessage());
            return null;
        }
    }


    public String getPhone(String email){
        try {
            con=DateBaseConnection.getConnection();
            String sql="SELECT Phone FROM AdmainRegister WHERE email=?";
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
            DateBaseConnection.closedConnection();
            return Phone;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Sorry try again Later");

            e.printStackTrace();
            JOptionPane.showMessageDialog(null, e.getMessage());
            System.exit(0);
            return null;
        }
    }

    




}
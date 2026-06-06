package DAO;

import Frames.MainFram;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDAO {
    Connection con;
    MainFram firm;

    public LoginDAO(MainFram fram){
        this.firm=fram;
    }

    public void addadminLogin(String email, String password, String Type, String DateAndTime) {

        try {
            con = DateBaseConnection.getConnection();
            String sql = "SELECT*FROM AdmainRegister WHERE email=? AND Password=?";
            PreparedStatement p1 = con.prepareStatement(sql);
            p1.setString(1, email);
            p1.setString(2, password);
            ResultSet rs = p1.executeQuery();

            if (rs.next()) {
                String sql2 = "INSERT INTO LoginTable " + "(email,Password,Type,DateAndTime) " + "VALUES(?,?,?,?)";
                PreparedStatement p2 = con.prepareStatement(sql2);
                p2.setString(1, email);
                p2.setString(2, password);
                p2.setString(3, Type);
                p2.setString(4, DateAndTime);
                p2.executeUpdate();
                p2.close();
                rs.close();
                p1.close();
                DateBaseConnection.closedConnection();
                JOptionPane.showMessageDialog(null,"Login Successfully");
                JOptionPane.showMessageDialog(null,"Welcome");
                firm.ShowPanal("Admin");


            } else {
                JOptionPane.showMessageDialog(null, "email or Password are wrong");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Sorry try again Later");
            System.exit(0);
            System.out.println(e);

        }
    }

    public void addCustomerLogin(String email, String password, String Type, String DateAndTime) {

        try {
            con = DateBaseConnection.getConnection();
            String sql3 = "SELECT*FROM CustomerRegisterTable WHERE email=? AND Password=?";
            PreparedStatement p3 = con.prepareStatement(sql3);
            p3.setString(1, email);
            p3.setString(2, password);
            ResultSet rs1 = p3.executeQuery();


            if (rs1.next()) {
                String sql2 = "INSERT INTO LoginTable" + "(email,Password,Type,DateAndTime) " + "VALUES(?,?,?,?)";
                PreparedStatement p2 = con.prepareStatement(sql2);
                p2.setString(1, email);
                p2.setString(2, password);
                p2.setString(3, Type);
                p2.setString(4, DateAndTime);
                p2.executeUpdate();
                p2.close();
                rs1.close();
                DateBaseConnection.closedConnection();
                JOptionPane.showMessageDialog(null,"Login Successfully");
                JOptionPane.showMessageDialog(null,"Welcome");
                firm.ShowPanal("Customer");

            }else {
                JOptionPane.showMessageDialog(null, "email or Password are wrong");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Sorry try again Later");
            System.exit(0);
            System.out.println(e);
        }
    }

    public void addHallSuperviserLogin(String email, String password, String Type, String DateAndTime) {

        try {
            con = DateBaseConnection.getConnection();
            String sql4="SELECT*FROM HallsSupervisorRegister WHERE email=? AND Password=?";
            PreparedStatement p1 = con.prepareStatement(sql4);
            p1.setString(1, email);
            p1.setString(2, password);
            ResultSet rs = p1.executeQuery();

            if (rs.next()) {
                String sql2 = "INSERT INTO LoginTable " + "(email,Password,Type,DateAndTime) " + "VALUES(?,?,?,?)";
                PreparedStatement p2 = con.prepareStatement(sql2);
                p2.setString(1, email);
                p2.setString(2, password);
                p2.setString(3, Type);
                p2.setString(4, DateAndTime);
                p2.executeUpdate();
                p2.close();
                rs.close();
                p1.close();
                DateBaseConnection.closedConnection();
                JOptionPane.showMessageDialog(null,"Login Successfully");
                JOptionPane.showMessageDialog(null,"Welcome");
                firm.ShowPanal("Hall Supervisor");

            } else {
                JOptionPane.showMessageDialog(null, "email or Password are wrong");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Sorry try again Later");
            System.exit(0);
            System.out.println(e);

        }
    }

    public void addAdminRegister(String firstName,String SecandName,String email,String phone,String password,String Ginder){
        try {
            con=DateBaseConnection.getConnection();
            String sql = "INSERT INTO AdmainRegister " + "(firstName,secandName,email,Phone,Password,Ginder) " + "VALUES (?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, firstName);
            ps.setString(2, SecandName);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, password);
            ps.setString(6, Ginder);

            ps.executeUpdate();
            ps.close();
            DateBaseConnection.closedConnection();

            JOptionPane.showMessageDialog(null, "The account was successfully created");
            JOptionPane.showMessageDialog(null,"Now go back to Log in");
            firm.ShowPanal("Login");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Sorry try again Later");
            System.exit(0);
            System.out.println(e);
        }
    }

    public void addCustomerRegister(String firstName,String SecandName,String email,String phone,String password,String Ginder){
        try {
            con=DateBaseConnection.getConnection();
            String sql = "INSERT INTO CustomerRegisterTable " + "(firstName,secandName,email,Phone,Password,Ginder) " + "VALUES (?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, firstName);
            ps.setString(2, SecandName);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, password);
            ps.setString(6, Ginder);

            ps.executeUpdate();
            ps.close();
            DateBaseConnection.closedConnection();
            JOptionPane.showMessageDialog(null, "The account was successfully created");
            JOptionPane.showMessageDialog(null,"Now go back to Log in");
            firm.ShowPanal("Login");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Sorry try again Later");
            System.exit(0);
            System.out.println(e);
        }
    }

    public void addHallSuperviserRegister(String firstName,String SecandName,String email,String phone,String password,String Ginder){
        try {
            con=DateBaseConnection.getConnection();
            String sql = "INSERT INTO HallsSupervisorRegister " + "(firstName,secandName,email,Phone,Password,Ginder) " + "VALUES (?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, firstName);
            ps.setString(2, SecandName);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, password);
            ps.setString(6, Ginder);

            ps.executeUpdate();
            ps.close();
            DateBaseConnection.closedConnection();
            JOptionPane.showMessageDialog(null, "The account was successfully created");
            JOptionPane.showMessageDialog(null,"Now go back to Log in");
            firm.ShowPanal("Login");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Sorry try again Later");
            System.exit(0);
            System.out.println(e);
        }
    }

    public void addAdminNewPass(String email,String password) {
        try {
            con=DateBaseConnection.getConnection();
            String sql2 = "SELECT*FROM AdmainRegister WHERE email=?";
            PreparedStatement h2 = con.prepareStatement(sql2);
            h2.setString(1, email);
            ResultSet rs = h2.executeQuery();

            if (rs.next()) {
                String sql = "UPDATE AdmainRegister " + "SET Password=? " + "WHERE email=?";
                PreparedStatement h1 = con.prepareStatement(sql);

                h1.setString(1, password);
                h1.setString(2, email);
                h1.executeUpdate();

                h1.close();
                h2.close();
                rs.close();
                DateBaseConnection.closedConnection();
                JOptionPane.showMessageDialog(null,"Updated Successfully");
                JOptionPane.showMessageDialog(null,"Now go back to Log in");
                firm.ShowPanal("Login");

            }
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Sorry try again Later");
            System.exit(0);
            System.out.println(e);
            }
        }

        public void addCustomerNewPass(String email,String password) {
            try {
                con=DateBaseConnection.getConnection();
                String sql2="SELECT*FROM CustomerRegisterTable WHERE email=?";
                PreparedStatement h2 = con.prepareStatement(sql2);
                h2.setString(1, email);
                ResultSet rs = h2.executeQuery();

                if (rs.next()) {
                    String sql="UPDATE CustomerRegisterTable "+"SET Password=? "+"WHERE email=?";

                    PreparedStatement h1 = con.prepareStatement(sql);

                    h1.setString(1, password);
                    h1.setString(2, email);
                    h1.executeUpdate();

                    h1.close();
                    h2.close();
                    rs.close();
                    DateBaseConnection.closedConnection();
                    JOptionPane.showMessageDialog(null,"Updated Successfully");
                    JOptionPane.showMessageDialog(null,"Now go back to Log in");
                    firm.ShowPanal("Login");

                }
            }catch(SQLException e){
                JOptionPane.showMessageDialog(null, "Sorry try again Later");
                System.exit(0);
                System.out.println(e);
            }
        }

        public void addHallSuperviserNewPass(String email,String password) {
            try {
                con=DateBaseConnection.getConnection();
                String sql2="SELECT*FROM HallsSupervisorRegister WHERE email=?";
                PreparedStatement h2 = con.prepareStatement(sql2);
                h2.setString(1, email);
                ResultSet rs = h2.executeQuery();

                if (rs.next()) {
                    String sql="UPDATE HallsSupervisorRegister "+"SET Password=? "+"WHERE email=?";
                    PreparedStatement h1 = con.prepareStatement(sql);

                    h1.setString(1, password);
                    h1.setString(2, email);
                    h1.executeUpdate();

                    h1.close();
                    h2.close();
                    rs.close();
                    DateBaseConnection.closedConnection();
                    JOptionPane.showMessageDialog(null,"Updated Successfully");
                    JOptionPane.showMessageDialog(null,"Now go back to Log in");
                    firm.ShowPanal("Login");

                }
            }catch(SQLException e){
                JOptionPane.showMessageDialog(null, "Sorry try again Later");
                System.exit(0);
                System.out.println(e);
            }
        }
}
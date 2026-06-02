package DAO;

import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.*;

public class DateBaseConnection {
    private static Connection con;

    public static Connection getConnection(){
        try {
            if(con==null || con.isClosed()){
                con=DataBase.getConnection();

            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Sorry problem is founded");
            e.printStackTrace();
        }
        return con;
    }

    public static void closedConnection(){
        try {
            if(con != null && !con.isClosed()){
                con.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

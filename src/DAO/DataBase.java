package DAO;

import java.sql.Connection;
import java.sql.DriverManager;

public class DataBase {

    private static final String URL =
            "jdbc:ucanaccess://D:/Systems/Ciname System v2/CinameSystem1.accdb";

    public static Connection getConnection() {
        try {
            Connection con = DriverManager.getConnection(URL);
           // System.out.println("Connected Successfully");
            return con;
        } catch (Exception e) {
           // System.out.println("Connection Failed");
            e.printStackTrace();
            return null;
        }
    }
}
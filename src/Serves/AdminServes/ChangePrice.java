package Serves.AdminServes;

import DAO.AdminDAO;
import Frames.MainFram;

import javax.swing.*;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class ChangePrice {
    AdminDAO adminDAO=new AdminDAO();
    MainFram fram;

    public ChangePrice(MainFram fram){
        this.fram=fram;
    }

    public void ChangePrice1(String Title, String price, LocalDate d,String Action,String email) throws SQLException {
        ResultSet rs=adminDAO.getMovie(Title);

        if (rs.next()){
            int row=adminDAO.setPrice(price,Title);

            if(row>0){
                JOptionPane.showMessageDialog(null,"The price Change Successfully");
                Date today = Date.from(d.atStartOfDay(ZoneId.systemDefault()).toInstant());
                SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
                String format=sdf2.format(today);

                adminDAO.addAction(Action,email,format,"Admin");
                JOptionPane.showMessageDialog(null,"Now go back Admin serves");
                fram.ShowPanal("Admin");
            }

        }

    }

    public ArrayList<String> getTitle(){
        return adminDAO.getTitle();
    }

}
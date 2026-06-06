package Serves.AdminServes;

import DAO.AdminDAO;
import Frames.MainFram;

import javax.swing.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class RemoveMovie {
    AdminDAO adminDAO=new AdminDAO();
    MainFram fram;

    public RemoveMovie(MainFram fram){
        this.fram=fram;
    }

    public ArrayList<String> getTitle(){
        return adminDAO.getTitle();
    }

    public void RemoveMovie(String Title, LocalDate d,String Action,String email){
       int row= adminDAO.DeleteMovie(Title);

       if(row>0){
           JOptionPane.showMessageDialog(null,"The film was successfully deleted");
           Date today = Date.from(d.atStartOfDay(ZoneId.systemDefault()).toInstant());
           SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
           String format=sdf2.format(today);

           adminDAO.addAction(Action,email,format,"Admin");
           JOptionPane.showMessageDialog(null,"Now go back Admin serves");
           fram.ShowPanal("Admin");

       }
    }

}
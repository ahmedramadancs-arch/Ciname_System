package Serves.AdminServes;

import DAO.AdminDAO;
import Frames.MainFram;
import com.toedter.calendar.JDateChooser;


import javax.swing.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class ChangeMovieShowTime1 {
    AdminDAO adminDAO=new AdminDAO();
    MainFram firm;

    public ChangeMovieShowTime1(MainFram firm){
        this.firm=firm;
    }

    public void ChangeShowTime(JDateChooser date, LocalDate d,String Title,String Action,String email){
        if (date.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Please select a date first!");
            return;
        }

        Date today = Date.from(d.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date selectedDate = date.getDate();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
        SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);

        if (selectedDate.before(today) && !sdf.format(selectedDate).equals(sdf.format(today))) {
            JOptionPane.showMessageDialog(null, "This date is before today's date!");
        } else {
            String formattedDateStr = sdf.format(selectedDate);
            String format=sdf2.format(today);

            int row=adminDAO.SetShowTime(formattedDateStr,Title);

            if(row>0){
                adminDAO.addAction(Action,email,format,"Admin");
                JOptionPane.showMessageDialog(null, "The Show Time Changed Successfully");
                JOptionPane.showMessageDialog(null,"Now go back Admin serves");
                firm.ShowPanal("Admin");
            }



        }
    }

    public ArrayList<String> getTitle(){
        return adminDAO.getTitle();
    }
}
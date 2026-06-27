package Serves.AdminServes;

import DAO.AdminDAO;
import DAO.HallSuperviserDAO;
import Frames.MainFram;
import com.toedter.calendar.JDateChooser;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import javax.swing.*;

public class addMovie {

    AdminDAO adminDAO=new AdminDAO();
    HallSuperviserDAO hallSuperviserDAO=new HallSuperviserDAO();
    MainFram firm;

    public addMovie(MainFram firm){
        this.firm=firm;
    }

    public void addMovie(JDateChooser date,String Title, String genre, String Rating, String price, String email, String hallId, String Action) throws ParseException {
        if (date.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Please select a date first!");
            return;
        }

        Date selectedDate = date.getDate();

        LocalDate selectedLocalDate = selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate todayLocalDate = LocalDate.now();

        if (selectedLocalDate.isBefore(todayLocalDate)) {
            JOptionPane.showMessageDialog(null, "This date is before today's date!");
        } else {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
            String englishDateStr = sdf.format(selectedDate);

            Date parsedDate = sdf.parse(englishDateStr);
            java.sql.Date sqlDate = new java.sql.Date(parsedDate.getTime());

            int row=adminDAO.addMovie(Title,genre,Rating,price,email,hallId,sqlDate);

            if(row>0){
                JOptionPane.showMessageDialog(null, "Movie added Successfully");
                String currentTodayStr = sdf.format(new Date());
                adminDAO.addAction(Action,email,currentTodayStr,"Admin");
                JOptionPane.showMessageDialog(null, "Now go back Admin serves");
                firm.ShowPanal("Admin");
            }
        }
    }

    public ArrayList<String> getHallnum(){
        return adminDAO.gethallnumber();
    }

    public void addSeatMovie(String title,String hallnum,String Status){
        int MovieId=adminDAO.MovieId(title);
        int hallId=hallSuperviserDAO.getHallId(hallnum);
        ArrayList<ArrayList> list=adminDAO.SeatQuary(hallId);

        ArrayList<String> SeatNumber=list.get(0);
        ArrayList<String > SeatState=list.get(1);

        adminDAO.addSeatMovieDAO(SeatNumber,SeatState,hallId,MovieId,Status);

    }


}
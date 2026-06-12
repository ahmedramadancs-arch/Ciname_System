package Serves.HallSupervisorServes;

import DAO.AdminDAO;
import DAO.HallSuperviserDAO;
import Frames.HallSuperviserServes;
import Frames.MainFram;

import javax.swing.*;
import java.util.ArrayList;

public class ChairManagementServes {

    AdminDAO adminDAO=new AdminDAO();
    HallSuperviserDAO hallSuperviserDAO=new HallSuperviserDAO();
    MainFram firm;

    public ChairManagementServes(MainFram fram){
        this.firm=fram;
    }

    //add Seat Serves
    public void addSeat(int numOfSeat,String hallnum,String SeatType,String SeatState,String Seat,String Action ,String email,String Date,String user,String Action2){

        int hallId=hallSuperviserDAO.getHallId(hallnum);
        int hallSize=hallSuperviserDAO.getHallSize(hallnum);

        int row=hallSuperviserDAO.SetHallSize(hallSize,numOfSeat,hallnum);

        if(row>0) {
            for (int i=1;i<=numOfSeat;i++) {
                hallSuperviserDAO.addSeat(i,SeatType,hallId,SeatState,Seat);
            }

            adminDAO.addAction(Action+"."+Action2,email,Date,user);
            JOptionPane.showMessageDialog(null,"add Seat Successfully");
            JOptionPane.showMessageDialog(null,"Now go back Chair Management serves");
            firm.ShowPanal("chair management");

        }


    }

    public ArrayList<String> gethallnum(){
        return adminDAO.gethallnumber();
    }



    // Chair Adjustement Serves
    public int getHallId(String hallnum){
        return hallSuperviserDAO.getHallId(hallnum);
    }

    public ArrayList<String> getSeatnum(int hallId){
        return hallSuperviserDAO.getSeatnum(hallId);

    }

    public void ChairAdjstement(String SeatType,int hallId,String Seatnumber,String Action ,String email,String Date,String user,String Action2){
       int row=hallSuperviserDAO.SetSeatType(SeatType,hallId,Seatnumber);

       if(row>0){
           adminDAO.addAction(Action+"."+Action2,email,Date,user);
           JOptionPane.showMessageDialog(null, "The change was successfully implemented");
           JOptionPane.showMessageDialog(null,"Now go back Chair Management serves");
           firm.ShowPanal("chair management");

        }

    }


    //Remove Seat Serves

    public void updateC3(JComboBox<String> c3,JComboBox<String> c1,JComboBox<String> c2,String hallnum,String SeatType) {
        c3.removeAllItems();

        if (c1.getSelectedItem() == null || c2.getSelectedItem() == null) {
            return;
        }

        int hallId=hallSuperviserDAO.getHallId(hallnum);

        for (String Seatnum:hallSuperviserDAO.getSeatWithhallId(SeatType,hallId)) {
            c3.addItem(Seatnum);
        }


    }

    public void deleteSeat(String Seatnum,String Action ,String email,String Date,String user,String Action2,String hallnum){
        int rows=hallSuperviserDAO.DeleteSeat(Seatnum);

        if(rows>0) {

            adminDAO.addAction(Action + "." + Action2, email, Date, user);

            int hallSize = hallSuperviserDAO.getHallSize(hallnum);

            if (hallSuperviserDAO.setHallSizeWithDelete(hallSize, hallnum) > 0) {
                JOptionPane.showMessageDialog(null, "The Seat was successfully deleted");
                JOptionPane.showMessageDialog(null, "Now go back Chair Management serves");
                firm.ShowPanal("chair management");

            }

        }
    }
}
package Serves.HallSupervisorServes;

import DAO.*;

public class addHallServes {

    HallSuperviserDAO hallSuperviserDAO=new HallSuperviserDAO();
    AdminDAO adminDAO=new AdminDAO();

    public void addHall(String hallnum,String HallSize,String Action,String email,String Date,String user,int numOfSeat){
        int rows= hallSuperviserDAO.addHall(hallnum,HallSize);
        if(rows>0){
           adminDAO.addAction(Action,email,Date,user);

          int hallId= hallSuperviserDAO.getHallId(hallnum);


          for(int i=0;i<numOfSeat/4;i++){
              hallSuperviserDAO.addSeat(i+1,"VIP",hallId,"Available","V-");

          }
          for (int i=0;i<numOfSeat/4;i++){
              hallSuperviserDAO.addSeat(i+1,"Premium",hallId,"Available","B-");

          }
          for(int i=0;i<numOfSeat/2;i++){
              hallSuperviserDAO.addSeat(i+1,"Regular",hallId,"Available","R-");

          }


        }
    }
}

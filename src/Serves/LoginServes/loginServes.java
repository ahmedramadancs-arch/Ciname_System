package Serves.LoginServes;

import DAO.*;
import Frames.MainFram;

import javax.swing.*;


public class loginServes {

    MainFram fram;
    LoginDAO loginDAO;


    public loginServes(MainFram fram){
        this.fram=fram;
        loginDAO=new LoginDAO(fram);

    }

    public void Login(String roll,String email,String password, String Type, String DateAndTime){
        switch (roll){
            case "Admin":
                loginDAO.addadminLogin(email,password,Type,DateAndTime);

                break;
            case "Customer":
                loginDAO.addCustomerLogin(email,password,Type,DateAndTime);

                break;
            case "Halls Supervisor":
                loginDAO.addHallSuperviserLogin(email,password,Type,DateAndTime);

                break;
        }
    }

    public void newPassword(String roll,String email,String password){
        switch (roll){
            case "Admin":
                loginDAO.addAdminNewPass(email,password);
                break;
            case "Customer":
                loginDAO.addCustomerNewPass(email,password);
                break;
            case "Halls Supervisor":
                loginDAO.addHallSuperviserNewPass(email,password);
                break;
        }
    }

    public void Registor(String roll,String firstName,String SecandName,String email,String phone,String password,String Ginder){
        switch (roll){
            case "Admin":
                loginDAO.addAdminRegister(firstName,SecandName,email,phone,password,Ginder);
                break;
            case "Customer":
                loginDAO.addCustomerRegister(firstName,SecandName,email,phone,password,Ginder);
                break;
            case "Halls Supervisor":
                loginDAO.addHallSuperviserRegister(firstName,SecandName,email,phone,password,Ginder);
                break;
        }
    }




}
package Frames;


import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.time.LocalDate;
import Serves.LoginServes.*;

public class LoginPanal extends JPanel implements ActionListener {

    JTextField j;
    JPasswordField p;
    JLabel l, l2, l3, l4;
    JButton b, b2, b3, b4, b5;
    String roll,email;
    LocalDate date;
    MainFram firm;
    loginServes LoginServes ;


    public LoginPanal(String roll,MainFram Firm){
        this.date=LocalDate.now();
        this.roll=roll;
        this.firm=Firm;
        LoginServes=new loginServes(firm);
        this.setLayout(null);
        j=new JTextField("Enter email");
        p=new JPasswordField();
        l=new JLabel("Enter your account");
        p.setEchoChar((char) 0);
        p.setText("Enter password");
        b=new JButton("Enter");
        l2=new JLabel("I do not have account");
        b2=new JButton("Register now");
        b3=new JButton("Exit the program");
        b4=new JButton("Return to main menu");
        l3=new JLabel("Forget my password");
        b5=new JButton("Change password");
        p.setBounds(500,350,500,35);
        j.setBounds(500,300,500,35);
        l.setBounds(670,220,250,60);
        b.setBounds(500,400,500,35);
        l2.setBounds(500,440,200,50);
        b2.setBounds(750,450,250,25);
        b3.setBounds(500,540,150,25);
        b4.setBounds(750,540,250,25);
        l3.setBounds(500,480,3300,60);
        b5.setBounds(750,500,250,25);
        l4=new JLabel("Created by Ahmed Ramadan");
        l4.setBounds(650,700,250,60);
        this.add(l4);
        j.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if (j.getText().equals("Enter email")){
                    j.setText("");
                }

            }

            @Override
            public void focusLost(FocusEvent e) {
                if(j.getText().isEmpty()){
                    j.setText("Enter email");
                }

            }
        });

        p.addFocusListener(new FocusListener() {
            @Override
            public void focusGained(FocusEvent e) {
                if(String.valueOf(p.getPassword()).equals("Enter password")){
                    p.setText("");
                    p.setEchoChar('*');
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if((String.valueOf(p.getPassword()).isEmpty())){
                    p.setText("Enter password");
                    p.setEchoChar((char) 0);
                }

            }
        });


        b.setFocusable(false);
        b2.setFocusable(false);
        b3.setFocusable(false);
        b4.setFocusable(false);
        b5.setFocusable(false);


        this.add(p);
        this.add(j);
        this.add(l);
        this.add(b);
        this.add(l2);
        this.add(b2);
        this.add(b3);
        this.add(b4);
        this.add(l3);
        this.add(b5);
        b.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        this.setVisible(true);

    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==b){

            email=j.getText();
            AdminServescPanal adminServescPanal=new AdminServescPanal(j.getText(),firm);
            firm.getPanel().add(adminServescPanal,"Admin");
            CustomerSrevesPanal customerSrevesPanal=new CustomerSrevesPanal(firm);
            firm.getPanel().add(customerSrevesPanal,"Customer");
            HallSuperviserServes hallSuperviserServes=new HallSuperviserServes(j.getText(),firm);
            firm.getPanel().add(hallSuperviserServes,"Hall Supervisor");

            LoginServes.Login(roll,email,String.valueOf(p.getPassword()),roll,String.valueOf(date));

        }else if(e.getSource()==b2){
            AdminServescPanal adminServescPanal=new AdminServescPanal(j.getText(),firm);
            firm.getPanel().add(adminServescPanal,"Admin");
            CustomerSrevesPanal customerSrevesPanal=new CustomerSrevesPanal(firm);
            firm.getPanel().add(customerSrevesPanal,"Customer");
            HallSuperviserServes hallSuperviserServes=new HallSuperviserServes(j.getText(),firm);
            firm.getPanel().add(hallSuperviserServes,"Hall Supervisor");
            RegisterPanal Register=new RegisterPanal(roll,firm);
            firm.panel.add(Register,"Register");
            firm.ShowPanal("Register");
        }else if(e.getSource()==b3){
            System.exit(0);
        }else if(e.getSource()==b4){
            firm.ShowPanal("Home");
        } else if (e.getSource()==b5) {
            AdminServescPanal adminServescPanal=new AdminServescPanal(j.getText(),firm);
            firm.getPanel().add(adminServescPanal,"Admin");
            CustomerSrevesPanal customerSrevesPanal=new CustomerSrevesPanal(firm);
            firm.getPanel().add(customerSrevesPanal,"Customer");
            HallSuperviserServes hallSuperviserServes=new HallSuperviserServes(j.getText(),firm);
            firm.getPanel().add(hallSuperviserServes,"Hall Supervisor");
            NewPasswordPanal Password=new NewPasswordPanal(roll,firm);
            firm.panel.add(Password,"Password");
            firm.ShowPanal("Password");
        }


    }
}

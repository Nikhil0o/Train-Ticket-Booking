package org.example.Entities;

import java .util.*;
public class User {
    private String userName;

    private String password;

    private String hashPassword;

    private static List<Ticket> ticket;

    private String userId;

    public User(String userName,String password, String hashPassword, List<Ticket> ticket,String userId){
        this.userName=userName;
        this.password=password;
        this.hashPassword=hashPassword;
        this.ticket=ticket;
        this.userId=userId;
    }
    User(){};
    public String getName(){
        return userName;
    }

    public String getPassword(){
        return password;
    }

    public String getHashPassword(){
        return hashPassword;
    }
    public List<Ticket> getTicketBooked(){
        return ticket;
    }
    public String getUserId(){
        return getUserId();
    }

    public static void ticketBooked(){
        for(int i=0;i<ticket.size();i++){
            System.out.print(ticket.get(i).getTicketInfo());
        }
    }
    public void setUserName(String name){
        userName=name;
    }
    public void setPassword(String password){
        this.password=password;
    }  public void setHashPassword(String hashPassword){
        this. hashPassword=hashPassword;
    }
    public void setTicketBooked(List<Ticket> ticket){
        User.ticket =ticket;
    }
}

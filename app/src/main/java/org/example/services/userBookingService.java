package org.example.services;
import java.lang.reflect.Type;
import java.util.*;

import com.fasterxml.jackson.core.type.TypeReference;
import org.example.Entities.Train;
import org.example.Entities.User;
import java.io.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.util.userServiceUtil;

import javax.swing.text.html.Option;

public class userBookingService {

    private User user;
    List<User> usersList;
    private ObjectMapper objectMapper=new ObjectMapper();


    private static final String USER_PATH= "app\\src\\main\\java\\org\\example\\localDB\\users.json";

    public userBookingService(User user1) throws Exception{
        this.user=user1;
        loadUsers();
    }
    public userBookingService() throws Exception{
        loadUsers();
    }

    public List<User> loadUsers() throws IOException{
        File users =new File(USER_PATH);
        return objectMapper.readValue(users, new TypeReference<List<User>>() {});
    }



    public boolean loginUser(){
        Optional <User> foundUser=usersList.stream().filter(user1 -> {
            return user1.getName().equalsIgnoreCase(user.getName())&& userServiceUtil.checkPassword(user.getPassword(),user1.getHashPassword());
        }).findFirst();
        return foundUser.isPresent();
    }

    public boolean signup(User user1){
        try{
            usersList.add(user1);
            saveUserListToFile();
            return Boolean.TRUE;
        }
        catch (IOException ex){
            return Boolean.FALSE;
        }
    }
    private void saveUserListToFile() throws IOException{
        File userFile=new File(USER_PATH);
        objectMapper.writeValue(userFile,usersList);
    }

    public void fetchBooking(){
        User.ticketBooked();
    }

    public List<Train> getTrains(String source,String destination){
        try{
            trainService trainService=new trainService();
            return trainService.searchTrain(source, destination);
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}

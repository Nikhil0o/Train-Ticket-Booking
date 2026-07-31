package org.example.services;
import java.lang.reflect.Type;
import java.util.*;

import com.fasterxml.jackson.core.type.TypeReference;
import org.example.Entities.User;
import java.io.*;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.swing.text.html.Option;

public class userBookingService {

    private User user;
    List<User> usersList;
    private ObjectMapper objectMapper=new ObjectMapper();

    private static final String USER_PATH= "app\\src\\main\\java\\org\\example\\localDB\\users.json";
    public userBookingService(User user1) throws Exception{
        this.user=user1;
        File users =new File(USER_PATH);
        usersList=objectMapper.readValue(users, new TypeReference<List<User>>() {});
    }

    public boolean loginUser(){
        Optional <User> foundUser=usersList.stream().filter(user1 -> {
            return user1.getName().equals(user>getName()) && userServiceUtil.checkPassword
        })
    }
}

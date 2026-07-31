package org.example.util;

import org.springframework.security.crypto.bcrypt.BCrypt;

public class userServiceUtil {
    public static String hashPashword(String plainPassword){
        return BCrypt.hashpw(plainPassword,BCrypt.gensalt());
    }

    public static boolean checkPassword(String plainPassword,String hashPassword){
        return BCrypt.checkpw(plainPassword,hashPassword);
    }
}

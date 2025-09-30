package com.helpers;

import java.util.Random;

public class helper {

    public  static int generateCustomerId(){
        Random random = new Random();
        StringBuilder idBuilder = new StringBuilder();

        for(int i=0;i<4;i++){
            int digit = random.nextInt(10); //generates digit between 0-9
            idBuilder.append(digit);
        }

        return  Integer.parseInt(idBuilder.toString());
    }
}

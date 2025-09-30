package com.UI;

import com.controllers.CustomerController;
import com.controllers.CustomerDBController;

import java.util.Scanner;

public class CustomerUI {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
       // CustomerController custController = new CustomerController();
        CustomerDBController custController = new CustomerDBController();

        while(true){
            System.out.println("Welcome to Standard Chartered Bank" +
                    "\n Please Enter Your Choice" +
                    "\n 1 Add New Customer" +
                    "\n 2 Display Customers" +
                    "\n 3 Search Customer By Customer ID" +
                    "\n 4 Delete Customer By Customer ID" +
                    "\n 5 For Exit Bank Application");
            int option = scr.nextInt();

            switch (option){

                case 1:
                    custController.addCustomer();
                    break;
                case 2:
                    custController.displayCustomers();
                    break;
                case 3:
                    custController.searchCustomer(scr);
                    break;
                case 4:
                    custController.deleteCustomer(scr);
                    break;
                case 5:
                    System.exit(0);
            }
        }
    }
}

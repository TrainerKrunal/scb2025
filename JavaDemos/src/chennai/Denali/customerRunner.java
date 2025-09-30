package chennai.Denali;

import java.util.Scanner;

public class customerRunner {
    public static void main(String[] args) {

        String customerName;
        String customerEmail;
        String customerAccountType;
        int customerContact;

        System.out.println("Enter Customer's Detail here :");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Customer Name :");
        customerName = sc.next();

        System.out.println("Enter Customer Email:");
        customerEmail=sc.next();

        System.out.println("Enter Contact (int only):");
        customerContact = sc.nextInt();

        System.out.println("Enter Customer Account Type : (Savings | Current)");
        customerAccountType = sc.next();

        sc.close();

        customerDemo objCustomer = new customerDemo();
        objCustomer.setName(customerName);
        objCustomer.setEmail(customerEmail);
        objCustomer.setAccountType(customerAccountType);
        objCustomer.setContact(customerContact);

        System.out.println("Display Customer Details:");
        System.out.println(objCustomer.getName()+"--"+ objCustomer.getEmail()+"--"+objCustomer.getAccountType()+"-"+objCustomer.getContact());

    }
}

package com.serviceImpl;

import com.beans.Customer;
import com.helpers.ConnectionUtility;
import com.services.ICustomerDBService;
import com.services.ICustomerService;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDBServiceImpl implements ICustomerDBService {

    Connection conn;
    @Override
    public void addCustomer(Customer customer) {

        try{
            conn = ConnectionUtility.getConnection();
            //String sql="insert into customers values (?,?,?,?,?)";
            String sql="insert into customers (cust_name, cust_phone, cust_email, cust_account_type)  values (?,?,?,?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            //pstmt.setInt(1,customer.getCustomerId());
            pstmt.setString(1,customer.getName());
            pstmt.setString(2,customer.getContact());
            pstmt.setString(3,customer.getEmail());
            pstmt.setString(4,customer.getAccountType());
            System.out.println(customer.getName()+ customer.getContact()+customer.getEmail()+customer.getAccountType());
            pstmt.executeUpdate();
        }
        catch (SQLException e){
            StackTraceElement[] trace = e.getStackTrace();
            for(StackTraceElement element : trace){
                System.out.println("Exception at : "+element);
            }
        }

    }

    @Override
    public List<Customer> displayCustomers() {

        ArrayList<Customer> arr = new ArrayList<Customer>();
        conn = ConnectionUtility.getConnection();
        String sql = "select cust_id,cust_name,cust_phone,cust_email,cust_account_type from customers";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Customer customer = new Customer();
                customer.setCustomerId(rs.getInt("cust_id"));
                customer.setName(rs.getString("cust_name"));
                customer.setEmail(rs.getString("cust_email"));
                customer.setContact(rs.getString("cust_phone"));
                customer.setAccountType(rs.getString("cust_account_type"));
                arr.add(customer);

            }
        }
           catch (SQLException e){
                StackTraceElement[] trace = e.getStackTrace();
                for(StackTraceElement element : trace){
                    System.out.println("Exception at : "+element);
                }
            }
        return  arr;

    }

    @Override
    public Customer searhCustomer(int customerId) {
        Customer customer = null;
        conn = ConnectionUtility.getConnection();
        String sql = "select  cust_id,cust_name,cust_phone,cust_email,cust_account_type from customers where cust_id=?";
        try{
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1,customerId);
            ResultSet rs = pstmt.executeQuery();
            while(rs.next()){
                customer = new Customer();
                customer.setCustomerId(rs.getInt("cust_id"));
                customer.setName(rs.getString("cust_name"));
                customer.setEmail(rs.getString("cust_email"));
                customer.setContact(rs.getString("cust_phone"));
                customer.setAccountType(rs.getString("cust_account_type"));
            }
        }
        catch (SQLException e){
            StackTraceElement[] trace = e.getStackTrace();
            for(StackTraceElement element : trace){
                System.out.println("Exception at : "+element);
            }
        }
        return  customer;

    }

    @Override
    public void deleteCustomer(int customerId) {

        try{
            conn = ConnectionUtility.getConnection();
            String sql = "delete from customers where cust_id=?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1,customerId);
            int count = pstmt.executeUpdate();
            if (count==1){
                System.out.println("Customer Deleted successfully with customer id = " + customerId);
            }
            else{
                System.out.println("Customer does not exist for deletion.");
            }

        }
        catch (SQLException e){
            StackTraceElement[] trace = e.getStackTrace();
            for(StackTraceElement element : trace){
                System.out.println("Exception at : "+element);
            }
        }

    }
}

import java.util.*;

public class CustomerRunner {

	public static void main(String[] args) 
	{
		String name="Zartab";
		String email="nzartab@gmail.com";
		int contact=12345;
		String accountType="credit";
		
		System.out.println("Enter the details for Customer");
		
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Name:");
		name=sc.next();
		System.out.print("Enter Contact (int only):");
		contact=sc.nextInt();
		System.out.print("Enter Email:");
		email=sc.next();
		System.out.print("Enter Account Type (Savings | Credit):");
		accountType=sc.next();
		
		sc.close();
		
		
		
		
		Customer c=new Customer();
		c.setName(name);
		c.setContact(contact);
		c.setEmail(email);
		c.setAccountType(accountType);
		
		//System.out.println(c.name);
		
		System.out.println("Customer Set DEtails");
		System.out.println(c.getName()+"-"+c.getAccountType()+"-"+c.getEmail());
		
		Customer c1=new Customer(name, email, accountType, contact);
		
		
		
	

	}

}

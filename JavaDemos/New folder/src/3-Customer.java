
public class Customer
{
	
	private String name;
	private String email;
	private String accountType;
	private int contact;
	
	Customer()
	{
		
	}
	
	Customer(String name,String email,String accountType,int contact)
	{
		this.name=name;
		this.email=email;
		this.contact=contact;
		this.accountType=accountType;
		
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	public int getContact() {
		return contact;
	}

	public void setContact(int contact) {
		this.contact = contact;
	}

	
	
	
	
	
	
	
}

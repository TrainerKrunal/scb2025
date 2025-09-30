
public class Voter 
{
	private int age=0;

	public int getAge() 
	{
		return age;
	}

	public void setAge(int age) throws InvalidAgeException
	{
		if(age>=18)
		{
			this.age = age;
		}
		else
		{
			throw new InvalidAgeException("Entered age is less than valid age");
		}
		
	}
	
	public void vote() 
	{
		System.out.println("Voter with age "+age+" voted successfully");
		
	}
	
	

}

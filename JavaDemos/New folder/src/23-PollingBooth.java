
public class PollingBooth {

	public static void main(String[] args)
	{
		try
		{
		Voter v=new Voter();
		v.setAge(-17);
		//v.age=-20;
		v.vote();
		}
		catch (Exception e) 
		{
			System.out.println(e.getMessage());
			//e.printStackTrace();
		}
		finally
		{
			//House Keeping Block
			System.out.println("I am here");
		}

	}

}

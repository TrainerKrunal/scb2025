
public class Runner
{

	public static void main(String[] args) 
	{
		HondaCity hc=new HondaCity();
		
		
		Car c=new Santro();
		//Car c=new HondaCity()
		
		c.start();
		c.stop();
		
		//c.task1();
		
		Car c1=new HondaCity();
		c1.start();
		c1.stop();
		
		CE ce=new HondaCity();
		ce.task1();
		ce.task2();
		
		//ce.start();

	}

}

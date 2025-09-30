
public class Pen 
{
	
	int inkLevel;
	String color;
	
	Pen()
	{
		System.out.println("Default Constructor");
	}
	
	Pen(int inkLevel, String color)
	{
		this.color=color;
		this.inkLevel=inkLevel;
		
	}
	
	public void openCap()
	{
		System.out.println("OPen Cap of a Pen");
	}
	
	public void write()
	{
		int z=100;
		inkLevel=inkLevel-10;
		System.out.println("Pen is writing, current ink Level="+inkLevel);
		
	}
	
	public void closeCap()
	{
		System.out.println("Pen Cap is closed");
	}
	
	//rad --> radions, radioator, radius
	
	public void setInkLevel(int inkLevel)
	{
		this.inkLevel=inkLevel;
	}
	
	public int getInkLevel()
	{
		return inkLevel;
	}
	
	public void setColor(String color)
	{
		this.color=color;
	}
	
	public String getColor()
	{
		return color;
	}
	
	
	
	
	

}


public class Child extends Parent
{
	String car="Tata Nexon";
	int y=20;
	
	public void m3()
	{
		System.out.println("Method m3 of Child");
	}
	
	public void m4()
	{
		System.out.println("Method m4 of Child");
	}
	

	public void display()
	{
		System.out.println("My Car:"+car);
		System.out.println("My Parent's car is:"+super.car);
		stay();
	}
	
	@Override
	public void stay()
	{
		System.out.println("I stay in my own house");
	}
}

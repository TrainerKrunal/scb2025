
public class Square extends Shape
{
	int l=200;
	public double area()
	{
		double d=(double)l*l;
		return d;
	}
	
	public void justForFunMethod()
	{
		System.out.println("Sib class from abstract can have it;s own methods");
	}

}

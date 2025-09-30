
public class PenRunner {

	public static void main(String[] args) 
	{
		Pen p1=new Pen();
		System.out.println(p1.getColor());
		System.out.println(p1.getInkLevel());
		
		Pen p2=new Pen(23,"Red");
		System.out.println(p2.getColor());
		System.out.println(p2.getInkLevel());
		
		
		System.out.println(p2.color);
		

	}

}

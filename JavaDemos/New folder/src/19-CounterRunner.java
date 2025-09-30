
public class CounterRunner {

	public static void main(String[] args) 
	{
		Counter.count=1000;
		
		Counter c1,c2,c3;
		
		c1=new Counter();
		c2=new Counter();
		c3=new Counter();
		
		String a1="Abc";
		String a2=new String("Abc");
		
		System.out.println(a1.equals(a2));
	

	}

}

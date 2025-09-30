import java.util.*;


public class ListDemo {

	public static void main(String[] args)
	{

		ArrayList<String>  list=new ArrayList<>();
		
		list.add("Pragya");
		list.add("Adarsh");
		list.add("Arun");
		list.add("Shivam");
		
		//System.out.println(list);
		
		
		ArrayList<Integer> list1=new ArrayList<>();
		list1.add(10);
		list1.add(20);
		list1.add(30);
		list1.add(40);
		
	//	System.out.println(list1);
		
		// How to Fetch
		
		//First Way
		for(String eachElement: list)
		{
			System.out.println(eachElement.toUpperCase());
		}
		
		System.out.println("----List 2 starts Here------");
		//Second Way
		
		Iterator<Integer> itr=list1.iterator();
		
		while(itr.hasNext())
		{
			Integer i=itr.next();
			System.out.println(i);
		}
		
		
		

	}

}

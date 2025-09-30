import java.util.*;

public class SetDemo 
{
	
	public static void main(String[] args)
	{
		
		HashSet<String> hSet=new HashSet<>();
		hSet.add("Z");
		hSet.add("A");
		hSet.add("R");
		hSet.add("T");
		hSet.add("A");
		hSet.add("B");
		
		System.out.println(hSet);
		
		LinkedHashSet<String> lSet=new LinkedHashSet<>();
		lSet.add("Z");
		lSet.add("A");
		lSet.add("R");
		lSet.add("T");
		lSet.add("A");
		lSet.add("B");
		
		System.out.println(lSet);
		
		TreeSet<String> tSet=new TreeSet<>();
		tSet.add("Z");
		tSet.add("Y");
		tSet.add("X");
		tSet.add("M");
		tSet.add("O");
		tSet.add("A");
		
		System.out.println(tSet);
		
		
		
		
	}

}

import java.util.*;

public class MapDemo {

	public static void main(String[] args) 
	{
		HashMap<Integer,String> hMap=new HashMap<>();
		
		hMap.put(101,"Tom");
		hMap.put(102,"Alex");
		hMap.put(103,"Mike");
		hMap.put(104,"John");
		hMap.put(105,"Penny");
		
		System.out.println(hMap);
		
		LinkedHashMap<Integer,String> lMap=new LinkedHashMap<>();
		
		lMap.put(105,"Penny");
		lMap.put(102,"Alex");
		lMap.put(104,"John");
		lMap.put(101,"Tom");
		lMap.put(103,"Mike");
		
		System.out.println(lMap);
		
	TreeMap<Integer,String> tMap=new TreeMap<>();
		
		tMap.put(105,"Penny");
		tMap.put(102,"Alex");
		tMap.put(104,"John");
		tMap.put(101,"Tom");
		tMap.put(103,"Mike");
		
		System.out.println(tMap);
		
		
		Set<Integer> keys=tMap.keySet();
		
		System.out.println("Keys-->"+keys);
		
		Iterator<Integer> itr=keys.iterator();
		
		while(itr.hasNext())
		{
			Integer key=itr.next();
			System.out.println(key+"--->"+tMap.get(key));
		}
		
		
		
		

	}

}

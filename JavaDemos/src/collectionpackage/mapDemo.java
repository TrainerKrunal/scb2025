package collectionpackage;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class mapDemo {
    public static void main(String[] args) {
        HashMap<Integer,String> hMap = new HashMap<>(); // unordered
        hMap.put(106,"Alom");
        hMap.put(102,"Kim");
        hMap.put(103,"Alex");
        hMap.put(104,"Zia");
        System.out.println(hMap);

        TreeMap<Integer,String> tMap = new TreeMap<>(); //Sorted
        tMap.put(106,"Alom");
        tMap.put(105,"Krunal");
        tMap.put(103,"John");
        tMap.put(101,"Ram");

        System.out.println(tMap);

        LinkedHashMap<Integer,String> lMap= new LinkedHashMap<>(); //ordered
        lMap.put(102,"John");
        lMap.put(104,"Kim");
        lMap.put(101,"Krunal");
        System.out.println(lMap);

    }
}

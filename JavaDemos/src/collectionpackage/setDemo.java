package collectionpackage;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class setDemo {
    public static void main(String[] args) {
        HashSet<String> hSet = new HashSet<>(); //unordered
        hSet.add("Z");
        hSet.add("Apple");
        hSet.add("R");
        hSet.add("Banana");
        hSet.add("T");
        hSet.add("Chocolate");
        System.out.println(hSet);

        TreeSet<String> tSet = new TreeSet<>(); //sorted
        tSet.add("Zartab");
        tSet.add("Zia");
        tSet.add("Zam");
        tSet.add("B");
        tSet.add("R");
        tSet.add("A");
        System.out.println(tSet);

        LinkedHashSet<String> lSet = new LinkedHashSet();
        lSet.add("Z");
        lSet.add("A");
        lSet.add("B");
        lSet.add("R");
        lSet.add("A");
        System.out.println(lSet);

    }
}

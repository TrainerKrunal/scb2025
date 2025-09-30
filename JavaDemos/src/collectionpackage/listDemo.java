package collectionpackage;
import java.util.ArrayList;
import java.util.Iterator;
public class listDemo {

    public static void main(String[] args) {
        ArrayList<String> employee = new ArrayList<>();
        employee.add("Krunal");
        employee.add("Kim");
        employee.add("John");
        employee.add("Mary");
        employee.add("Mary");

        System.out.println(employee.get(2));
        System.out.println(employee);

        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(10);
        list1.add(20);
        list1.add(30);
        list1.add(40);

        System.out.println(list1);

        //For-each loop
        for(String item: employee){
            System.out.println(item.toUpperCase());
        }

        //Second Approach - iterator approach
        Iterator<Integer> itr = list1.iterator();

        while(itr.hasNext()){
            Integer newitem = itr.next();
            System.out.println(newitem);
        }
    }

}

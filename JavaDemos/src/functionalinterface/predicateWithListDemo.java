package functionalinterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class predicateWithListDemo {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7);

        Predicate<Integer> isEven = num -> num % 2 == 0;

        System.out.println("Even Numbers :");
        for(int n : numbers){
            if(isEven.test(n)){
                System.out.println(n);
            }
        }

    }
}

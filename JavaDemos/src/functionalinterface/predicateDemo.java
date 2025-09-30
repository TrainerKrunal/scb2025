package functionalinterface;

import java.util.function.Predicate;

public class predicateDemo {
    public static void main(String[] args) {

        Predicate<Integer> isEven = num -> num%2 == 0;

        System.out.println("Is 10 even ?" + isEven.test(10));
        System.out.println("Is 7 even ?" + isEven.test(7));
    }
}

package functionalinterface;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class streamapidemo {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1,2,3,4,5);

        //legacy code : Filter numbers for even, doubled the numbers and print those dubled numbers
        for(int n : numbers){
            if(n%2 == 0){
                int doubled = n*2;
                System.out.println(doubled);
            }
        }

        numbers.stream() // creating stream
                .filter(n->n%2==0) //filter even nums
                .map(n->n*2) //double them
                .forEach(System.out::println); //printing them using method reference

        List<String> names = Arrays.asList("krunal","john","heather");

        List<String> uppernames = names.stream().map(String::toUpperCase).collect(Collectors.toList());

        uppernames.forEach(System.out::println);

    }
}

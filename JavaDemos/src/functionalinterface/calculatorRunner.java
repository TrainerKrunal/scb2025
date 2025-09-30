package functionalinterface;

public class calculatorRunner {
    public static void main(String[] args) {

        //Lambda
        ICalculator add  = (a,b) -> a+b;

        //Lambda
        ICalculator multiply = (a,b)-> a*b;

        System.out.println(add.operation(10,5));
        System.out.println(multiply.operation(10,5));






    }
}

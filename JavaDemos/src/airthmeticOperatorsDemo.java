public class airthmeticOperatorsDemo {

    public static void main(String[] args) {
        int a = 20;
        int b = 2;

        //arithmetic operators
        System.out.println(a+b);;
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);
        System.out.println(a%b);

        //assignment operators

        int number = 3;
        number += 3;
        System.out.println(number);
        number -= 2;
        System.out.println(number);
        number *= 2;
        System.out.println(number);
        number /= 2;
        System.out.println(number);

        //unary operators
        int x = 10;
        System.out.println(x);
        System.out.println(x++); // use the value of x and then increment
        System.out.println(++x); // increment the value first and then use

       //Relational and Logical Operators
        int number1=10;
        int number2=5;
        int number3 = 25;
        boolean flag = false;

        if(!flag){
            System.out.println(number1 < number2 && number1 < number3);
            System.out.println(number1 < number2 || number1 < number3);
        }

        //ternary operator
        int argument1 = 10;
        int argument2 = 50;
        int minimum = (argument1 < argument2) ? argument1 : argument2;
        System.out.println(minimum);



    }
}

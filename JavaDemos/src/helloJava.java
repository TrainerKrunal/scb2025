public class helloJava {

    //public : access modifier
    //static : method is static method, so you can directly access it by the class name.
    //void : return type : nothing is returned
    //main : method name : entry point of our Java Application
    //args : String[]

    public static void main(String[] args) {
        System.out.println("Hello SCB 2025");
        //Widening : Implicit Type Casting
        int age=38;
        long lAge = age;
        System.out.println(lAge);


        //Narrowing : Explicit Type casting
        double l = 100.43;
        System.out.println(l);
        int value = (int)l;
        System.out.println(value);

    }
}



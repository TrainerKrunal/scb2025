package staticpackage;

public class staticRunner {
    public static void main(String[] args) {

        staticDemo obj1 = new staticDemo(101,"Krunal");
        obj1.display();

        staticDemo obj2 = new staticDemo(102, "John");
        obj2.display();;

       int result = staticDemo.cube(5);
        System.out.println(result);


    }
}

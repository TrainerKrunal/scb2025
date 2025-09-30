package inheritancepackage;

public class childDemo extends parentDemo{

    String car = "Honda City";
    int y=20;
    int x = 40;

    public void m3(){
        System.out.println("Method m3 of child class");
    }

    public void m4(){
        System.out.println("Method m4 of child class");
    }

    public void display(){
        System.out.println("My car is : " + this.car);
        System.out.println("Parent's car is : " + super.car);
        System.out.println("My variable is : " + this.x);
        System.out.println("Parent class variable is :" + super.x);
    }

    @Override
    public void stay(){
        System.out.println("I stay in my own house");
    }

}

package staticpackage;

public class staticDemo {

    int id;
    String name;
    static int counter = 0; //static variable

    staticDemo(int id, String name){
        this.id=id;
        this.name=name;
        counter++;
    }

    void display(){
        System.out.println("Total no of objects are " + counter);
    }

    //static method
    static int cube(int x){
        return x*x*x;
    }


    //static block
    static{
        System.out.println("Static block is invoked");
        counter=0;
    }


}

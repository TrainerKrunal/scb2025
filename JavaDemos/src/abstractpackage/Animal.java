package abstractpackage;

abstract class Animal {

    String name;

    Animal(String name){
        this.name = name;
    }

    //Abstract method
    abstract void makeSound();

    //Concrete method
    void sleep(){
        System.out.println(name + " is sleeping.");
    }
}

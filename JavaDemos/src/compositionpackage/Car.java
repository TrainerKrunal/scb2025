package compositionpackage;

public class Car {

    Engine engine; // Composed object

    Car(){
        engine = new Engine("V8"); // engine object is initialized within Car constructor
    }

    void startCar(){
        System.out.println("Car is starting...");
        engine.start();
    }
}

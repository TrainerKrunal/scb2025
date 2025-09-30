package interfacepackage;

public class Bird  implements  IFlyable,ICustomer{
    @Override
    public void fly() {
        System.out.println("Bird is flying in the Sky");
    }
}

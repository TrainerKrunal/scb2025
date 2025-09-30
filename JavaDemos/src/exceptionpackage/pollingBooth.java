package exceptionpackage;

public class pollingBooth {

    public static void main(String[] args) {
        try{
            Voter v = new Voter();
            v.setAge(12);
            v.vote();
        }
        catch (InvalidAgeException e){
            System.out.println(e.getMessage());
        }

        finally {
            System.out.println("We are inside finally block");
        }
    }
}

package exceptionpackage;

public class Voter {

    private int age = 0;

    public int getAge(){
        return  this.age;
    }

    public void setAge(int newAge) throws InvalidAgeException{

        if (newAge >= 18){
            this.age = newAge;
        }
        else{
            throw new InvalidAgeException("Entered age is less than 18 ");
        }

    }

    public void vote(){
        System.out.println("Voter with age " + age + "Voted Successfully");

    }
}

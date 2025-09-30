public class conditionalStatementDemo {
    public static void main(String[] args) {
        //if-else

        int number = 13;
        if (number > 0){
            System.out.println("Positive Number");
        }
        else if(number < 0){
            System.out.println("Negative Number");
        }
        else{
            System.out.println("It is zero");
        }

        //Nested If
        int age = 30;
        int weight = 90;
        if (age >= 18){
            if (weight > 50){
                System.out.println("You can donate the blood");
            }
        }

        //Switch block
        int myage = 18;
        switch(myage){
            case(16):
                System.out.println("You are under 16");
                break;
            case(18):
                System.out.println("You can Vote");
                break;
            case(65):
                System.out.println("You are senior citizen");
                break;
            default:
                System.out.println("Enter valid age");
                break;
        }
    }
}

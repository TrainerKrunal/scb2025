public class iterativeStatementsDemo {
    public static void main(String[] args) {

        //for loop

        //initialization
        //condition
        //statements of logic
        //increment-decrement
        for(int i=0;i<=10;i++){
            System.out.println(i);
        }

        //while loop
        int i = 11;
        while (i<20){
            System.out.println(i);
            i++;
        }

        //do while loop

        int number = 1;
        do{
            System.out.println(number);
            number++;
        }
        while(number <= 10);
    }
}

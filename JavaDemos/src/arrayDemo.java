public class arrayDemo {

    public static void main(String[] args) {

        //declare array
        int[] numbers;

        //construct the array with memory and size
        numbers = new int[5];

        //initialize array elements
        numbers[0]=5;
        numbers[1]=10;
        numbers[2]=15;
        numbers[3]=20;
        numbers[4]=25;

        String employees[] = new String[3];
        employees[0]="Krunal";
        employees[1]="Vikas";
        employees[2]="Shao";

        int length = numbers.length;
        System.out.println("The length of the numbers array is : "+length);

        for(int i=0;i < length;i++){
            int element = numbers[i];
            if (element % 2 == 0){
                System.out.println(element);
            }

        }

        System.out.println("Reverse the array");
        for(int i = length-1;i>=0;i--){
            System.out.println(numbers[i]);
        }


    }
}

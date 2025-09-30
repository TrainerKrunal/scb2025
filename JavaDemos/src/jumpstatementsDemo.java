public class jumpstatementsDemo {
    public static void main(String[] args) {
        for(int i=0;i<10;i++){
            if (i==6){
                break; //break the loop
            }
            System.out.println(i);
        }

        for(int i=0;i<10;i++){
            if (i==6){
                continue; // skips the current iteration
            }
            System.out.println(i);
        }
    }
}

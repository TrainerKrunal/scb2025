package exceptionpackage;

public class trycatchfinallydemo {

    public static void main(String[] args) {
        int[] arr = new int[4];
        int a = 10;
        int b = 0;

        try{
            System.out.println("Inside Try Block");
            int i = arr[12];
            //int i = a/b;
            System.out.println(i);
            System.out.println("This line is after exception");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Inside ArrayIndexOutOfBoundsException catch block");
            System.out.println(e.getMessage());
            StackTraceElement[] trace = e.getStackTrace();
            for(StackTraceElement element : trace){
                System.out.println("Exception at : " + element);
            }
        }
        catch (ArithmeticException e){
            System.out.println("Inside ArithmeticException catch block");
            System.out.println(e.getMessage());

            StackTraceElement[] trace = e.getStackTrace();
            for(StackTraceElement element : trace){
                System.out.println("Exception at : "+ element);
            }
        }
        catch (Exception e){
            System.out.println("Inside Generic Exception Block");
            System.out.println(e.getMessage());
            StackTraceElement[] trace = e.getStackTrace();
            for(StackTraceElement element : trace){
                System.out.println("Exception at : "+element);
            }
        }
        finally {
            System.out.println("inside finally block");
        }
    }
}

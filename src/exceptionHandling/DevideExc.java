package exceptionHandling;

public class DevideExc {
    public int divide(int a, int b){
        try{
            return a/b;
        }catch (ArithmeticException e){
            System.out.println(e);
            return -1;
        }

    }

}

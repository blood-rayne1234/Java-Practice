package exceptionHandling;

public class ThrowsExc {

    public void addition(int a, int b){
        int c = a+b;
        try{
            Thread.currentThread().interrupt();
            Thread.sleep(2000);
        }catch(InterruptedException e){
            System.out.println(e.getMessage());
            System.out.println("Thread interrupted");
        }

        System.out.println(c);
    }
}

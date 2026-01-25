package exceptionHandling;



public class Main {
    public static void main(String[] args) {
        int[] numerator = {23,40,56,30};
        int[] denominator = {2,4,0,7};

        DevideExc ex =  new DevideExc();


        ThrowsExc tx = new ThrowsExc();
        tx.addition(2,6);



        System.out.println("hello after exception");



    }

}

package exceptionHandling;

public class InsufficientFund extends Exception {

    public InsufficientFund(){
        super("you dont have money");
    }
}

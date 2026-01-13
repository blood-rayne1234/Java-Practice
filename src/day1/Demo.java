package day1;

public interface Demo {
    private void func(){
        System.out.println("hello");
    }
    default void func1(){
        System.out.println("default");
    }
    static void func2(){
        System.out.println("static");
    }

}


class New{
    public static void main(String[] args) {
        Demo.func2();


    }
}
package day1;
interface Demo1 {
    private static void func(){
        System.out.println("hello");
    }


    default void func1(){
        System.out.println("default");
    }
    static void func2(){
        System.out.println("static");
    }

}


public class Main implements Demo1{
    public static void main(String[] args) {
        Demo1.func2();




    }
}
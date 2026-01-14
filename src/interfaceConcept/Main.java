package interfaceConcept;

interface Demo{
    default void func(){
        System.out.println("1");
    }
}
interface Demo1{
    default void func(){
        System.out.println("2");
    }
}


class DemoImp implements Demo,Demo1{
   @Override
    public void func(){
       Demo.super.func();
       Demo1.super.func();
   }
}
public class Main {
    public static void main(String[] args) {
    Demo demo = new DemoImp();
    demo.func();

//        Demo1 demo1 = new DemoImp();
//        demo1.func();
    }
}

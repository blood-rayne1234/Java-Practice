package day2;

import java.util.*;


abstract class Book{
    String title;
    abstract void setTitle(String s);
    String getTitle(){
        return this.title;
    }
}
class NewClass extends Book{
    @Override
    void setTitle(String s){
        this.title =s;
    }
}

public class Solution{

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        String title = sc.nextLine();

        NewClass newclass = new NewClass();


        newclass.setTitle(title);
        System.out.println("The title is: "+newclass.getTitle());

        sc.close();
    }
}
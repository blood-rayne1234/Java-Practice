package day1;

import java.util.Arrays;
import java.util.Scanner;



public class SquareRoot {
    static int Squareroot(int num){
        if(num==0) {
            return -1;
        }

        if(num<0){
            return -1;
        }
        return num *num;
    }

    static int SecondLargest(int[] num){

        Arrays.sort(num);

        return num[num.length-2];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int number = sc.nextInt();
        System.out.println(Squareroot(number));

        int[] arr = {3,4,6,8,10};

        System.out.println(SecondLargest(arr));







    }
}

package day1;

public class PracticeDay1 {

    public void printMessage(){
        System.out.println("hello there");
    }



    public static void main(String[] args) {
        System.out.println("hello");
        PracticeDay1 obj =  new PracticeDay1();
//        obj.printMessage();

        int[] arr = {2,3,5,6,8};

        int n = arr.length;
        System.out.println(n);

        for(int i = 0 ;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
